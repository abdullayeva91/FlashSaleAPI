package com.flashsale.app.flashsaleapi.controller;

import com.flashsale.app.flashsaleapi.dto.OrderRequestDto;
import com.flashsale.app.flashsaleapi.dto.OrderResponseDto;
import com.flashsale.app.flashsaleapi.enums.OrderStatus;
import com.flashsale.app.flashsaleapi.exception.*;
import com.flashsale.app.flashsaleapi.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
        List<OrderResponseDto> response = orderService.getAllOrders();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Long id) throws OrderNotFoundException {
        OrderResponseDto response = orderService.getOrderById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDto>> getOrdersByUser(@PathVariable Long userId) throws UserNotFoundException {
        List<OrderResponseDto> response = orderService.getOrdersByUser(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponseDto>> getOrdersByStatus(@PathVariable OrderStatus status) {
        List<OrderResponseDto> response = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@Valid @RequestBody OrderRequestDto dto)
            throws UserNotFoundException, ProductNotFoundException, OutOfStockException {
        OrderResponseDto response = orderService.createOrder(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderResponseDto> cancelOrder(@PathVariable Long id)
            throws OrderNotFoundException, OrderAlreadyCancelledException {
        OrderResponseDto response = orderService.cancelOrder(id);
        return ResponseEntity.ok(response);
    }
}

