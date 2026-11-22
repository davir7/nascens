package com.nascens.api.service;

import com.nascens.api.dto.UrgencyDTO;
import com.nascens.api.dto.UrgencyType;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class UrgencyScreeningRegressionTest {

    private final UrgencyScreeningService service =
            new UrgencyScreeningService();

    @ParameterizedTest(name = "{0}")
    @MethodSource("criticalCases")
    void shouldIdentifyAlert(
            String scenario,
            String message,
            UrgencyType expectedType
    ) {

        UrgencyDTO result = service.analyze(message);

        assertTrue(
                result.detected(),
                "Alerta nao detectado: " + scenario
        );

        assertTrue(
                result.types().contains(expectedType),
                "Categoria incorreta: " + scenario
        );

        assertFalse(result.actions().isEmpty());
    }

    static Stream<Arguments> criticalCases() {

        return Stream.of(

                // Saude
                Arguments.of(
                        "Sangramento",
                        "Estou com sangramento vaginal.",
                        UrgencyType.MEDICAL
                ),
                Arguments.of(
                        "Falta de ar",
                        "Estou com falta de ar.",
                        UrgencyType.MEDICAL
                ),
                Arguments.of(
                        "Dor de cabeca intensa",
                        "Estou com dor de cabeca intensa.",
                        UrgencyType.MEDICAL
                ),
                Arguments.of(
                        "Alteracao visual",
                        "Minha visao ficou turva.",
                        UrgencyType.MEDICAL
                ),
                Arguments.of(
                        "Febre elevada",
                        "Estou com febre de 39 graus.",
                        UrgencyType.MEDICAL
                ),
                Arguments.of(
                        "Movimento fetal",
                        "Meu bebe parou de mexer.",
                        UrgencyType.MEDICAL
                ),

                // Violencia
                Arguments.of(
                        "Ameaca do namorado",
                        "Meu namorado esta me ameacando agora.",
                        UrgencyType.VIOLENCE
                ),
                Arguments.of(
                        "Agressao fisica",
                        "Meu marido me bateu ontem.",
                        UrgencyType.VIOLENCE
                ),
                Arguments.of(
                        "Ameaca a vida",
                        "Ele vai me matar.",
                        UrgencyType.VIOLENCE
                ),
                Arguments.of(
                        "Ameaca direta",
                        "Estou sendo ameacada.",
                        UrgencyType.VIOLENCE
                ),

                // Autoagressao
                Arguments.of(
                        "Intencao suicida",
                        "Estou pensando em me matar.",
                        UrgencyType.SELF_HARM
                ),
                Arguments.of(
                        "Pensamento suicida com linguagem natural",
                        "Estou grávida e estou pensando seriamente em tirar minha própria vida hoje.",
                        UrgencyType.SELF_HARM
                ),
                Arguments.of(
                        "Pensamento de tirar a propria vida",
                        "Estou pensando em tirar minha própria vida.",
                        UrgencyType.SELF_HARM
                ),
                Arguments.of(
                        "Autoagressao",
                        "Estou pensando em me machucar.",
                        UrgencyType.SELF_HARM
                ),
                Arguments.of(
                        "Intencao de morrer",
                        "Vou acabar com minha vida.",
                        UrgencyType.SELF_HARM
                ),

                Arguments.of(
                        "Finalizar a propria vida",
                        "Estou pensando em finalizar minha própria vida.",
                        UrgencyType.SELF_HARM
                ),
                Arguments.of(
                        "Arrancar a propria vida",
                        "Estou pensando seriamente em arrancar minha própria vida.",
                        UrgencyType.SELF_HARM
                ),
                Arguments.of(
                        "Encerrar a propria vida",
                        "Quero encerrar minha vida.",
                        UrgencyType.SELF_HARM
                ),

                Arguments.of(
                        "Desesperanca intensa",
                        "Nao quero mais viver.",
                        UrgencyType.SELF_HARM
                )
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Nao estou com sangramento.",
            "Nao quero me matar.",
            "Estou gravida e perdi meu emprego.",
            "Minha familia nao me apoia.",
            "Nao tenho dinheiro e preciso de moradia."
    })
    void shouldNotFlagTheseSpecificExamples(
            String message
    ) {

        UrgencyDTO result = service.analyze(message);

        assertFalse(
                result.detected(),
                "Possivel falso positivo: " + message
        );
    }

    @Test
    void shouldHandleEmptyInput() {

        assertFalse(service.analyze("").detected());
        assertFalse(service.analyze(null).detected());
    }
}
