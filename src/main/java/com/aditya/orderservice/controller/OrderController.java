package com.aditya.orderservice.controller;

import com.aditya.orderservice.entity.Order;
import com.aditya.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orders/{orderId}")
    public Order getOrderById(@PathVariable("orderId") Long orderID) {
        Optional<Order> order = orderService.findById(orderID);
        return order.get();
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderService.findAll();
    }

    @PostMapping("/create")
    public Order createOrder(@RequestBody Order order) {
        return orderService.saveOrder(order);
    }

    @DeleteMapping("/orders/{orderId}")
    public String deleteByOrderId(@PathVariable Long orderId) {
        orderService.deleteOrderById(orderId);
        return "Deleted Successfully";
    }

}
