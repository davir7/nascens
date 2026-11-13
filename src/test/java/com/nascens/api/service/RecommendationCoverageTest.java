
package com.nascens.api.service;

import com.nascens.api.dto.SupportServiceDTO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RecommendationCoverageTest {

    @Mock
    private SupportServiceService supportService;

    @InjectMocks
    private RecommendationService recommendationService;

    @Test
    void shouldIdentifyNeedsWithAndWithoutServices() {

        SupportServiceDTO cras = new SupportServiceDTO(
                8L,
                "Acolhimento CRAS I",
                "Orientacao socioassistencial",
                "PRESENCIAL",
                "MUNICIPAL",
                8L,
                "CRAS I",
                "Crateús",
                "CE",
                null,
                null,
                null,
                null,
                null
        );

        when(supportService.findByNeedAndLocation(
                "FINANCEIRA",
                "Crateús",
                "CE"
        )).thenReturn(List.of(cras));

        when(supportService.findByNeedAndLocation(
                "MORADIA",
                "Crateús",
                "CE"
        )).thenReturn(List.of());

        var result = recommendationService.recommendWithCoverage(
                List.of("FINANCEIRA", "MORADIA"),
                "Crateús",
                "CE"
        );

        assertEquals(
                List.of("FINANCEIRA"),
                result.needsWithServices()
        );

        assertEquals(
                List.of("MORADIA"),
                result.needsWithoutServices()
        );

        assertEquals(1, result.services().size());
        assertEquals(8L, result.services().get(0).id());
    }
}
