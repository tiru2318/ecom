package com.example.demo.model.Dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    private String customerName;
    private String shippingAddress;
    private List<OrderItemRequest> items;
    
}
