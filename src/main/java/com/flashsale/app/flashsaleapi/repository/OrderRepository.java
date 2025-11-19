package com.flashsale.app.flashsaleapi.repository;

import com.flashsale.app.flashsaleapi.enums.OrderStatus;
import com.flashsale.app.flashsaleapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    List<Order> findBySaleId(String saleId);
    List<Order> findByStatus(OrderStatus status);

    List<Order>findAllByStatus(OrderStatus status);
}
