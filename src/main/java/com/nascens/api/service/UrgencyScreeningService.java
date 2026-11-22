
package com.nascens.api.service;

import com.nascens.api.dto.UrgencyDTO;
import com.nascens.api.dto.UrgencyType;

import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class UrgencyScreeningService {

    private static final Map<UrgencyType, List<Pattern>> RULES =
            Map.of(

                    UrgencyType.MEDICAL, patterns(
                            "\\bsangramento\\b",
                            "\\bestou sangrando\\b",
                            "\\bsangrando muito\\b",
                            "\\bdor (?:muito )?forte (?:na barriga|no abdomen)\\b",
                            "\\bdor abdominal (?:forte|intensa|persistente)\\b",
                            "\\bconvuls(?:ao|oes)\\b",
                            "\\bdesmai(?:ei|o|ou)\\b",
                            "\\bfalta de ar\\b",
                            "\\bnao consigo respirar\\b",
                            "\\bdificuldade (?:para|de) respirar\\b",
                            "\\bdor no peito\\b",
                            "\\bvisao turva\\b",
                            "\\bminha bolsa (?:rompeu|estourou)\\b",
                            "\\bperdi liquido amniotico\\b",
                            "\\bbebe (?:nao mexe|parou de mexer)\\b",
                            "\\bdor de cabeca (?:forte|intensa|que nao passa)\\b",
                            "\\bvisao (?:esta |ficou )?turva\\b",
                            "\\bfebre (?:de )?(?:37[.,][89]\\d*|3[8-9](?:[.,]\\d+)?|4[0-2](?:[.,]\\d+)?)(?:\\s*(?:graus|°c))?\\b",
                            "\\bfebre (?:muito )?alta\\b"
                    ),

                    UrgencyType.VIOLENCE, patterns(
                            "\\bestou (?:sendo )?ameacad[ao]\\b",
                            "\\bestao me ameacando\\b",
                            "\\b(?:ele|ela|meu marido|meu namorado|meu companheiro) (?:esta )?me ameac(?:a|ando)\\b",
                            "\\bme ameac(?:ou|aram) de morte\\b",
                            "\\bestou apanhando\\b",
                            "\\bestao me batendo\\b",
                            "\\b(?:ele|ela|meu marido) esta me batendo\\b",
                            "\\bestou em perigo agora\\b",
                            "\\b(?:ele|ela) vai me matar\\b",
                            "\\b(?:ele|ela|meu marido|meu namorado|meu companheiro) me bateu\\b",
                            "\\bme agrediu\\b"
                    ),

                    UrgencyType.SELF_HARM, patterns(

                            // Intenção explícita de suicídio
                            "\\b(?:quero|vou|penso em|estou pensando em|pretendo) me matar\\b",

                            "\\b(?:quero|vou|pretendo) tirar (?:a )?minha (?:propria )?vida\\b",

                            // Pensamentos de tirar a própria vida,
                            // inclusive com a palavra "seriamente"
                            "\\b(?:penso|estou pensando|tenho pensado)(?: seriamente)? em tirar (?:a )?minha (?:propria )?vida\\b",

                            // Pensamentos explícitos de suicídio
                            "\\b(?:penso|estou pensando)(?: seriamente)? em suicidio\\b",

                            "\\b(?:vou|pretendo|quero) me suicidar\\b",

                            // Intenção de autoagressão
                            "\\b(?:quero|vou|penso em|estou pensando em) me machucar\\b",

                            // Expressões de desejo de morrer
                            "\\bnao quero mais viver\\b",

                            "\\bnao tenho vontade de viver\\b",

                            "\\b(?:quero|vou) acabar com (?:a )?minha vida\\b",


                            "\\b(?:quero|vou|pretendo|queria|penso em|estou pensando(?: seriamente)? em|tenho pensado em) (?:tirar|finalizar|encerrar|arrancar|acabar com) (?:a )?minha (?:propria )?vida\\b",


                            // Vontade explícita de suicídio
                            "\\b(?:tenho|estou com) vontade de (?:me matar|tirar minha (?:propria )?vida)\\b"
                    )
            );

    public UrgencyDTO analyze(String message) {

        if (message == null || message.isBlank()) {
            return UrgencyDTO.noAlert();
        }

        String normalized = normalize(message);

        Set<UrgencyType> detected =
                EnumSet.noneOf(UrgencyType.class);

        for (var entry : RULES.entrySet()) {

            if (matches(normalized, entry.getValue())) {
                detected.add(entry.getKey());
            }
        }

        if (detected.isEmpty()) {
            return UrgencyDTO.noAlert();
        }

        List<String> actions = new ArrayList<>();

        if (detected.contains(UrgencyType.MEDICAL)) {
            actions.add(
                    "Possivel sinal de alerta na gestacao. " +
                            "Procure atendimento medico imediatamente, " +
                            "preferencialmente em uma maternidade ou " +
                            "servico de urgencia. Se houver emergencia, " +
                            "ligue 192 (SAMU)."
            );
        }

        if (detected.contains(UrgencyType.VIOLENCE)) {
            actions.add(
                    "Se houver perigo imediato, procure um local " +
                            "seguro, se possivel, e ligue 190. " +
                            "Para orientacao e acesso a rede de apoio " +
                            "a mulheres em situacao de violencia, " +
                            "ligue 180."
            );
        }

        if (detected.contains(UrgencyType.SELF_HARM)) {
            actions.add(
                    "Se voce corre risco de se machucar, " +
                            "procure atendimento de emergencia agora " +
                            "ou ligue 192. Se for seguro, busque a " +
                            "companhia de uma pessoa de confianca. " +
                            "O CVV oferece apoio emocional pelo 188, " +
                            "mas nao substitui atendimento de emergencia."
            );
        }

        return new UrgencyDTO(
                true,
                new ArrayList<>(detected),
                actions
        );
    }

    private static List<Pattern> patterns(String... rules) {

        return Arrays.stream(rules)
                .map(Pattern::compile)
                .toList();
    }

    private boolean matches(
            String text,
            List<Pattern> patterns
    ) {

        for (Pattern pattern : patterns) {

            Matcher matcher = pattern.matcher(text);

            while (matcher.find()) {

                if (!isNegated(text, matcher.start())) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean isNegated(String text, int start) {

        String before = text.substring(0, start);

        int boundary = Math.max(
                Math.max(
                        before.lastIndexOf('.'),
                        before.lastIndexOf(',')
                ),
                Math.max(
                        before.lastIndexOf(';'),
                        Math.max(
                                before.lastIndexOf('!'),
                                before.lastIndexOf('?')
                        )
                )
        );

        String context = before.substring(boundary + 1)
                .trim();

        if (context.isBlank()) {
            return false;
        }

        String[] words = context.split("\\s+");

        int first = Math.max(0, words.length - 3);

        for (int i = first; i < words.length; i++) {

            if (Set.of("nao", "sem", "nunca", "jamais")
                    .contains(words[i])) {
                return true;
            }
        }

        return false;
    }

    private String normalize(String text) {

        return Normalizer.normalize(
                        text,
                        Normalizer.Form.NFD
                )
                .replaceAll("\\p{M}+", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", " ")
                .trim();
    }
}
