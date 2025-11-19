package com.flashsale.app.flashsaleapi.service;

import com.flashsale.app.flashsaleapi.dto.OrderRequestDto;
import com.flashsale.app.flashsaleapi.dto.OrderResponseDto;
import com.flashsale.app.flashsaleapi.enums.OrderStatus;
import com.flashsale.app.flashsaleapi.exception.*;
import com.flashsale.app.flashsaleapi.mapper.OrderMapper;
import com.flashsale.app.flashsaleapi.model.Order;
import com.flashsale.app.flashsaleapi.model.Product;
import com.flashsale.app.flashsaleapi.model.User;
import com.flashsale.app.flashsaleapi.repository.OrderRepository;
import com.flashsale.app.flashsaleapi.repository.ProductRepository;
import com.flashsale.app.flashsaleapi.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final UserService userService;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper,
                        UserService userService, ProductService productService) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.userService = userService;
        this.productService = productService;
    }

    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<OrderResponseDto> getOrdersByUser(Long userId) throws UserNotFoundException {
        userService.checkIfUserExists(userId);
        return orderRepository.findByUser_Id(userId).stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<OrderResponseDto> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status).stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public OrderResponseDto getOrderById(Long id) throws OrderNotFoundException {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order with ID " + id + " not found."));
        return orderMapper.toDto(order);
    }


    @Transactional
    public OrderResponseDto createOrder(OrderRequestDto dto)
            throws UserNotFoundException, ProductNotFoundException, OutOfStockException {

        User user = userService.getUserById(dto.getUserId());
        Product product = productService.getProductById(dto.getProductId());

        if (product.getInitialStock() < dto.getQuantity()) {
            throw new OutOfStockException("Product with ID " + product.getId() + " is out of stock.");
        }

        Order order = orderMapper.toEntity(dto);
        order.setUser(user);
        order.setProduct(product);

        order.setStatus(OrderStatus.PENDING);

        BigDecimal totalPrice = product.getPrice().multiply(BigDecimal.valueOf(dto.getQuantity()));
        order.setFinalPrice(totalPrice);
        productService.decreaseStock(product.getId(), dto.getQuantity());

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    @Transactional
    public OrderResponseDto cancelOrder(Long id) throws OrderNotFoundException, OrderAlreadyCancelledException {

        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order with ID " + id + " not found."));

        if (existingOrder.getStatus() == OrderStatus.CANCELED) {
            throw new OrderAlreadyCancelledException("Order with ID " + id + " is already canceled.");
        }

        existingOrder.setStatus(OrderStatus.CANCELED);

        productService.increaseStock(existingOrder.getProduct().getId(), existingOrder.getQuantity());
        Order cancelledOrder = orderRepository.save(existingOrder);
        return orderMapper.toDto(cancelledOrder);
    }
}