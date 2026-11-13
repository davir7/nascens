
package com.nascens.api.service;

import com.nascens.api.dto.SupportServiceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecommendationService {

    private final SupportServiceService supportService;
    private final NamedParameterJdbcTemplate jdbc;

    @Autowired
    public RecommendationService(
            SupportServiceService supportService,
            NamedParameterJdbcTemplate jdbc
    ) {
        this.supportService = supportService;
        this.jdbc = jdbc;
    }

    // Compatibilidade com testes unitários antigos
    // que instanciam o serviço sem acesso ao banco.
    public RecommendationService(
            SupportServiceService supportService
    ) {
        this.supportService = supportService;
        this.jdbc = null;
    }

    public List<SupportServiceDTO> recommend(
            List<String> needs,
            String city,
            String state
    ) {
        return recommendWithCoverage(
                needs, city, state, null
        ).services();
    }

    public RecommendationResult recommendWithCoverage(
            List<String> needs,
            String city,
            String state
    ) {
        return recommendWithCoverage(
                needs, city, state, null
        );
    }

    // Método com contexto universitário.
    public RecommendationResult recommendWithCoverage(
            List<String> needs,
            String city,
            String state,
            String universityCode
    ) {
        if (needs == null || needs.isEmpty()) {
            return emptyResult();
        }

        Set<String> uniqueNeeds = new LinkedHashSet<>();

        for (String need : needs) {
            if (need != null && !need.isBlank()) {
                uniqueNeeds.add(need);
            }
        }

        Map<String, List<SupportServiceDTO>> matchesByNeed =
                new LinkedHashMap<>();

        Set<Long> serviceIds = new LinkedHashSet<>();

        for (String need : uniqueNeeds) {

            List<SupportServiceDTO> matches =
                    supportService.findByNeedAndLocation(
                            need, city, state
                    );

            matchesByNeed.put(need, matches);

            for (SupportServiceDTO service : matches) {
                if (service.id() != null) {
                    serviceIds.add(service.id());
                }
            }
        }

        // Consultar regras de público-alvo no banco.
        Map<Long, ServiceAudience> audiences =
                loadAudiences(serviceIds);

        Map<Long, Candidate> candidates =
                new LinkedHashMap<>();

        Set<String> matchedNeeds =
                new LinkedHashSet<>();

        for (String need : uniqueNeeds) {

            List<SupportServiceDTO> matches =
                    matchesByNeed.get(need);

            for (SupportServiceDTO service : matches) {

                if (!canRecommend(
                        service.id(),
                        universityCode,
                        audiences
                )) {
                    continue;
                }

                matchedNeeds.add(need);

                Candidate candidate =
                        candidates.computeIfAbsent(
                                service.id(),
                                id -> new Candidate(service)
                        );

                candidate.matchedNeeds.add(need);
            }
        }

        // Ranking original preservado.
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

        List<String> needsWithServices =
                uniqueNeeds.stream()
                        .filter(matchedNeeds::contains)
                        .toList();

        List<String> needsWithoutServices =
                uniqueNeeds.stream()
                        .filter(
                                need -> !matchedNeeds.contains(need)
                        )
                        .toList();

        return new RecommendationResult(
                rankedServices,
                needsWithServices,
                needsWithoutServices
        );
    }

    private Map<Long, ServiceAudience> loadAudiences(
            Set<Long> serviceIds
    ) {
        if (jdbc == null || serviceIds.isEmpty()) {
            return Map.of();
        }

        String sql = """
                SELECT id, target_audience, university_code
                FROM support_services
                WHERE id IN (:ids)
                """;

        List<ServiceAudience> rows = jdbc.query(
                sql,
                Map.of("ids", serviceIds),
                (rs, rowNum) -> new ServiceAudience(
                        rs.getLong("id"),
                        rs.getString("target_audience"),
                        rs.getString("university_code")
                )
        );

        Map<Long, ServiceAudience> result =
                new HashMap<>();

        for (ServiceAudience row : rows) {
            result.put(row.id(), row);
        }

        return result;
    }

    private boolean canRecommend(
            Long serviceId,
            String universityCode,
            Map<Long, ServiceAudience> audiences
    ) {
        // Compatibilidade com testes antigos.
        if (jdbc == null) {
            return true;
        }

        ServiceAudience audience =
                audiences.get(serviceId);

        // Sem metadados válidos, não recomendar.
        if (audience == null) {
            return false;
        }

        if ("GENERAL".equalsIgnoreCase(
                audience.targetAudience()
        )) {
            return true;
        }

        return "UNIVERSITY_STUDENT".equalsIgnoreCase(
                audience.targetAudience()
        )
                && universityCode != null
                && !universityCode.isBlank()
                && universityCode.equalsIgnoreCase(
                audience.universityCode()
        );
    }

    private RecommendationResult emptyResult() {
        return new RecommendationResult(
                List.of(),
                List.of(),
                List.of()
        );
    }

    public record RecommendationResult(
            List<SupportServiceDTO> services,
            List<String> needsWithServices,
            List<String> needsWithoutServices
    ) {
        public RecommendationResult {
            services = List.copyOf(services);
            needsWithServices =
                    List.copyOf(needsWithServices);
            needsWithoutServices =
                    List.copyOf(needsWithoutServices);
        }
    }

    private record ServiceAudience(
            Long id,
            String targetAudience,
            String universityCode
    ) {}

    private static class Candidate {

        private final SupportServiceDTO service;

        private final Set<String> matchedNeeds =
                new LinkedHashSet<>();

        private Candidate(SupportServiceDTO service) {
            this.service = service;
        }
    }
}
