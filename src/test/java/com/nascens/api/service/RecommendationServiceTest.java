
package com.nascens.api.service;

import com.nascens.api.dto.SupportServiceDTO;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RecommendationServiceTest {

    private SupportServiceService supportService;
    private RecommendationService recommendationService;

    @BeforeEach
    void setup() {

        supportService = mock(SupportServiceService.class);

        recommendationService =
                new RecommendationService(supportService);
    }

    @Test
    void shouldPrioritizeMultipleNeeds() {

        SupportServiceDTO cras = createService(
                1L, "CRAS I"
        );

        SupportServiceDTO social = createService(
                2L, "Disque Social 121"
        );

        when(supportService.findByNeedAndLocation(
                "FINANCEIRA", "Crateús", "CE"
        )).thenReturn(List.of(social, cras));

        when(supportService.findByNeedAndLocation(
                "APOIO_FAMILIAR", "Crateús", "CE"
        )).thenReturn(List.of(cras));

        List<SupportServiceDTO> result =
                recommendationService.recommend(
                        List.of(
                                "FINANCEIRA",
                                "APOIO_FAMILIAR"
                        ),
                        "Crateús",
                        "CE"
                );

        assertEquals(2, result.size());

        assertEquals(
                "CRAS I",
                result.get(0).title()
        );

        assertEquals(
                "Disque Social 121",
                result.get(1).title()
        );
    }

    @Test
    void shouldNotDuplicateServices() {

        SupportServiceDTO cras = createService(
                1L, "CRAS I"
        );

        when(supportService.findByNeedAndLocation(
                "FINANCEIRA", "Crateús", "CE"
        )).thenReturn(List.of(cras));

        when(supportService.findByNeedAndLocation(
                "APOIO_FAMILIAR", "Crateús", "CE"
        )).thenReturn(List.of(cras));

        List<SupportServiceDTO> result =
                recommendationService.recommend(
                        List.of(
                                "FINANCEIRA",
                                "APOIO_FAMILIAR"
                        ),
                        "Crateús",
                        "CE"
                );

        assertEquals(1, result.size());
    }

    @Test
    void shouldSortTiesAlphabetically() {

        SupportServiceDTO b = createService(
                2L, "Servico B"
        );

        SupportServiceDTO a = createService(
                1L, "Servico A"
        );

        when(supportService.findByNeedAndLocation(
                "FINANCEIRA", "Crateús", "CE"
        )).thenReturn(List.of(b, a));

        List<SupportServiceDTO> result =
                recommendationService.recommend(
                        List.of("FINANCEIRA"),
                        "Crateús",
                        "CE"
                );

        assertEquals(
                "Servico A",
                result.get(0).title()
        );
    }

    @Test
    void shouldReturnEmptyListWithoutNeeds() {

        List<SupportServiceDTO> result =
                recommendationService.recommend(
                        List.of(),
                        "Crateús",
                        "CE"
                );

        assertTrue(result.isEmpty());

        verifyNoInteractions(supportService);
    }

    private SupportServiceDTO createService(
            Long id,
            String title
    ) {

        return new SupportServiceDTO(
                id,
                title,
                "Descricao ficticia para teste",
                "PRESENCIAL",
                "MUNICIPAL",
                id,
                "Instituicao de teste",
                "Crateús",
                "CE",
                null,
                null,
                null,
                null,
                "Endereco ficticio"
        );
    }
}
