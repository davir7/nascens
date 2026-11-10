package com.nascens.api.dto;

import java.util.List;

public record TriageResponseDTO(
        List<String> needs,
        List<SupportServiceDTO> services,
        UrgencyDTO urgency,
        List<NeedEvidenceDTO> evidence,
        boolean clarificationNeeded,
        String clarifyingQuestion
) {}
