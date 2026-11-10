package com.nascens.api.dto;

import com.nascens.api.entity.Institution;

public record InstitutionDTO(
        Long id,
        String name,
        String description,
        String city,
        String state,
        String phone,
        String website
) {
    public static InstitutionDTO fromEntity(Institution institution) {
        return new InstitutionDTO(
                institution.getId(),
                institution.getName(),
                institution.getDescription(),
                institution.getCity(),
                institution.getState(),
                institution.getPhone(),
                institution.getWebsite()
        );
    }
}
