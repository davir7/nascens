package com.nascens.api.service;

import com.nascens.api.dto.UrgencyDTO;
import com.nascens.api.dto.UrgencyType;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UrgencyScreeningServiceTest {

    private UrgencyScreeningService service;

    @BeforeEach
    void setup() {
        service = new UrgencyScreeningService();
    }

    @Test
    void shouldDetectMedicalAlert() {

        UrgencyDTO result = service.analyze(
                "Estou gravida e com sangramento vaginal."
        );

        assertTrue(result.detected());
        assertTrue(
                result.types().contains(UrgencyType.MEDICAL)
        );
        assertFalse(result.actions().isEmpty());
    }

    @Test
    void shouldDetectViolence() {

        UrgencyDTO result = service.analyze(
                "Meu namorado esta me ameacando agora."
        );

        assertTrue(result.detected());
        assertTrue(
                result.types().contains(UrgencyType.VIOLENCE)
        );
    }

    @Test
    void shouldDetectSelfHarm() {

        UrgencyDTO result = service.analyze(
                "Estou pensando em me matar."
        );

        assertTrue(result.detected());
        assertTrue(
                result.types().contains(UrgencyType.SELF_HARM)
        );
    }

    @Test
    void shouldDetectMultipleAlerts() {

        UrgencyDTO result = service.analyze(
                "Estou sangrando e meu namorado esta me ameacando."
        );

        assertTrue(result.detected());
        assertEquals(2, result.types().size());
        assertTrue(
                result.types().contains(UrgencyType.MEDICAL)


        );
        assertTrue(
                result.types().contains(UrgencyType.VIOLENCE)
        );
    }

    @Test
    void shouldHandleSimpleNegation() {

        UrgencyDTO result = service.analyze(
                "Nao quero me matar e nao estou com sangramento."
        );

        assertFalse(result.detected());
    }

    @Test
    void shouldNotFlagOrdinaryFinancialRequest() {

        UrgencyDTO result = service.analyze(
                "Perdi meu emprego e preciso de ajuda financeira."
        );

        assertFalse(result.detected());
        assertTrue(result.types().isEmpty());
    }
}
