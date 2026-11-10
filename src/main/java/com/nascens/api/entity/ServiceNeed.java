
package com.nascens.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@Entity
@Table(name = "service_needs")
@Getter
@Setter
@NoArgsConstructor
public class ServiceNeed {

    @EmbeddedId
    private ServiceNeedId id;

    @MapsId("serviceId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private SupportService service;

    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @EqualsAndHashCode
    public static class ServiceNeedId implements Serializable {

        @Column(name = "service_id", nullable = false)
        private Long serviceId;

        @Column(name = "need_type", nullable = false, length = 30)
        private String needType;
    }
}
