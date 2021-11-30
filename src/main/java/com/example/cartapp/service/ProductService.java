package com.example.cartapp.service;

import java.util.List;

import com.example.cartapp.model.Product;
import com.example.cartapp.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ProductService {


    @Autowired
     private ProductRepository productRepository;

     public Product saveProduct(Product product) {
          product.onSave();
         return productRepository.save(product);
     }    


     public List<Product> getAllProductById(String id) {
         return productRepository.getAllProductById(id);
     }
}
