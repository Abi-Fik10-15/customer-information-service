package com.saas.customer_information.model;

import com.saas.customer_information.enums.TaxType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Represents the pricing details for a specific sales item.
 * This corresponds to the "Item Price Detail" section in the UI.
 */
@Entity
@Table(name = "item_price_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemPriceDetail extends Base {

    // The id and tenantId fields are inherited from the Base class.

    @Column(nullable = false)
    private Double salesUnitPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaxType taxType;

    @Column(nullable = false)
    private LocalDate date;

    @Lob // Use @Lob for potentially long text fields
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;
}