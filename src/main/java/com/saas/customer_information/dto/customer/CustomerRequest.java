package com.saas.customer_information.dto.customer;

import com.saas.customer_information.enums.BusinessType;
import com.saas.customer_information.enums.CustomerType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * DTO for creating or updating a customer. This is what the API will receive.
 * Corresponds to the file: dto/customer/CustomerRequest.java
 */
@Data
public class CustomerRequest {

    @NotBlank(message = "Customer name cannot be blank")
    private String customerName;

    @NotBlank(message = "TIN number cannot be blank")
    private String tinNo;

    @NotBlank(message = "VAT number cannot be blank")
    private String vatNo;

    private String tradeName;

    @NotNull(message = "Customer type cannot be null")
    private CustomerType customerType;

    @NotNull(message = "Business type cannot be null")
    private BusinessType businessType;

    private String contactPerson;
    private LocalDate tradeLicenseIssuedDate;
    private String tradeBusinessLicenseNo;

    @NotNull(message = "Registration date cannot be null")
    private LocalDate registrationDate;

    @Valid // Ensures nested objects are also validated
    @NotEmpty(message = "At least one address is required")
    private List<AddressDto> addresses;

    @Valid // Ensures nested objects are also validated
    private List<AdditionalInfoDto> additionalInfos;
}
