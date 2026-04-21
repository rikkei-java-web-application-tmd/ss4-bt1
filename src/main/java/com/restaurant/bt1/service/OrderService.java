package com.restaurant.bt1.service;

import com.restaurant.bt1.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public String getMessage() {
        return orderRepository.getData();
    }
}