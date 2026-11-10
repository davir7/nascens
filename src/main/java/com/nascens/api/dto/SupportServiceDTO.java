
package com.nascens.api.dto;

import com.nascens.api.entity.SupportService;

public record SupportServiceDTO(
        Long id,
        String title,
        String description,
        String modality,
        String coverage,
        Long institutionId,
        String institutionName,
        String city,
        String state
) {

    public static SupportServiceDTO fromEntity(
            SupportService service
    ) {
        return new SupportServiceDTO(
                service.getId(),
                service.getTitle(),
                service.getDescription(),
                service.getModality(),
                service.getCoverage(),
                service.getInstitution().getId(),
                service.getInstitution().getName(),
                service.getInstitution().getCity(),
                service.getInstitution().getState()
        );
    }
}
