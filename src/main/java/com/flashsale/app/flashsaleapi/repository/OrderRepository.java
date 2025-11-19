package com.flashsale.app.flashsaleapi.repository;

import com.flashsale.app.flashsaleapi.enums.OrderStatus;
import com.flashsale.app.flashsaleapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser_Id(Long userId);
    List<Order> findByStatus(OrderStatus status);
}
