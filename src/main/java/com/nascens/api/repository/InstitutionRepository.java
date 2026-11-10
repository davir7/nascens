package com.nascens.api.repository;

import com.nascens.api.entity.Institution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InstitutionRepository
        extends JpaRepository<Institution, Long> {

    List<Institution> findByVerifiedTrueAndActiveTrue();

    List<Institution> findByCityIgnoreCaseAndStateIgnoreCaseAndVerifiedTrueAndActiveTrue(
            String city, String state
    );
}
