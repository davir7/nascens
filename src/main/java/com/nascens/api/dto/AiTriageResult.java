
package com.nascens.api.dto;

import java.util.List;

public record AiTriageResult(
        List<String> needs,
        List<NeedEvidenceDTO> evidence,
        boolean clarificationNeeded,
        String clarifyingQuestion
) {
    public AiTriageResult {
        needs = List.copyOf(needs);
        evidence = List.copyOf(evidence);
    }
}
