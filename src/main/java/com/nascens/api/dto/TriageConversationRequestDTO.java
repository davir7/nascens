package com.nascens.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record TriageConversationRequestDTO(

        @NotEmpty
        @Size(max = 5)
        List<@NotBlank String> messages,

        @NotBlank
        String city,

        @NotBlank
        String state

) {}
