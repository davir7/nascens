package com.nascens.api.dto;

import java.util.List;

public record UrgencyDTO(
        boolean detected,
        List<UrgencyType> types,
        List<String> actions
) {
    public UrgencyDTO {
        types = List.copyOf(types);
        actions = List.copyOf(actions);
    }

    public static UrgencyDTO noAlert() {
        return new UrgencyDTO(
                false,
                List.of(),
                List.of()
        );
    }
}
