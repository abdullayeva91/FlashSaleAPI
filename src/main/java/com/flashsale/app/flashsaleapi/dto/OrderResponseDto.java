package com.flashsale.app.flashsaleapi.dto;

import com.flashsale.app.flashsaleapi.enums.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderResponseDto {
    private Long id;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private BigDecimal finalPrice;
    private OrderStatus status;
}
