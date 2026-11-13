package com.nascens.api.service;

import com.nascens.api.dto.TriageConversationRequestDTO;
import com.nascens.api.dto.TriageResponseDTO;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TriageConversationService {

    private static final int MAX_MESSAGES = 5;
    private static final int MAX_TOTAL_CHARS = 1500;

    private final TriageService triageService;

    public TriageResponseDTO analyze(
            TriageConversationRequestDTO request
    ) {

        if (request == null ||
                request.messages() == null ||
                request.messages().isEmpty() ||
                request.messages().size() > MAX_MESSAGES) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A conversa deve conter de 1 a 5 mensagens."
            );
        }

        List<String> cleanedMessages =
                new ArrayList<>();

        for (String message : request.messages()) {

            if (message == null || message.isBlank()) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "As mensagens nao podem estar vazias."
                );
            }

            cleanedMessages.add(message.strip());
        }

        String fullContext = String.join(
                "\n\n",
                cleanedMessages
        );

        if (fullContext.length() > MAX_TOTAL_CHARS) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O historico excede 1500 caracteres."
            );
        }

        return triageService.analyzeMessages(
                cleanedMessages,
                request.city(),
                request.state(),
                request.universityCode()
        );
    }
}
