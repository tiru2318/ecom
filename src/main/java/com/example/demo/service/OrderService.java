package com.example.demo.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.model.Product;
import com.example.demo.model.Dto.OrderItemRequest;
import com.example.demo.model.Dto.OrderItemResponse;
import com.example.demo.model.Dto.OrderRequest;
import com.example.demo.model.Dto.OrderResponse;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;

    public OrderResponse placeOrder(OrderRequest orderRequest) {
        
        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setShippingAddress(orderRequest.getShippingAddress());
        order.setOrderDate(java.time.LocalDate.now());
        order.setStatus("PLACED");
        List<OrderItem> orderItems = new ArrayList<>();
        for(OrderItemRequest itemRequest : orderRequest.getItems()) 
        {
           Product product =  productRepository.findById(itemRequest.getProductId())
                                               .orElseThrow(() 
                                               -> new RuntimeException("Product not found"));
            product.setStockQuantity(product.getStockQuantity() - itemRequest.getQuantity());                                   
            productRepository.save(product);
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity())));
            orderItem.setOrder(order);
            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);
        Order savedOrder = orderRepository.save(order);
        List<OrderItemResponse> itemResponses = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        for(OrderItem orderItem : savedOrder.getOrderItems()) 
        {
            OrderItemResponse itemResponse = new OrderItemResponse(
                orderItem.getProduct().getName(),
                orderItem.getQuantity(),
                orderItem.getPrice()
            );
            totalAmount = totalAmount.add(orderItem.getPrice());
           
            itemResponses.add(itemResponse);
        }
        OrderResponse orderResponse = new OrderResponse(savedOrder.getOrderId(),
                                                        savedOrder.getCustomerName(),
                                                        itemResponses,
                                                         totalAmount,
                                                        savedOrder.getOrderDate(),
                                                        savedOrder.getStatus());
        


        return  orderResponse;
    }

    public List<OrderResponse> getAllOrders() {
       List<Order> orders = orderRepository.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();


       for(Order order : orders) {
        List<OrderItemResponse> itemResponses = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        for(OrderItem orderItem : order.getOrderItems())
        {
            OrderItemResponse itemResponse = new OrderItemResponse(
                orderItem.getProduct().getName(),
                orderItem.getQuantity(),
                orderItem.getPrice()
            );
            totalAmount = totalAmount.add(orderItem.getPrice());
           
            itemResponses.add(itemResponse);

        }

            OrderResponse orderResponse = new OrderResponse(
                order.getOrderId(),
                order.getCustomerName(),
                itemResponses,
                totalAmount,
                order.getOrderDate(),
                order.getStatus()
            );
            orderResponses.add(orderResponse);
       }

       return orderResponses;
    }

    public List<OrderResponse> getOrdersByCustomer(String customerName) {
        List<Order> orders = orderRepository.findByCustomerNameIgnoreCase(customerName);
        List<OrderResponse> orderResponses = new ArrayList<>();
        for(Order order : orders) {
            List<OrderItemResponse> itemResponses = new ArrayList<>();
            BigDecimal totalAmount = BigDecimal.ZERO;
            for(OrderItem orderItem : order.getOrderItems())
            {
                OrderItemResponse itemResponse = new OrderItemResponse(
                    orderItem.getProduct().getName(),
                    orderItem.getQuantity(),
                    orderItem.getPrice()
                );
                totalAmount = totalAmount.add(orderItem.getPrice());
               
                itemResponses.add(itemResponse);

            }

                OrderResponse orderResponse = new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    itemResponses,
                    totalAmount,
                    order.getOrderDate(),
                    order.getStatus()
                );
                orderResponses.add(orderResponse);
           }

           return orderResponses;


        
    }

}
