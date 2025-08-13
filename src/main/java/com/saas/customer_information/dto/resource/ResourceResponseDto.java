package com.saas.customer_information.dto.resource;

import com.saas.customer_information.dto.response.AuditableResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Set;

/**
 * DTO for sending Resource data back to the client.
 * Extends AuditableResponse to include id, tenantId, and audit fields automatically.
 */
@Data
@EqualsAndHashCode(callSuper = true) // Important for Lombok when extending classes
public class ResourceResponseDto extends AuditableResponse {
    // id, tenantId, createdAt, etc., are all inherited.

    private String resourceName;
    private String description;
    private String status;
    private Set<String> requiredRoles;
}