package com.saas.customer_information.dto.customer;

import com.saas.customer_information.dto.response.AuditableResponse;
import com.saas.customer_information.enums.BusinessType;
import com.saas.customer_information.enums.CustomerType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.List;

/**
 * DTO for sending customer data back to the client.
 * Extends AuditableResponse to include id, tenantId, and audit fields automatically.
 */
@Data
@EqualsAndHashCode(callSuper = true) // Important for Lombok when extending classes
public class CustomerResponse extends AuditableResponse {
    // id, tenantId, createdAt, etc., are all inherited.

    private String customerName;
    private String tinNo;
    private String vatNo;
    private String tradeName;
    private CustomerType customerType;
    private BusinessType businessType;
    private String contactPerson;
    private LocalDate tradeLicenseIssuedDate;
    private String tradeBusinessLicenseNo;
    private LocalDate registrationDate;
    private List<AddressDto> addresses;
    private List<AdditionalInfoDto> additionalInfos;
}
