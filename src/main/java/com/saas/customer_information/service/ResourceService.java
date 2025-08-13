package com.saas.customer_information.service;

import com.saas.customer_information.data.ResourceData;
import com.saas.customer_information.dto.eventDto.ResourceEvent;
import com.saas.customer_information.dto.resource.ResourceResponseDto;
import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.enums.ResourceName;
import com.saas.customer_information.enums.ResourceStatus;
import com.saas.customer_information.exception.ResourceNotFoundException;
import com.saas.customer_information.mapper.ResourceMapper;
import com.saas.customer_information.model.Resource;
import com.saas.customer_information.repository.ResourceRepository;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RolesResource;
import org.keycloak.representations.idm.RoleRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResourceService {

    private final ResourceRepository resourceRepository;
    private final ResourceMapper resourceMapper;
    private final Keycloak keycloak;
    private final ResourceData resourceData;

    @Value("${keycloak.realm}")
    private String realm;

    public void addResource(UUID tenantId) {
        ResourceEvent resourceEvent = new ResourceEvent();
        resourceEvent.setTenantId(tenantId);
        resourceEvent.setTenantAbbreviatedName("TENANT");
        resourceEvent.setCreatedBy("Super Admin");
        resourceData.saveResource(resourceEvent);
    }

    public List<ResourceResponseDto> getAllResources(UUID tenantId) {
        List<Resource> resources = resourceRepository.findByTenantId(tenantId);
        return resources.stream().map(resourceMapper::mapToDto).toList();
    }

    public ApiResponse<ResourceResponseDto> getResourceById(UUID tenantId, UUID resourceId) {
        return resourceRepository
                .findById(resourceId)
                .filter(res -> res.getTenantId().equals(tenantId))
                .map(resourceMapper::mapToDto)
                .map(dto -> new ApiResponse<>(dto, "Resource retrieved successfully."))
                .orElseGet(() -> ApiResponse.error("Resource not found with id '" + resourceId + "'", HttpStatus.NOT_FOUND));
    }

    public ApiResponse<ResourceResponseDto> getResponseByName(UUID tenantId, String resourceName) {
        return resourceRepository
                .findByTenantIdAndResourceName(tenantId, resourceName)
                .map(resourceMapper::mapToDto)
                .map(dto -> new ApiResponse<>(dto, "Resource retrieved successfully."))
                .orElseGet(() -> ApiResponse.error("Resource not found with name '" + resourceName + "'", HttpStatus.NOT_FOUND));
    }

    public List<ResourceResponseDto> getResourcesByRole(UUID tenantId, String roleName) {
        List<Resource> resources = resourceRepository.findAll();
        return resources.stream()
                .filter(r -> r.getTenantId().equals(tenantId))
                .filter(r -> r.getRequiredRoles().contains(roleName))
                .map(resourceMapper::mapToDto)
                .toList();
    }

    @Transactional
    public ApiResponse<String> grantResourceAccessToRole(UUID tenantId, UUID resourceId, String roleName) {
        Resource resource = resourceRepository.findById(resourceId)
                .filter(res -> res.getTenantId().equals(tenantId))
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found with id '" + resourceId + "'"));
        this.getRoleRepresentation(tenantId, roleName);
        Set<String> requiredRoles = resource.getRequiredRoles();
        if (requiredRoles == null) {
            requiredRoles = new HashSet<>();
        }
        requiredRoles.add(roleName);
        resource.setRequiredRoles(requiredRoles);
        resourceRepository.save(resource);
        return new ApiResponse<>("Role '" + roleName + "' assigned successfully.");
    }

    @Transactional
    public ApiResponse<String> revokeResourceAccessFromRole(UUID tenantId, UUID resourceId, String roleName) {
        Resource resource = resourceRepository
                .findById(resourceId)
                .filter(res -> res.getTenantId().equals(tenantId))
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found with id '" + resourceId + "'"));
        resource.getRequiredRoles().remove(roleName);
        resourceRepository.save(resource);
        return new ApiResponse<>("Role '" + roleName + "' revoked successfully.");
    }

    @Transactional
    public List<ResourceResponseDto> changeResourcesStatus(UUID tenantId, ResourceStatus status) {
        List<Resource> resources = resourceRepository.findByTenantId(tenantId);
        List<Resource> updatedResources = new ArrayList<>();
        for (Resource resource : resources) {
            resource.setStatus(status);
            updatedResources.add(resource);
        }
        resources = resourceRepository.saveAll(updatedResources);
        return resources.stream().map(resourceMapper::mapToDto).toList();
    }

    public void getRoleRepresentation(UUID tenantId, String roleName) {
        try {
            String resourceName = ResourceName.GRANT_RESOURCE_ACCESS_TO_ROLE.getValue();
            Resource resource = resourceRepository
                    .findByTenantIdAndResourceName(tenantId, resourceName)
                    .orElseThrow(() -> new ResourceNotFoundException("Resource not found with name '" + resourceName + "'"));
            RolesResource rolesResource = keycloak.realm(realm).roles();
            String role = resource.getTenantAbbreviatedName().toLowerCase() + "_" + roleName.toLowerCase();
            RoleRepresentation roleRepresentation = rolesResource.get(role).toRepresentation();
            String roleTenantId = roleRepresentation.getAttributes().get("tenantId").getFirst();
            if (roleTenantId.isEmpty() || !roleTenantId.equals(resource.getTenantId().toString())) {
                throw new ResourceNotFoundException("Role not found with name '" + roleName + "'");
            }
        } catch (NotFoundException e) {
            throw new ResourceNotFoundException("Role not found with name '" + roleName + "' ------" + e.getMessage());
        }
    }
}
