package com.example.sales_order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchasedItemDTO {
    @Valid
    @NotNull(message = "Catalog item must not be null")
    private CatalogItemDTO catalogItem;

    @Min(value = 1, message = "quantity should be at least 1")
    private Integer quantity;

}
