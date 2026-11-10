package com.nascens.api.repository;

import com.nascens.api.entity.ServiceNeed;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceNeedRepository
        extends JpaRepository<ServiceNeed, ServiceNeed.ServiceNeedId> {

    List<ServiceNeed> findById_NeedType(String needType);
}
