package com.saas.customer_information.service.impl;

import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.dto.service.ServiceRequestDto;
import com.saas.customer_information.dto.service.ServiceResponseDto;
import com.saas.customer_information.mapper.ServiceMapper;
import com.saas.customer_information.model.Service;
import com.saas.customer_information.repository.ServiceRepository;
import com.saas.customer_information.service.ServiceService;
import com.saas.customer_information.specification.BaseSpecification; // Import the specification utility
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification; // Import Specification
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
@Slf4j
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;
    private final ServiceMapper serviceMapper;

    @Override
    @Transactional
    public ApiResponse<ServiceResponseDto> createService(UUID tenantId, ServiceRequestDto request) {
        log.info("Creating service '{}' for tenant {}", request.getServiceName(), tenantId);
        if (serviceRepository.existsByServiceNameAndTenantId(request.getServiceName(), tenantId)) {
            return ApiResponse.error("A service with this name already exists.", HttpStatus.CONFLICT);
        }
        Service service = serviceMapper.toEntity(request);
        Service savedService = serviceRepository.save(service);
        return new ApiResponse<>(serviceMapper.toResponse(savedService), "Service created successfully.");
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<ServiceResponseDto> getServiceById(UUID tenantId, UUID serviceId) {
        return serviceRepository.findByIdAndTenantId(serviceId, tenantId)
                .map(serviceMapper::toResponse)
                .map(dto -> new ApiResponse<>(dto, "Service retrieved successfully."))
                .orElseGet(() -> ApiResponse.error("Service not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ServiceResponseDto> getAllServicesByTenant(UUID tenantId, Pageable pageable) {
        log.info("Fetching all services for tenantId: {}", tenantId);

        // [SECURE] Create and apply the tenantId specification.
        Specification<Service> spec = BaseSpecification.hasTenantId(tenantId);
        Page<Service> servicePage = serviceRepository.findAll(spec, pageable);

        return servicePage.map(serviceMapper::toResponse);
    }

    @Override
    @Transactional
    public ApiResponse<ServiceResponseDto> updateService(UUID serviceId, UUID tenantId, ServiceRequestDto request) {
        return serviceRepository.findByIdAndTenantId(serviceId, tenantId)
                .map(existingService -> {
                    if (!existingService.getServiceName().equals(request.getServiceName()) &&
                            serviceRepository.existsByServiceNameAndTenantId(request.getServiceName(), tenantId)) {
                        return ApiResponse.<ServiceResponseDto>error("Another service with this name already exists.", HttpStatus.CONFLICT);
                    }
                    serviceMapper.updateEntityFromDto(request, existingService);
                    Service updatedService = serviceRepository.save(existingService);
                    return new ApiResponse<>(serviceMapper.toResponse(updatedService), "Service updated successfully.");
                })
                .orElseGet(() -> ApiResponse.error("Service not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    @Transactional
    public ApiResponse<Void> deleteService(UUID serviceId, UUID tenantId) {
        return serviceRepository.findByIdAndTenantId(serviceId, tenantId)
                .map(service -> {
                    serviceRepository.delete(service);
                    return new ApiResponse<Void>("Service deleted successfully.");
                })
                .orElseGet(() -> ApiResponse.error("Service not found.", HttpStatus.NOT_FOUND));
    }
}
