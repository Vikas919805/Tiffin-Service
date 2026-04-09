package com.tiffin.app.service;

import com.tiffin.app.dto.*;
import com.tiffin.app.enums.OrderStatus;
import com.tiffin.app.model.*;
import com.tiffin.app.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final TiffinRepository tiffinRepository;

    public OrderResponse placeOrder(OrderRequest request) {

        AppUser user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Tiffin tiffin = tiffinRepository.findById(request.getTiffinId())
                .orElseThrow(() -> new RuntimeException("Tiffin not found"));

        double totalPrice = tiffin.getPrice() * request.getQuantity();

        Order order = Order.builder()
                .user(user)
                .tiffin(tiffin)
                .quantity(request.getQuantity())
                .totalPrice(totalPrice)
                .orderDate(LocalDateTime.now())
                .status(OrderStatus.PLACED)
                .build();

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    public List<OrderResponse> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void updateStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        orderRepository.save(order);
    }

    private OrderResponse mapToResponse(Order order) {
        return OrderResponse.builder()
                .orderId(order.getId())
                .userName(order.getUser().getName())
                .tiffinName(order.getTiffin().getName())
                .quantity(order.getQuantity())
                .totalPrice(order.getTotalPrice())
                .orderDate(order.getOrderDate())
                .status(order.getStatus())
                .build();
    }
}