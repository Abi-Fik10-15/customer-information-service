package com.saas.customer_information.model;

import com.saas.customer_information.enums.BusinessType;
import com.saas.customer_information.enums.CustomerType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Customer entity.
 * Extends the Base class to inherit common fields like id, tenantId, and audit fields.
 */
@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends Base { // Extends Base to inherit ID, tenantId, and audit fields

    // The id and tenantId fields are now inherited from the Base class.

    @Column(nullable = false)
    private String customerName;

    @Column(unique = true, nullable = false)
    private String tinNo;

    @Column(unique = true, nullable = false)
    private String vatNo;

    private String tradeName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerType customerType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BusinessType businessType;

    private String contactPerson;
    private LocalDate tradeLicenseIssuedDate;
    private String tradeBusinessLicenseNo;

    @Column(nullable = false)
    private LocalDate registrationDate;

    // --- Relationships ---

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CustomerAddress> addresses = new ArrayList<>();

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<AdditionalInfo> additionalInfos = new ArrayList<>();


    // --- Helper methods for managing relationships ---

    public void addAddress(CustomerAddress address) {
        addresses.add(address);
        address.setCustomer(this);
    }

    public void removeAddress(CustomerAddress address) {
        addresses.remove(address);
        address.setCustomer(null);
    }

    public void addAdditionalInfo(AdditionalInfo info) {
        additionalInfos.add(info);
        info.setCustomer(this);
    }

    public void removeAdditionalInfo(AdditionalInfo info) {
        additionalInfos.remove(info);
        info.setCustomer(null);
    }
}
