package com.nascens.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TriageRequestDTO(

        @NotBlank
        @Size(max = 1500)
        String message,

        @NotBlank
        String city,

        @NotBlank
        String state,

        @Size(max = 20)
        @Pattern(
                regexp = "[A-Za-z][A-Za-z0-9-]{1,19}",
                message = "Código de universidade inválido."
        )
        String universityCode


) {
    // Mantém compatibilidade com o construtor antigo.
    public TriageRequestDTO(
            String message,
            String city,
            String state
    ) {
        this(message, city, state, null);
    }
}
