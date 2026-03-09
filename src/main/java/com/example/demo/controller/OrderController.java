package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.demo.model.Dto.OrderResponse;
import com.example.demo.service.OrderService;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Dto.OrderRequest;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired 
    private  OrderService orderService;

    @PostMapping("/placeOrder")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse orderResponse = orderService.placeOrder(orderRequest);
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }

    @GetMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/myOrders")
    @PreAuthorize("hasRole('CUSTOMER')")
     public ResponseEntity<List<OrderResponse>> getOrdersByCustomer(Authentication auth) {
        String customerName = auth.getName();
        
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerName));
    }
    

    
}