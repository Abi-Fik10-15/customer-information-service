package com.saas.customer_information.mapper;

import com.saas.customer_information.dto.eventDto.ResourceEvent;
import com.saas.customer_information.dto.resource.ResourceResponseDto;
import com.saas.customer_information.enums.ResourceStatus;
import com.saas.customer_information.model.Resource;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Component
public class ResourceMapper {

    /**
     * Maps input from a ResourceEvent to a new Resource entity.
     * This method was not causing the error and remains unchanged.
     */
    public Resource mapToEntity(String requestName,
                                String roleName,
                                ResourceEvent eventResponse) {

        Resource resource = new Resource();
        resource.setResourceName(requestName);
        resource.setTenantId(eventResponse.getTenantId());
        resource.setTenantAbbreviatedName(eventResponse.getTenantAbbreviatedName());
        resource.setDescription("");
        resource.setCreatedBy(eventResponse.getCreatedBy());

        Set<String> roles = new HashSet<>();
        String adminRole = "admin";
        roles.add(adminRole);
        if (roleName != null) {
            roles.add(roleName);
        }
        resource.setRequiredRoles(roles);
        resource.setStatus(ResourceStatus.ACTIVE);

        return resource;
    }

    /**
     * Maps a Resource entity to the new ResourceResponseDto.
     * The return type and implementation have been updated to fix the error.
     *
     * @param resource The source Resource entity.
     * @return The mapped ResourceResponseDto.
     */
    public ResourceResponseDto mapToDto(Resource resource) {

        ResourceResponseDto response = new ResourceResponseDto();

        // --- Fields from AuditableResponse (mapped from Base entity) ---
        response.setId(resource.getId());
        response.setTenantId(resource.getTenantId());
        response.setCreatedAt(resource.getCreatedAt());
        response.setCreatedBy(resource.getCreatedBy());
        response.setUpdatedAt(resource.getUpdatedAt());
        response.setUpdatedBy(resource.getUpdatedBy());

        // --- Fields specific to ResourceResponseDto ---
        response.setResourceName(resource.getResourceName());
        response.setDescription(resource.getDescription());
        response.setStatus(resource.getStatus().name());

        if (resource.getRequiredRoles() == null || resource.getRequiredRoles().isEmpty()) {
            response.setRequiredRoles(Collections.singleton("Not Assigned"));
        } else {
            response.setRequiredRoles(resource.getRequiredRoles());
        }

        return response;
    }
}