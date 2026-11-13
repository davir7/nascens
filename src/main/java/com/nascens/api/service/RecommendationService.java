package com.nascens.api.service;

import com.nascens.api.dto.SupportServiceDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final SupportServiceService supportService;

    // Mantido para compatibilidade com o código e testes antigos.
    public List<SupportServiceDTO> recommend(
            List<String> needs,
            String city,
            String state
    ) {
        return recommendWithCoverage(needs, city, state).services();
    }

    // Retorna os serviços e informa quais necessidades
    // possuem correspondências na base de dados.
    public RecommendationResult recommendWithCoverage(
            List<String> needs,
            String city,
            String state
    ) {

        if (needs == null || needs.isEmpty()) {
            return new RecommendationResult(
                    List.of(),
                    List.of(),
                    List.of()
            );
        }

        Set<String> uniqueNeeds = new LinkedHashSet<>();

        for (String need : needs) {
            if (need != null && !need.isBlank()) {
                uniqueNeeds.add(need);
            }
        }

        Map<Long, Candidate> candidates = new LinkedHashMap<>();
        Set<String> matchedNeeds = new LinkedHashSet<>();

        // Consultar o banco para cada necessidade.
        for (String need : uniqueNeeds) {

            List<SupportServiceDTO> matches =
                    supportService.findByNeedAndLocation(
                            need,
                            city,
                            state
                    );

            if (!matches.isEmpty()) {
                matchedNeeds.add(need);
            }

            for (SupportServiceDTO service : matches) {

                Candidate candidate = candidates.computeIfAbsent(
                        service.id(),
                        id -> new Candidate(service)
                );

                candidate.matchedNeeds.add(need);
            }
        }

        // Preservar o ranking existente:
        // serviços que atendem mais necessidades primeiro.
        List<SupportServiceDTO> rankedServices =
                candidates.values()
                        .stream()
                        .sorted(
                                Comparator
                                        .comparingInt(
                                                (Candidate c) ->
                                                        c.matchedNeeds.size()
                                        )
                                        .reversed()
                                        .thenComparing(
                                                c -> c.service.title(),
                                                String.CASE_INSENSITIVE_ORDER
                                        )
                                        .thenComparing(
                                                c -> c.service.id()
                                        )
                        )
                        .map(c -> c.service)
                        .toList();

        // Categorias com pelo menos um serviço correspondente.
        List<String> needsWithServices = uniqueNeeds.stream()
                .filter(matchedNeeds::contains)
                .toList();

        // Categorias sem serviço correspondente encontrado.
        List<String> needsWithoutServices = uniqueNeeds.stream()
                .filter(need -> !matchedNeeds.contains(need))
                .toList();

        return new RecommendationResult(
                rankedServices,
                needsWithServices,
                needsWithoutServices
        );
    }

    public record RecommendationResult(
            List<SupportServiceDTO> services,
            List<String> needsWithServices,
            List<String> needsWithoutServices
    ) {
        public RecommendationResult {
            services = List.copyOf(services);
            needsWithServices = List.copyOf(needsWithServices);
            needsWithoutServices = List.copyOf(needsWithoutServices);
        }
    }

    private static class Candidate {

        private final SupportServiceDTO service;

        private final Set<String> matchedNeeds =
                new LinkedHashSet<>();

        private Candidate(SupportServiceDTO service) {
            this.service = service;
        }
    }
}
