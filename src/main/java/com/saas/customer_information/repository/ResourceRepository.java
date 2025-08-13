package com.saas.customer_information.repository;

import com.saas.customer_information.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ResourceRepository extends JpaRepository<Resource, UUID> {

    boolean existsByTenantIdAndResourceName(UUID tenantId, String resourceName);

    boolean existsByTenantIdAndResourceNameAndIdNot(UUID tenantId, String resourceName, UUID id);

    List<Resource> findByTenantId(UUID tenantId);

    Optional<Resource> findByTenantIdAndResourceName(UUID tenantId, String resourceName);

    
}
