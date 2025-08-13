package com.saas.customer_information.controller;

import com.saas.customer_information.dto.resource.ResourceResponseDto;
import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.enums.ResourceStatus;
import com.saas.customer_information.service.ResourceService;
import com.saas.customer_information.utility.PermissionEvaluator;
import com.saas.customer_information.utility.SecurityUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/startup/resources/{tenantId}")
@RequiredArgsConstructor
@Tag(name = "Resource")
public class ResourceController {

    private final ResourceService resourceService;
    private final PermissionEvaluator permissionEvaluator;
    private final SecurityUtil securityUtil;

    @PostMapping("/add")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<ApiResponse<String>> addResources(
            @PathVariable UUID tenantId) {

        resourceService.addResource(tenantId);
        return ResponseEntity.ok(new ApiResponse<>("Resources added successfully."));
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<ResourceResponseDto>> getAllResources(
            @PathVariable UUID tenantId) {

        permissionEvaluator.getAllResourcesPermission(tenantId);
        List<ResourceResponseDto> response = resourceService.getAllResources(tenantId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get/{resource-id}")
    public ResponseEntity<ApiResponse<ResourceResponseDto>> getResourceById(
            @PathVariable UUID tenantId,
            @PathVariable("resource-id") UUID resourceId) {

        permissionEvaluator.getResourceByIdPermission(tenantId);
        ApiResponse<ResourceResponseDto> response = resourceService.getResourceById(tenantId, resourceId);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @GetMapping("/get/resource-name")
    public ResponseEntity<ApiResponse<ResourceResponseDto>> getResourceByName(
            @PathVariable UUID tenantId,
            @RequestParam String resourceName) {

        permissionEvaluator.getResourceByNamePermission(tenantId);
        ApiResponse<ResourceResponseDto> response = resourceService.getResponseByName(tenantId, resourceName);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @GetMapping("/role/{roleName}")
    public ResponseEntity<List<ResourceResponseDto>> getResourcesByRole(
            @PathVariable UUID tenantId,
            @PathVariable String roleName) {

        permissionEvaluator.getResourcesByRoleNamePermission(tenantId);
        List<ResourceResponseDto> response = resourceService.getResourcesByRole(tenantId, roleName);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/role/grant-access/{resourceId}/{roleName}")
    public ResponseEntity<ApiResponse<String>> giveResourceAccessToRole(
            @PathVariable UUID tenantId,
            @PathVariable UUID resourceId,
            @PathVariable String roleName) {

        permissionEvaluator.grantResourceAccessToRolePermission(tenantId);
        ApiResponse<String> response = resourceService.grantResourceAccessToRole(tenantId, resourceId, roleName);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @DeleteMapping("/role/revoke-access/{resourceId}/{roleName}")
    public ResponseEntity<ApiResponse<String>> removeResourceAccessFromRole(
            @PathVariable UUID tenantId,
            @PathVariable UUID resourceId,
            @PathVariable String roleName) {

        permissionEvaluator.revokeResourceAccessFromRolePermission(tenantId);
        ApiResponse<String> response = resourceService.revokeResourceAccessFromRole(tenantId, resourceId, roleName);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @PreAuthorize("hasRole('admin')")
    @PutMapping("/change-status")
    public ResponseEntity<List<ResourceResponseDto>> changeResourcesStatus(
            @PathVariable UUID tenantId,
            @RequestParam ResourceStatus status) {

        List<ResourceResponseDto> response = resourceService.changeResourcesStatus(tenantId, status);
        return ResponseEntity.ok(response);
    }
}
