package com.nascens.api.controller;

import com.nascens.api.dto.TriageConversationRequestDTO;
import com.nascens.api.dto.TriageResponseDTO;
import com.nascens.api.service.TriageConversationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/triage/conversation")
@RequiredArgsConstructor
public class TriageConversationController {

    private final TriageConversationService conversationService;

    @PostMapping
    public TriageResponseDTO analyze(
            @Valid @RequestBody
            TriageConversationRequestDTO request
    ) {

        return conversationService.analyze(request);
    }
}
