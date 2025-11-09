package com.smartordermanagement.orderservice.controller;

import com.smartordermanagement.orderservice.model.OrderRequest;
import com.smartordermanagement.orderservice.entity.Order;
import com.smartordermanagement.orderservice.service.orderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class ordercontroller {

    private final orderService orderService;

    public ordercontroller(orderService orderService) {
        this.orderService = orderService;
    }


    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request) {
        Order createdOrder = orderService.placeOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        return ResponseEntity.ok(order);
    }
    @GetMapping
    public String info() {
        return " Order Service is up and running! Use POST /orders to create a new order.";
    }



}
