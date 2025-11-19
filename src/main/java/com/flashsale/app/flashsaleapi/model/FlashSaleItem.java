package com.flashsale.app.flashsaleapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "flash_sale_items")
public class FlashSaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch =FetchType.LAZY)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    private FlashSale flashSale;

    private BigDecimal salePrice;
    private Integer initialQuantity;
}

