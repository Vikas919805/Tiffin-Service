package com.tiffin.app.dto;

import com.tiffin.app.enums.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class OrderResponse {

    private Long orderId;
    private String userName;
    private String tiffinName;
    private int quantity;
    private double totalPrice;
    private LocalDateTime orderDate;
    private OrderStatus status;
}

