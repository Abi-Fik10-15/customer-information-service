package com.saas.customer_information.repository;

import com.saas.customer_information.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ItemRepository extends JpaRepository<Item, UUID>, JpaSpecificationExecutor<Item> {

    /**
     * Finds an item by its ID and Tenant ID for secure fetching.
     *
     * @param id The ID of the item.
     * @param tenantId The ID of the current tenant.
     * @return an Optional containing the item if found for the tenant.
     */
    Optional<Item> findByIdAndTenantId(UUID id, UUID tenantId);

    /**
     * Finds all items belonging to a specific tenant.
     *
     * @param tenantId The ID of the current tenant.
     * @return a List of items for the tenant.
     */
    List<Item> findByTenantId(UUID tenantId);

    /**
     * Checks if an item with the given item code exists for a specific tenant.
     *
     * @param itemCode The item code to check.
     * @param tenantId The ID of the current tenant.
     * @return true if an item with that code exists for the tenant, false otherwise.
     */
    boolean existsByItemCodeAndTenantId(String itemCode, UUID tenantId);
}