package com.example.demo.model.Dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponse {

    private int orderId;
    private String customerName;
    private List<OrderItemResponse> items;
    private BigDecimal totalAmount;
    private LocalDate orderDate;
    private String orderStatus;
    
}
