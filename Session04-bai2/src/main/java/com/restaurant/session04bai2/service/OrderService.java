package com.restaurant.session04bai2.service;

import com.restaurant.session04bai2.dto.CreateOrderRequest;
import com.restaurant.session04bai2.model.Order;

import java.util.UUID;

public class OrderService {

    public Order createOrder(CreateOrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        return new Order(
                orderId,
                request.getCustomerName(),
                request.getAddress(),
                request.getProductId(),
                request.getQuantity()
        );
    }
}