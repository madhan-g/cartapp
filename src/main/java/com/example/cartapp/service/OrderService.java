package com.example.cartapp.service;

import java.util.List;

import com.example.cartapp.model.Order;
import com.example.cartapp.model.OrderItem;
import com.example.cartapp.repository.OrderRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    
    public Order save(Order order){
        return orderRepository.save(order);
    }
    
    public List<Order> getAllOrderById(int id){
        return orderRepository.getAllOrderById(id);
    }
}
