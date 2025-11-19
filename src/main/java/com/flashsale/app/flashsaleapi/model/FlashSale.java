package com.flashsale.app.flashsaleapi.model;

import com.flashsale.app.flashsaleapi.enums.FlashSaleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "flash_sales")
public class FlashSale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private Integer totalItems;

    @Enumerated(EnumType.STRING)
    private FlashSaleStatus status;
}
