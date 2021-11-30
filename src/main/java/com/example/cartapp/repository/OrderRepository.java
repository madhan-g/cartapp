package com.example.cartapp.repository;

import java.util.List;

import com.example.cartapp.model.Order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Integer>{
    
    List<Order> getAllOrderById(int id);

}
