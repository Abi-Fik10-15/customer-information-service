package com.saas.customer_information.dto.service;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ServiceRequestDto {

    @NotBlank(message = "Service name cannot be blank")
    private String serviceName;

    @NotBlank(message = "Service category cannot be blank")
    private String serviceCategory;

    @NotBlank(message = "Unit of Measurement (UOM) cannot be blank")
    private String uom;
}
