package com.nascens.api.service;

import com.nascens.api.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TriageService {

    private final GeminiTriageService geminiService;
    private final RecommendationService recommendationService;
    private final UrgencyScreeningService urgencyScreeningService;

    // Setter para manter compatibilidade com os testes anteriores que
    // constroem TriageService usando o construtor de 3 argumentos.
    private SemanticUrgencyService semanticUrgencyService;

    @Autowired
    public void setSemanticUrgencyService(SemanticUrgencyService service) {
        this.semanticUrgencyService = Objects.requireNonNull(service);
    }

    public TriageResponseDTO analyze(TriageRequestDTO request) {
        return analyzeMessages(
                List.of(request.message()),
                request.city(),
                request.state(),
                request.universityCode()
        );
    }

    public TriageResponseDTO analyzeMessages(List<String> messages, String city, String state) {
        return analyzeMessages(messages, city, state, null);
    }

    public TriageResponseDTO analyzeMessages(
            List<String> messages,
            String city,
            String state,
            String universityCode
    ) {
        // 1. Primeira camada: padrões locais (rápida e independente da rede).
        Set<UrgencyType> detectedTypes = EnumSet.noneOf(UrgencyType.class);
        Set<String> actions = new LinkedHashSet<>();

        for (String message : messages) {
            UrgencyDTO result = urgencyScreeningService.analyze(message);
            detectedTypes.addAll(result.types());
            actions.addAll(result.actions());
        }

        if (!detectedTypes.isEmpty()) {
            UrgencyDTO urgency = new UrgencyDTO(
                    true,
                    List.copyOf(detectedTypes),
                    List.copyOf(actions)
            );
            return urgentResponse(urgency);
        }

        // 2. Segunda camada: análise semântica antes da recomendação.
        String fullContext = String.join("\n\n", messages);
        if (semanticUrgencyService != null) {
            UrgencyDTO semanticUrgency = semanticUrgencyService.analyze(fullContext);
            if (semanticUrgency.detected()) {
                return urgentResponse(semanticUrgency);
            }
        }

        // 3. Fluxo anterior de triagem e recomendações.
        AiTriageResult analysis = geminiService.analyze(fullContext);
        RecommendationService.RecommendationResult recommendation =
                recommendationService.recommendWithCoverage(
                        analysis.needs(), city, state, universityCode
                );

        boolean clarificationNeeded = analysis.needs().isEmpty()
                && analysis.clarificationNeeded()
                && analysis.clarifyingQuestion() != null
                && !analysis.clarifyingQuestion().isBlank();

        String clarifyingQuestion = clarificationNeeded
                ? analysis.clarifyingQuestion() : "";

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

    private TriageResponseDTO urgentResponse(UrgencyDTO urgency) {
        List<String> needs = urgency.types().stream()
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

    private String toNeedType(UrgencyType type) {
        return switch (type) {
            case MEDICAL -> "SAUDE";
            case VIOLENCE -> "VIOLENCIA";
            case SELF_HARM -> "EMOCIONAL";
        };
    }
}
