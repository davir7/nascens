package com.nascens.api.service;

import com.nascens.api.dto.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TriageServiceTest {

    private GeminiTriageService geminiService;
    private SupportServiceService supportService;
    private TriageService triageService;

    @BeforeEach
    void setup() {

        geminiService = mock(GeminiTriageService.class);
        supportService = mock(SupportServiceService.class);

        triageService = new TriageService(
                geminiService,
                new RecommendationService(supportService),
                new UrgencyScreeningService()
        );
    }

    @Test
    void shouldSkipGeminiWhenUrgencyIsDetected() {

        TriageRequestDTO request = new TriageRequestDTO(
                "Estou gravida e com sangramento vaginal.",
                "Crateus",
                "CE"
        );

        TriageResponseDTO response =
                triageService.analyze(request);

        assertTrue(response.urgency().detected());
        assertTrue(response.needs().contains("SAUDE"));
        assertTrue(response.services().isEmpty());

        verifyNoInteractions(
                geminiService,
                supportService
        );
    }

    @Test
    void shouldUseGeminiForOrdinaryRequest() {

        String message =
                "Perdi meu emprego e preciso de ajuda financeira.";

        AiTriageResult aiResult = new AiTriageResult(
                List.of("FINANCEIRA"),
                List.of(new NeedEvidenceDTO(
                        "FINANCEIRA",
                        "Perdi meu emprego"
                )),
                false,
                ""
        );

        when(geminiService.analyze(message))
                .thenReturn(aiResult);

        when(supportService.findByNeedAndLocation(
                "FINANCEIRA", "Crateus", "CE"
        )).thenReturn(List.of());

        TriageResponseDTO response = triageService.analyze(
                new TriageRequestDTO(
                        message, "Crateus", "CE"
                )
        );

        assertFalse(response.urgency().detected());
        assertEquals(
                List.of("FINANCEIRA"),
                response.needs()
        );
        assertEquals(1, response.evidence().size());
        assertFalse(response.clarificationNeeded());

        verify(geminiService).analyze(message);
        verify(supportService).findByNeedAndLocation(
                "FINANCEIRA", "Crateus", "CE"
        );
    }

    @Test
    void shouldRequestClarificationForVagueMessage() {

        String message =
                "Estou gravida e nao sei o que fazer.";

        AiTriageResult aiResult = new AiTriageResult(
                List.of(),
                List.of(),
                true,
                "Que tipo de apoio voce precisa?"
        );

        when(geminiService.analyze(message))
                .thenReturn(aiResult);

        TriageResponseDTO response = triageService.analyze(
                new TriageRequestDTO(
                        message, "Crateus", "CE"
                )
        );

        assertTrue(response.clarificationNeeded());

        assertEquals(
                "Que tipo de apoio voce precisa?",
                response.clarifyingQuestion()
        );

        assertTrue(response.services().isEmpty());

        verifyNoInteractions(supportService);
    }
}
