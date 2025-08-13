package com.saas.customer_information.controller;

import com.saas.customer_information.dto.customer.CustomerRequest;
import com.saas.customer_information.dto.customer.CustomerResponse;
import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.service.CustomerService;
import com.saas.customer_information.utility.SecurityUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Tag(name = "Customer Registration", description = "API endpoints for managing customer registration")
public class CustomerController {

    private final CustomerService customerService;
    private final SecurityUtil securityUtil; // Inject the security utility

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(
            @Valid @RequestBody CustomerRequest customerRequest) {

        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<CustomerResponse> response = customerService.createCustomer(tenantId, customerRequest);
        HttpStatus status = response.isSuccess() ? HttpStatus.CREATED : HttpStatus.valueOf(response.getStatus());
        return new ResponseEntity<>(response, status);
    }

    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> getAllCustomers(Pageable pageable) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        Page<CustomerResponse> customers = customerService.getAllCustomersByTenant(tenantId, pageable);
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable UUID customerId) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<CustomerResponse> response = customerService.getCustomerById(tenantId, customerId);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(
            @PathVariable UUID customerId,
            @Valid @RequestBody CustomerRequest customerRequest) {

        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<CustomerResponse> response = customerService.updateCustomer(customerId, tenantId, customerRequest);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(@PathVariable UUID customerId) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<Void> response = customerService.deleteCustomer(customerId, tenantId);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    /**
     * Helper method to safely parse the tenant ID string from the security utility.
     */
    private UUID parseTenantId(String tenantIdString) {
        if (tenantIdString == null) {
            throw new AccessDeniedException("Tenant ID not found in token.");
        }
        try {
            return UUID.fromString(tenantIdString);
        } catch (IllegalArgumentException e) {
            throw new AccessDeniedException("Invalid Tenant ID format in token.");
        }
    }
}