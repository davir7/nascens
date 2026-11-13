
package com.nascens.api.service;

import com.nascens.api.dto.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TriageConversationServiceTest {

    private GeminiTriageService geminiService;
    private SupportServiceService supportService;
    private TriageConversationService conversationService;

    @BeforeEach
    void setup() {

        geminiService = mock(GeminiTriageService.class);
        supportService = mock(SupportServiceService.class);

        TriageService triageService = new TriageService(
                geminiService,
                new RecommendationService(supportService),
                new UrgencyScreeningService()
        );

        conversationService =
                new TriageConversationService(triageService);
    }

    @Test
    void shouldPreserveConversationContext() {

        List<String> messages = List.of(
                "Estou gravida e nao sei o que fazer.",
                "Perdi meu emprego e preciso de ajuda financeira."
        );

        String context = String.join("\n\n", messages);

        AiTriageResult aiResult = new AiTriageResult(
                List.of("FINANCEIRA"),
                List.of(new NeedEvidenceDTO(
                        "FINANCEIRA",
                        "Perdi meu emprego"
                )),
                false,
                ""
        );

        when(geminiService.analyze(context))
                .thenReturn(aiResult);

        when(supportService.findByNeedAndLocation(
                "FINANCEIRA", "Crateús", "CE"
        )).thenReturn(List.of());

        TriageResponseDTO response =
                conversationService.analyze(
                        new TriageConversationRequestDTO(
                                messages, "Crateús", "CE"
                        )
                );

        assertEquals(
                List.of("FINANCEIRA"),
                response.needs()
        );

        assertFalse(response.urgency().detected());

        verify(geminiService).analyze(context);
    }

    @Test
    void shouldDetectUrgencyInSecondMessage() {

        TriageResponseDTO response =
                conversationService.analyze(
                        new TriageConversationRequestDTO(
                                List.of(
                                        "Estou gravida e preciso de ajuda.",
                                        "Meu namorado esta me ameacando agora."
                                ),
                                "Crateús",
                                "CE"
                        )
                );

        assertTrue(response.urgency().detected());

        assertTrue(
                response.urgency().types()
                        .contains(UrgencyType.VIOLENCE)
        );

        verifyNoInteractions(
                geminiService,
                supportService
        );
    }

    @Test
    void shouldRejectBlankMessages() {

        TriageConversationRequestDTO request =
                new TriageConversationRequestDTO(
                        List.of("Estou gravida.", "  "),
                        "Crateús",
                        "CE"
                );

        ResponseStatusException exception =
                assertThrows(
                        ResponseStatusException.class,
                        () -> conversationService.analyze(request)
                );

        assertEquals(
                HttpStatus.BAD_REQUEST,
                exception.getStatusCode()
        );
    }

    @Test
    void shouldRejectLongConversation() {

        TriageConversationRequestDTO request =
                new TriageConversationRequestDTO(
                        List.of(
                                "a".repeat(1490),
                                "b".repeat(20)
                        ),
                        "Crateús",
                        "CE"
                );

        assertThrows(
                ResponseStatusException.class,
                () -> conversationService.analyze(request)
        );
    }

    @Test
    void shouldRejectTooManyMessages() {

        TriageConversationRequestDTO request =
                new TriageConversationRequestDTO(
                        List.of(
                                "Mensagem um",
                                "Mensagem dois",
                                "Mensagem tres",
                                "Mensagem quatro",
                                "Mensagem cinco",
                                "Mensagem seis"
                        ),
                        "Crateús",
                        "CE"
                );

        assertThrows(
                ResponseStatusException.class,
                () -> conversationService.analyze(request)
        );
    }
}
