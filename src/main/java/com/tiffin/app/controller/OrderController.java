package com.tiffin.app.controller;

import com.tiffin.app.dto.*;
import com.tiffin.app.enums.OrderStatus;
import com.tiffin.app.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse placeOrder(@RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }

    @GetMapping("/user/{userId}")
    public List<OrderResponse> getUserOrders(@PathVariable Long userId) {
        return orderService.getUserOrders(userId);
    }

    @PutMapping("/{orderId}/status")
    public String updateStatus(@PathVariable Long orderId,
                               @RequestParam OrderStatus status) {

        orderService.updateStatus(orderId, status);
        return "Order status updated successfully";
    }
}
