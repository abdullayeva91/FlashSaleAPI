package com.flashsale.app.flashsaleapi.dto;

import com.flashsale.app.flashsaleapi.enums.FlashSaleStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FlashSaleResponseDto {
    private Long id;

    private String name;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private Integer totalItems;

    @Enumerated(EnumType.STRING)
    private FlashSaleStatus status;
}
