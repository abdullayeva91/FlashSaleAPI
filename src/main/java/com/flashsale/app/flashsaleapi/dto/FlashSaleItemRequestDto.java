package com.flashsale.app.flashsaleapi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FlashSaleItemRequestDto {
    @NotNull(message = "Product ID cannot be null")
    private Long productId;

    @NotNull(message = "Flash sale ID cannot be null")
    private Long flashSaleId;

    @NotNull(message = "Sale price cannot be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Sale price must be greater than 0")
    private BigDecimal salePrice;

    @NotNull(message = "Initial quantity cannot be null")
    @Min(value = 1, message = "Initial quantity must be at least 1")
    private Integer initialQuantity;
}
