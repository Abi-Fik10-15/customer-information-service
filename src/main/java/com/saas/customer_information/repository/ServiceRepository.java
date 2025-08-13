package com.saas.customer_information.repository;

import com.saas.customer_information.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ServiceRepository extends JpaRepository<Service, UUID>, JpaSpecificationExecutor<Service> {

    /**
     * Finds a service by its ID and Tenant ID for secure fetching.
     *
     * @param id The ID of the service.
     * @param tenantId The ID of the current tenant.
     * @return an Optional containing the service if found for the tenant.
     */
    Optional<Service> findByIdAndTenantId(UUID id, UUID tenantId);

    /**
     * Finds all services belonging to a specific tenant.
     *
     * @param tenantId The ID of the current tenant.
     * @return a List of services for the tenant.
     */
    List<Service> findByTenantId(UUID tenantId);

    /**
     * Checks if a service with the given name exists for a specific tenant.
     *
     * @param serviceName The name of the service to check.
     * @param tenantId The ID of the current tenant.
     * @return true if a service with that name exists for the tenant, false otherwise.
     */
    boolean existsByServiceNameAndTenantId(String serviceName, UUID tenantId);
}
