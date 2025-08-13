package com.saas.customer_information.dto.customer;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.UUID;

/**
 * DTO for additional key-value information.
 * Corresponds to the file: dto/customer/AdditionalInfoDto.java
 */
@Data
public class AdditionalInfoDto {
    private UUID id; // Can be null for new info

    @NotBlank(message = "Info key cannot be blank")
    private String infoKey;

    @NotBlank(message = "Info value cannot be blank")
    private String infoValue;
}
