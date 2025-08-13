package com.saas.customer_information.dto.item;

import com.saas.customer_information.enums.TaxType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class ItemPriceDetailDto {
    private UUID id;

    @NotNull(message = "Sales unit price cannot be null")
    @Positive(message = "Sales unit price must be positive")
    private Double salesUnitPrice;

    @NotNull(message = "Tax type cannot be null")
    private TaxType taxType;

    @NotNull(message = "Date cannot be null")
    private LocalDate date;

    private String description;
}