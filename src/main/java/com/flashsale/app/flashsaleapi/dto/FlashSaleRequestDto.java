package com.flashsale.app.flashsaleapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FlashSaleRequestDto {


    @NotBlank(message = "Flash sale name cannot be blank")
    private String name;

    @NotNull(message = "Start time cannot be null")
    private LocalDateTime startTime;


    @NotNull(message = "End time cannot be null")
    private LocalDateTime endTime;

    @NotNull(message = "Total items cannot be null")
    @Min(value = 1, message = "Total items must be at least 1")
    private Integer totalItems;
}
