package com.saas.customer_information.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents a customer's address.
 * Extends the Base class to inherit common fields.
 * The UI shows different address tabs (Customer, Tin/Trade, Business),
 * so we might refine this later, but this is a solid start.
 */
@Entity
@Table(name = "customer_addresses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerAddress extends Base {

    // The id and tenantId fields are inherited from the Base class.

    // Based on the UI, the address seems to be a single field that opens a dialog.
    // We will store the selected address string here.
    @Column(nullable = false)
    private String address;

    private String houseNo;

    @Column(nullable = false)
    private String mobileNo;

    private String poBox;

    // Defines the many-to-one relationship back to the Customer.
    // This will create a 'customer_id' foreign key in the 'customer_addresses' table.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
}
