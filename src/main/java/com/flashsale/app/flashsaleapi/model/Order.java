package com.flashsale.app.flashsaleapi.model;

import com.flashsale.app.flashsaleapi.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;


    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;

    private Integer quantity;
    private BigDecimal finalPrice;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

}
