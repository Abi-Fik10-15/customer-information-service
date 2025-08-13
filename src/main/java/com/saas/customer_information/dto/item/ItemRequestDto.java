package com.saas.customer_information.dto.item;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ItemRequestDto {
    @NotBlank(message = "Item code cannot be blank")
    private String itemCode;

    @NotBlank(message = "Item name cannot be blank")
    private String itemName;

    private Double purchasePrice;

    @NotBlank(message = "Item category cannot be blank")
    private String itemCategory;

    @NotBlank(message = "Unit of Measurement (UOM) cannot be blank")
    private String uom;

    @Valid
    @NotEmpty(message = "At least one price detail is required")
    private List<ItemPriceDetailDto> priceDetails;
}