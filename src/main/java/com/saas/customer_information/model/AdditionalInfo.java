package com.saas.customer_information.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents the additional key-value information for a Customer.
 * This corresponds to the grid at the bottom of the customer registration form.
 */
@Entity
@Table(name = "customer_additional_info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdditionalInfo extends Base {

    // The id and tenantId fields are inherited from the Base class.

    @Column(nullable = false)
    private String infoKey; // The "Lable ID" from the UI (e.g., "Tax Center", "AgreeDocument")

    @Column(nullable = false)
    private String infoValue; // The "Lable Value" from the UI

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
}
