package com.restaurant.bt1.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public String getData() {
        return "Hello from Repository!";
    }
}