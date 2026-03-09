package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;



@Controller
public class HomePageController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return """
               <h2>Available APIs</h2>
               <ul>
                 <li>POST /login</li>
                 <li>POST /register</li>
                 <li>GET /products</li>
                 <li>GET /orders</li>
                 <li>POST /orders/placeOrder</li>
                 <li>GET /orders/myOrders</li>

               </ul>
               """;
    }
}
