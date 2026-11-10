
package com.nascens.api.repository;

import com.nascens.api.entity.SupportService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SupportServiceRepository
        extends JpaRepository<SupportService, Long> {

    List<SupportService> findByInstitutionIdAndActiveTrue(
            Long institutionId
    );

    @Query("""
        SELECT s
        FROM SupportService s
        JOIN FETCH s.institution i
        WHERE s.active = true
          AND i.active = true
          AND i.verified = true

          AND EXISTS (
              SELECT sn
              FROM ServiceNeed sn
              WHERE sn.service = s
                AND sn.id.needType = :needType
          )

          AND (
              (
                  s.modality = 'REMOTO'
                  AND (
                      s.coverage = 'NACIONAL'

                      OR (
                          s.coverage = 'ESTADUAL'
                          AND LOWER(i.state) = LOWER(:state)
                      )

                      OR (
                          s.coverage = 'MUNICIPAL'
                          AND LOWER(i.state) = LOWER(:state)
                          AND LOWER(i.city) = LOWER(:city)
                      )
                  )
              )

              OR (
                  s.modality IN ('PRESENCIAL', 'HIBRIDO')
                  AND LOWER(i.state) = LOWER(:state)
                  AND LOWER(i.city) = LOWER(:city)
              )
          )
        """)
    List<SupportService> findByNeedAndLocation(
            @Param("needType") String needType,
            @Param("city") String city,
            @Param("state") String state
    );
}
