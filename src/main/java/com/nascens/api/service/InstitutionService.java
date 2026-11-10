package com.nascens.api.service;

import com.nascens.api.dto.InstitutionDTO;
import com.nascens.api.repository.InstitutionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstitutionService {

    private final InstitutionRepository institutionRepository;

    public List<InstitutionDTO> findAll() {
        return institutionRepository
                .findByVerifiedTrueAndActiveTrue()
                .stream()
                .map(InstitutionDTO::fromEntity)
                .toList();
    }
}
