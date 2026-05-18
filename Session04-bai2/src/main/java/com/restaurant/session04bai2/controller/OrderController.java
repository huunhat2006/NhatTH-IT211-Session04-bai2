package com.restaurant.session04bai2.controller;

import com.restaurant.session04bai2.dto.CreateOrderRequest;
import com.restaurant.session04bai2.model.Order;
import com.restaurant.session04bai2.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService = new OrderService();

    @PostMapping
    public Order createOrder(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }
}