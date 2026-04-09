package com.tiffin.app.dto;

import lombok.Data;

@Data
public class OrderRequest {

    private Long userId;
    private Long tiffinId;
    private int quantity;
}