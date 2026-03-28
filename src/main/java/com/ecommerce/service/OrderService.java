package com.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Order;
import com.ecommerce.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order placeOrder(Order order){
        order.setOrderDate(LocalDateTime.now());
        order.setPaymentStatus("PENDING");

        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(Long userId){
        return orderRepository.findByUserId(userId);
    }
}