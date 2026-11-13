
package com.nascens.api.service;

import com.nascens.api.dto.SupportServiceDTO;
import com.nascens.api.repository.SupportServiceRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class SupportServiceService {

    private final SupportServiceRepository repository;

    private static final Set<String> VALID_NEEDS = Set.of(
            "FINANCEIRA",
            "EMOCIONAL",
            "SAUDE",
            "MORADIA",
            "JURIDICA",
            "VIOLENCIA",
            "APOIO_FAMILIAR",
            "ACADEMICA"
    );

    @Transactional(readOnly = true)
    public List<SupportServiceDTO> findByNeedAndLocation(
            String need,
            String city,
            String state
    ) {

        String needType = need.trim()
                .toUpperCase(Locale.ROOT);

        String cityName = city.trim();

        String stateCode = state.trim()
                .toUpperCase(Locale.ROOT);

        if (!VALID_NEEDS.contains(needType)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Tipo de necessidade invalido"
            );
        }

        if (cityName.isBlank()
                || !stateCode.matches("[A-Z]{2}")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cidade ou estado invalido"
            );
        }

        return repository.findByNeedAndLocation(
                        needType,
                        cityName,
                        stateCode
                )
                .stream()
                .map(SupportServiceDTO::fromEntity)
                .toList();
    }
}
