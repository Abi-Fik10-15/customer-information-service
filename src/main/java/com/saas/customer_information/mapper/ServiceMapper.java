package com.saas.customer_information.mapper;

import com.saas.customer_information.dto.service.ServiceRequestDto;
import com.saas.customer_information.dto.service.ServiceResponseDto;
import com.saas.customer_information.model.Service;
import org.springframework.stereotype.Component;

@Component
public class ServiceMapper {

    public Service toEntity(ServiceRequestDto request) {
        if (request == null) {
            return null;
        }
        Service entity = new Service();
        entity.setServiceName(request.getServiceName());
        entity.setServiceCategory(request.getServiceCategory());
        entity.setUom(request.getUom());
        return entity;
    }

    public ServiceResponseDto toResponse(Service entity) {
        if (entity == null) {
            return null;
        }
        ServiceResponseDto response = new ServiceResponseDto();

        // Map fields from Base entity
        response.setId(entity.getId());
        response.setTenantId(entity.getTenantId());
        response.setCreatedAt(entity.getCreatedAt());
        response.setCreatedBy(entity.getCreatedBy());
        response.setUpdatedAt(entity.getUpdatedAt());
        response.setUpdatedBy(entity.getUpdatedBy());

        // Map fields from Service entity
        response.setServiceName(entity.getServiceName());
        response.setServiceCategory(entity.getServiceCategory());
        response.setUom(entity.getUom());

        return response;
    }

    public void updateEntityFromDto(ServiceRequestDto request, Service entity) {
        if (request == null || entity == null) {
            return;
        }
        entity.setServiceName(request.getServiceName());
        entity.setServiceCategory(request.getServiceCategory());
        entity.setUom(request.getUom());
    }
}
