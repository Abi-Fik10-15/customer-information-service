package com.saas.customer_information.service;

import com.saas.customer_information.dto.customer.CustomerRequest;
import com.saas.customer_information.dto.customer.CustomerResponse;
import com.saas.customer_information.dto.response.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

/**
 * Service interface for managing customers.
 * Defines the business operations related to customers.
 */
public interface CustomerService {

    /**
     * Creates a new customer for a given tenant.
     *
     * @param tenantId The ID of the tenant creating the customer.
     * @param customerRequest The DTO containing the new customer's data.
     * @return An ApiResponse containing the created CustomerResponse.
     */
    ApiResponse<CustomerResponse> createCustomer(UUID tenantId, CustomerRequest customerRequest);

    /**
     * Retrieves a customer by their ID, ensuring they belong to the correct tenant.
     *
     * @param tenantId The ID of the tenant requesting the customer.
     * @param customerId The ID of the customer to retrieve.
     * @return An ApiResponse containing the found CustomerResponse.
     */
    ApiResponse<CustomerResponse> getCustomerById(UUID tenantId, UUID customerId);

    /**
     * Retrieves a paginated list of all customers for a specific tenant.
     *
     * @param tenantId The ID of the tenant.
     * @param pageable The pagination information.
     * @return A Page of CustomerResponse objects.
     */
    Page<CustomerResponse> getAllCustomersByTenant(UUID tenantId, Pageable pageable);

    /**
     * Updates an existing customer.
     *
     * @param customerId The ID of the customer to update.
     * @param tenantId The ID of the current tenant.
     * @param customerRequest The DTO with the updated data.
     * @return An ApiResponse containing the updated CustomerResponse.
     */
    ApiResponse<CustomerResponse> updateCustomer(UUID customerId, UUID tenantId, CustomerRequest customerRequest);

    /**
     * Deletes a customer.
     *
     * @param customerId The ID of the customer to delete.
     * @param tenantId The ID of the current tenant.
     * @return An ApiResponse indicating the result of the operation.
     */
    ApiResponse<Void> deleteCustomer(UUID customerId, UUID tenantId);
}
