package com.nascens.api.service;

import com.nascens.api.dto.TriageResponseDTO;
import com.nascens.api.dto.UrgencyDTO;
import com.nascens.api.dto.UrgencyType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class TriageSemanticUrgencyTest {

    @Test
    void devePriorizarAlertaSemanticoSemChamarTriagemDeNecessidades() {
        GeminiTriageService gemini = mock(GeminiTriageService.class);
        RecommendationService recommendation = mock(RecommendationService.class);
        UrgencyScreeningService regex = mock(UrgencyScreeningService.class);
        SemanticUrgencyService semantic = mock(SemanticUrgencyService.class);

        when(regex.analyze(anyString())).thenReturn(UrgencyDTO.noAlert());
        when(semantic.analyze(anyString())).thenReturn(
                new UrgencyDTO(true, List.of(UrgencyType.SELF_HARM), List.of("Ligue 192"))
        );

        TriageService triage = new TriageService(gemini, recommendation, regex);
        triage.setSemanticUrgencyService(semantic);
        TriageResponseDTO response = triage.analyzeMessages(
                List.of("Estou pensando em finalizar minha própria vida."), "Crateús", "CE"
        );

        assertTrue(response.urgency().detected());
        assertTrue(response.urgency().types().contains(UrgencyType.SELF_HARM));
        assertEquals(List.of("EMOCIONAL"), response.needs());
        assertTrue(response.services().isEmpty());
        verifyNoInteractions(gemini, recommendation);
    }

    @Test
    void regrasLocaisContinuamTendoPrioridade() {
        GeminiTriageService gemini = mock(GeminiTriageService.class);
        RecommendationService recommendation = mock(RecommendationService.class);
        UrgencyScreeningService regex = mock(UrgencyScreeningService.class);
        SemanticUrgencyService semantic = mock(SemanticUrgencyService.class);

        when(regex.analyze(anyString())).thenReturn(
                new UrgencyDTO(true, List.of(UrgencyType.MEDICAL), List.of("Ligue 192"))
        );

        TriageService triage = new TriageService(gemini, recommendation, regex);
        triage.setSemanticUrgencyService(semantic);
        TriageResponseDTO response = triage.analyzeMessages(
                List.of("Estou com sangramento intenso."), "Crateús", "CE"
        );

        assertTrue(response.urgency().detected());
        assertTrue(response.urgency().types().contains(UrgencyType.MEDICAL));
        verifyNoInteractions(semantic, gemini, recommendation);
    }
}
