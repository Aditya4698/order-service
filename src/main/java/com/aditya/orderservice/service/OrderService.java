package com.aditya.orderservice.service;

import com.aditya.orderservice.entity.Order;

import java.util.List;
import java.util.Optional;

public interface OrderService {

    public Optional<Order> findById(Long orderId);

    public List<Order> findAll();

    public Order saveOrder(Order order);

    public void deleteOrderById(Long orderId);
}
