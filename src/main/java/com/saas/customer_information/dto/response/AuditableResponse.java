package com.saas.customer_information.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * An abstract base class for response DTOs that include standard audit fields.
 * DTOs like CustomerResponse will extend this to inherit these common properties.
 * Note: This is a DTO, not a JPA entity, so @MappedSuperclass is not used here.
 */
@Data
public abstract class AuditableResponse {
    private UUID id;
    private UUID tenantId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
