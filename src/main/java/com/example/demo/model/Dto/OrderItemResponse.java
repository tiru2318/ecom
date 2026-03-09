package com.example.demo.model.Dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItemResponse {

    private String productName;
    private int quantity;
    private BigDecimal price;

   
}
