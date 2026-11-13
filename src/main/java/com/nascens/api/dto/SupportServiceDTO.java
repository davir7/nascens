
package com.nascens.api.dto;

import com.nascens.api.entity.Institution;
import com.nascens.api.entity.SupportService;

import java.time.OffsetDateTime;

public record SupportServiceDTO(
        Long id,
        String title,
        String description,
        String modality,
        String coverage,
        Long institutionId,
        String institutionName,
        String city,
        String state,
        String phone,
        String website,
        String sourceUrl,
        OffsetDateTime lastVerifiedAt,
        String address
) {

    public static SupportServiceDTO fromEntity(
            SupportService service
    ) {

        Institution institution = service.getInstitution();

        return new SupportServiceDTO(
                service.getId(),
                service.getTitle(),
                service.getDescription(),
                service.getModality(),
                service.getCoverage(),
                institution.getId(),
                institution.getName(),
                institution.getCity(),
                institution.getState(),
                institution.getPhone(),
                institution.getWebsite(),
                institution.getSourceUrl(),
                institution.getLastVerifiedAt(),
                institution.getAddress()
        );
    }
}
