
package com.nascens.api.dto;

import java.util.List;

public record TriageResponseDTO(

        List<String> needs,

        List<SupportServiceDTO> services,

        UrgencyDTO urgency,

        List<NeedEvidenceDTO> evidence,

        boolean clarificationNeeded,

        String clarifyingQuestion,

        List<String> needsWithServices,

        List<String> needsWithoutServices

) {

    // Preserva a compatibilidade com chamadas antigas
    // que utilizam somente seis argumentos.
    public TriageResponseDTO(
            List<String> needs,
            List<SupportServiceDTO> services,
            UrgencyDTO urgency,
            List<NeedEvidenceDTO> evidence,
            boolean clarificationNeeded,
            String clarifyingQuestion
    ) {
        this(
                needs,
                services,
                urgency,
                evidence,
                clarificationNeeded,
                clarifyingQuestion,
                List.of(),
                List.of()
        );
    }
}
