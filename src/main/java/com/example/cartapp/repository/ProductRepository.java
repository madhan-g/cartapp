package com.example.cartapp.repository;

import java.util.List;

import com.example.cartapp.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository <Product,String>{
      List<Product> getAllProductById(String id);
}
