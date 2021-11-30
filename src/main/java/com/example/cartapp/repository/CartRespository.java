package com.example.cartapp.repository;

import java.util.List;

import com.example.cartapp.model.Cart;

import org.springframework.data.jpa.repository.JpaRepository;

public  interface CartRespository  extends JpaRepository<Cart,Integer>{
    List<Cart> getAllCartById(int id);
}
