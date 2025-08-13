package com.saas.customer_information.service;

import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.dto.service.ServiceRequestDto;
import com.saas.customer_information.dto.service.ServiceResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ServiceService {

    ApiResponse<ServiceResponseDto> createService(UUID tenantId, ServiceRequestDto request);

    ApiResponse<ServiceResponseDto> getServiceById(UUID tenantId, UUID serviceId);

    Page<ServiceResponseDto> getAllServicesByTenant(UUID tenantId, Pageable pageable);

    ApiResponse<ServiceResponseDto> updateService(UUID serviceId, UUID tenantId, ServiceRequestDto request);

    ApiResponse<Void> deleteService(UUID serviceId, UUID tenantId);
}