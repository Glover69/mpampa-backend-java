package com.danielglover.controllers;


import com.danielglover.entities.Order;
import com.danielglover.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.Console;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/all")
    public List<Order> getAllOrders(String email){
        return orderService.getAllUsersOrders(email);
    }

    @GetMapping("/one")
    public Order getSpecificOrder(@RequestParam(required = false) String email, @RequestParam(required = false) String orderID){
        if (orderID == null && email == null){
            ResponseEntity.badRequest().body("Provide either an orderID or email as a query param");
        }

        return orderService.getSpecificOrder(orderID, email);
    }
}
