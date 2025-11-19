package com.flashsale.app.flashsaleapi.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class FlashSaleItemsResponseDto {
    private Long id;
    private Long productId;
    private Long flashSaleId;
    private BigDecimal salePrice;
    private Integer initialQuantity;

}
