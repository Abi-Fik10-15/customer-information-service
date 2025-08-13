package com.saas.customer_information.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Sales Item.
 */
@Entity
@Table(name = "items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Item extends Base {

    // The id and tenantId fields are inherited from the Base class.

    @Column(nullable = false, unique = true)
    private String itemCode;

    @Column(nullable = false)
    private String itemName;

    private Double purchasePrice;

    @Column(nullable = false)
    private String itemCategory;

    @Column(nullable = false)
    private String uom; // Unit of Measurement

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ItemPriceDetail> priceDetails = new ArrayList<>();

    // --- Helper methods ---
    public void addPriceDetail(ItemPriceDetail priceDetail) {
        priceDetails.add(priceDetail);
        priceDetail.setItem(this);
    }

    public void removePriceDetail(ItemPriceDetail priceDetail) {
        priceDetails.remove(priceDetail);
        priceDetail.setItem(null);
    }
}
