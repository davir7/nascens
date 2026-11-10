
package com.nascens.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TriageRequestDTO(
        @NotBlank
        @Size(max = 1500)
        String message,

        @NotBlank
        String city,

        @NotBlank
        String state
) {}
