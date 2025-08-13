package com.saas.customer_information.repository;

import com.saas.customer_information.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Spring Data JPA repository for the Customer entity.
 * Combines standard CRUD, multi-tenant security, and specification-based queries.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID>, JpaSpecificationExecutor<Customer> {

    // --- Find methods with Tenant ID for security ---

    /**
     * Finds a customer by its ID and Tenant ID.
     * This is the primary method for securely fetching a single customer.
     *
     * @param id       The ID of the customer.
     * @param tenantId The ID of the current tenant.
     * @return an Optional containing the customer if found and belongs to the tenant.
     */
    Optional<Customer> findByIdAndTenantId(UUID id, UUID tenantId);

    /**
     * Finds all customers belonging to a specific tenant.
     *
     * @param tenantId The ID of the current tenant.
     * @return a List of customers for the tenant.
     */
    List<Customer> findByTenantId(UUID tenantId);


    // --- Exists checks with Tenant ID for validation ---

    /**
     * Checks if a customer exists with the given TIN within a specific tenant.
     * Useful for validation to prevent duplicate TINs per tenant.
     *
     * @param tinNo    The TIN to check.
     * @param tenantId The ID of the current tenant.
     * @return true if a customer with the TIN exists for the tenant, false otherwise.
     */
    boolean existsByTinNoAndTenantId(String tinNo, UUID tenantId);

    /**
     * Checks if a customer exists with the given VAT number within a specific tenant.
     * Useful for validation to prevent duplicate VAT numbers per tenant.
     *
     * @param vatNo    The VAT number to check.
     * @param tenantId The ID of the current tenant.
     * @return true if a customer with the VAT number exists for the tenant, false otherwise.
     */
    boolean existsByVatNoAndTenantId(String vatNo, UUID tenantId);

    /**
     * Checks if a customer with the given ID exists within a specific tenant.
     *
     * @param id       The ID of the customer to check.
     * @param tenantId The ID of the current tenant.
     * @return true if a customer with the ID exists for the tenant, false otherwise.
     */
    boolean existsByIdAndTenantId(UUID id, UUID tenantId);
}
