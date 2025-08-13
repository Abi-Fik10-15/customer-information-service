package com.saas.customer_information.dto.customer;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.UUID;

/**
 * DTO for address information.
 * Corresponds to the file: dto/customer/AddressDto.java
 */
@Data
public class AddressDto {
    private UUID id; // Can be null for new addresses

    @NotBlank(message = "Address cannot be blank")
    private String address;

    private String houseNo;

    @NotBlank(message = "Mobile number cannot be blank")
    private String mobileNo;

    private String poBox;
}
