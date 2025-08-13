package com.saas.customer_information.dto.service;

import com.saas.customer_information.dto.response.AuditableResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ServiceResponseDto extends AuditableResponse {
    // id, tenantId, createdAt, etc., are all inherited.
    private String serviceName;
    private String serviceCategory;
    private String uom;
}