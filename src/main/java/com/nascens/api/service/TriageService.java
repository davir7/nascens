package com.nascens.api.service;

import com.nascens.api.dto.*;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TriageService {

    private final GeminiTriageService geminiService;
    private final SupportServiceService supportService;
    private final UrgencyScreeningService urgencyScreeningService;

    // Mantem o endpoint original funcionando
    public TriageResponseDTO analyze(
            TriageRequestDTO request
    ) {
        return analyzeMessages(
                List.of(request.message()),
                request.city(),
                request.state()
        );
    }

    // Analisa todas as mensagens da usuaria
    public TriageResponseDTO analyzeMessages(
            List<String> messages,
            String city,
            String state
    ) {

        // 1. Verificar urgencia em CADA mensagem
        Set<UrgencyType> detectedTypes =
                EnumSet.noneOf(UrgencyType.class);

        Set<String> actions = new LinkedHashSet<>();

        for (String message : messages) {

            UrgencyDTO result =
                    urgencyScreeningService.analyze(message);

            detectedTypes.addAll(result.types());
            actions.addAll(result.actions());
        }

        // 2. Priorizar urgencias sem chamar a IA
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

        // 3. Reunir as mensagens em um relato
        String fullContext = String.join(
                "\n\n",
                messages
        );

        // 4. Enviar o contexto ao Gemini
        AiTriageResult analysis =
                geminiService.analyze(fullContext);

        // 5. Buscar servicos no PostgreSQL
        Map<Long, SupportServiceDTO> uniqueServices =
                new LinkedHashMap<>();

        for (String need : analysis.needs()) {

            List<SupportServiceDTO> matches =
                    supportService.findByNeedAndLocation(
                            need,
                            city,
                            state
                    );

            for (SupportServiceDTO match : matches) {

                uniqueServices.putIfAbsent(
                        match.id(),
                        match
                );
            }
        }

        // 6. Retornar o resultado
        return new TriageResponseDTO(
                analysis.needs(),
                new ArrayList<>(uniqueServices.values()),
                UrgencyDTO.noAlert(),
                analysis.evidence(),
                analysis.clarificationNeeded(),
                analysis.clarifyingQuestion()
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
