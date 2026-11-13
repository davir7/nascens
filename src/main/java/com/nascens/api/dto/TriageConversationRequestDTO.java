package com.nascens.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

public record TriageConversationRequestDTO(

        @NotEmpty
        @Size(max = 5)
        List<@NotBlank String> messages,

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
    // Mantém compatibilidade com chamadas antigas.
    public TriageConversationRequestDTO(
            List<String> messages,
            String city,
            String state
    ) {
        this(messages, city, state, null);
    }
}
