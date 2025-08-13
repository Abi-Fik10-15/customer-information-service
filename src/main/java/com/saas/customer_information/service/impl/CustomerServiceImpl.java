package com.saas.customer_information.service.impl;

import com.saas.customer_information.dto.customer.CustomerRequest;
import com.saas.customer_information.dto.customer.CustomerResponse;
import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.mapper.CustomerMapper;
import com.saas.customer_information.model.Customer;
import com.saas.customer_information.repository.CustomerRepository;
import com.saas.customer_information.service.CustomerService;
import com.saas.customer_information.specification.BaseSpecification; // Import the new specification utility
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification; // Import Specification
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    // createCustomer, getCustomerById, updateCustomer, and deleteCustomer methods remain the same...

    @Override
    @Transactional
    public ApiResponse<CustomerResponse> createCustomer(UUID tenantId, CustomerRequest customerRequest) {
        log.info("Attempting to create customer for tenantId: {}", tenantId);

        if (customerRepository.existsByTinNoAndTenantId(customerRequest.getTinNo(), tenantId)) {
            log.warn("Validation failed: TIN {} already exists for tenant {}", customerRequest.getTinNo(), tenantId);
            return ApiResponse.error("A customer with this TIN already exists.", HttpStatus.CONFLICT);
        }
        if (customerRepository.existsByVatNoAndTenantId(customerRequest.getVatNo(), tenantId)) {
            log.warn("Validation failed: VAT No {} already exists for tenant {}", customerRequest.getVatNo(), tenantId);
            return ApiResponse.error("A customer with this VAT number already exists.", HttpStatus.CONFLICT);
        }

        Customer customer = customerMapper.toEntity(customerRequest);
        Customer savedCustomer = customerRepository.save(customer);
        log.info("Successfully created customer with id: {} for tenantId: {}", savedCustomer.getId(), tenantId);

        CustomerResponse responseDto = customerMapper.toResponse(savedCustomer);
        return new ApiResponse<>(responseDto, "Customer created successfully.");
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<CustomerResponse> getCustomerById(UUID tenantId, UUID customerId) {
        log.info("Fetching customer with id: {} for tenantId: {}", customerId, tenantId);
        return customerRepository.findByIdAndTenantId(customerId, tenantId)
                .map(customerMapper::toResponse)
                .map(responseDto -> new ApiResponse<>(responseDto, "Customer retrieved successfully."))
                .orElseGet(() -> ApiResponse.error("Customer not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CustomerResponse> getAllCustomersByTenant(UUID tenantId, Pageable pageable) {
        log.info("Fetching all customers for tenantId: {}", tenantId);

        // [SECURE] Create a specification to filter by the current tenant ID.
        Specification<Customer> spec = BaseSpecification.hasTenantId(tenantId);

        // [SECURE] Use the specification in the findAll method.
        Page<Customer> customerPage = customerRepository.findAll(spec, pageable);

        return customerPage.map(customerMapper::toResponse);
    }

    @Override
    @Transactional
    public ApiResponse<CustomerResponse> updateCustomer(UUID customerId, UUID tenantId, CustomerRequest customerRequest) {
        log.info("Attempting to update customer with id: {} for tenant: {}", customerId, tenantId);
        return customerRepository.findByIdAndTenantId(customerId, tenantId)
                .map(existingCustomer -> {
                    if (!existingCustomer.getTinNo().equals(customerRequest.getTinNo()) &&
                            customerRepository.existsByTinNoAndTenantId(customerRequest.getTinNo(), tenantId)) {
                        return ApiResponse.<CustomerResponse>error("Another customer with this TIN already exists.", HttpStatus.CONFLICT);
                    }
                    if (!existingCustomer.getVatNo().equals(customerRequest.getVatNo()) &&
                            customerRepository.existsByVatNoAndTenantId(customerRequest.getVatNo(), tenantId)) {
                        return ApiResponse.<CustomerResponse>error("Another customer with this VAT number already exists.", HttpStatus.CONFLICT);
                    }

                    customerMapper.updateEntityFromDto(customerRequest, existingCustomer);
                    Customer updatedCustomer = customerRepository.save(existingCustomer);
                    CustomerResponse responseDto = customerMapper.toResponse(updatedCustomer);
                    log.info("Successfully updated customer with id: {}", customerId);
                    return new ApiResponse<>(responseDto, "Customer updated successfully.");
                })
                .orElseGet(() -> ApiResponse.error("Customer not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    @Transactional
    public ApiResponse<Void> deleteCustomer(UUID customerId, UUID tenantId) {
        log.info("Attempting to delete customer with id: {} for tenant: {}", customerId, tenantId);
        return customerRepository.findByIdAndTenantId(customerId, tenantId)
                .map(customer -> {
                    customerRepository.delete(customer);
                    log.info("Successfully deleted customer with id: {}", customerId);
                    return new ApiResponse<Void>("Customer deleted successfully.");
                })
                .orElseGet(() -> ApiResponse.error("Customer not found.", HttpStatus.NOT_FOUND));
    }
}