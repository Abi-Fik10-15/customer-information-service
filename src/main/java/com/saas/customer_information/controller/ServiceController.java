package com.saas.customer_information.controller;

import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.dto.service.ServiceRequestDto;
import com.saas.customer_information.dto.service.ServiceResponseDto;
import com.saas.customer_information.service.ServiceService;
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
@RequestMapping("/api/services")
@RequiredArgsConstructor
@Tag(name = "Service Registration", description = "API endpoints for managing services")
public class ServiceController {

    private final ServiceService serviceService;
    private final SecurityUtil securityUtil; // Inject the security utility

    @PostMapping
    public ResponseEntity<ApiResponse<ServiceResponseDto>> createService(
            @Valid @RequestBody ServiceRequestDto request) {

        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<ServiceResponseDto> response = serviceService.createService(tenantId, request);
        HttpStatus status = response.isSuccess() ? HttpStatus.CREATED : HttpStatus.valueOf(response.getStatus());
        return new ResponseEntity<>(response, status);
    }

    @GetMapping
    public ResponseEntity<Page<ServiceResponseDto>> getAllServices(Pageable pageable) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        return ResponseEntity.ok(serviceService.getAllServicesByTenant(tenantId, pageable));
    }

    @GetMapping("/{serviceId}")
    public ResponseEntity<ApiResponse<ServiceResponseDto>> getServiceById(@PathVariable UUID serviceId) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<ServiceResponseDto> response = serviceService.getServiceById(tenantId, serviceId);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @PutMapping("/{serviceId}")
    public ResponseEntity<ApiResponse<ServiceResponseDto>> updateService(
            @PathVariable UUID serviceId,
            @Valid @RequestBody ServiceRequestDto request) {

        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<ServiceResponseDto> response = serviceService.updateService(serviceId, tenantId, request);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @DeleteMapping("/{serviceId}")
    public ResponseEntity<ApiResponse<Void>> deleteService(@PathVariable UUID serviceId) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());
        ApiResponse<Void> response = serviceService.deleteService(serviceId, tenantId);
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
