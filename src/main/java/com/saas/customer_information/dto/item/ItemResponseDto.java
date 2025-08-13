package com.saas.customer_information.dto.item;

import com.saas.customer_information.dto.response.AuditableResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class ItemResponseDto extends AuditableResponse {
    // id, tenantId, createdAt, etc., are all inherited.
    private String itemCode;
    private String itemName;
    private Double purchasePrice;
    private String itemCategory;
    private String uom;
    private List<ItemPriceDetailDto> priceDetails;
}
