package com.nascens.api.service;

import com.nascens.api.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TriageService {

    private final GeminiTriageService geminiService;
    private final RecommendationService recommendationService;
    private final UrgencyScreeningService urgencyScreeningService;

    public TriageResponseDTO analyze(TriageRequestDTO request) {
        return analyzeMessages(
                List.of(request.message()),
                request.city(),
                request.state(),
                request.universityCode()
        );
    }

    // Preserva a compatibilidade com o código
    // e os testes anteriores.
    public TriageResponseDTO analyzeMessages(
            List<String> messages,
            String city,
            String state
    ) {
        return analyzeMessages(
                messages,
                city,
                state,
                null
        );
    }

    // Novo fluxo com contexto universitário opcional.
    public TriageResponseDTO analyzeMessages(
            List<String> messages,
            String city,
            String state,
            String universityCode
    ) {

        // 1. Verificar possíveis situações de urgência.
        Set<UrgencyType> detectedTypes =
                EnumSet.noneOf(UrgencyType.class);

        Set<String> actions = new LinkedHashSet<>();

        for (String message : messages) {

            UrgencyDTO result =
                    urgencyScreeningService.analyze(message);

            detectedTypes.addAll(result.types());
            actions.addAll(result.actions());
        }

        // 2. Priorizar urgências sem chamar o Gemini.
        if (!detectedTypes.isEmpty()) {

            UrgencyDTO urgency = new UrgencyDTO(
                    true,
                    List.copyOf(detectedTypes),
                    List.copyOf(actions)
            );

            List<String> needs = detectedTypes.stream()
                    .map(this::toNeedType)
                    .distinct()
                    .toList();

            return new TriageResponseDTO(
                    needs,
                    List.of(),
                    urgency,
                    List.of(),
                    false,
                    ""
            );
        }

        // 3. Reunir o histórico da conversa.
        String fullContext = String.join("\n\n", messages);

        // 4. Identificar necessidades usando Gemini.
        AiTriageResult analysis =
                geminiService.analyze(fullContext);

        // 5. Recomendar serviços considerando:
        // - necessidades
        // - localização
        // - universidade informada (opcional)
        RecommendationService.RecommendationResult recommendation =
                recommendationService.recommendWithCoverage(
                        analysis.needs(),
                        city,
                        state,
                        universityCode
                );

        // 6. Pedir esclarecimento somente quando
        // nenhuma necessidade foi identificada.
        boolean clarificationNeeded =
                analysis.needs().isEmpty()
                        && analysis.clarificationNeeded()
                        && analysis.clarifyingQuestion() != null
                        && !analysis.clarifyingQuestion().isBlank();

        String clarifyingQuestion = clarificationNeeded
                ? analysis.clarifyingQuestion()
                : "";

        // 7. Retornar a resposta completa.
        return new TriageResponseDTO(
                analysis.needs(),
                recommendation.services(),
                UrgencyDTO.noAlert(),
                analysis.evidence(),
                clarificationNeeded,
                clarifyingQuestion,
                recommendation.needsWithServices(),
                recommendation.needsWithoutServices()
        );
    }

    private String toNeedType(UrgencyType type) {
        return switch (type) {
            case MEDICAL -> "SAUDE";
            case VIOLENCE -> "VIOLENCIA";
            case SELF_HARM -> "EMOCIONAL";
        };
    }
}
