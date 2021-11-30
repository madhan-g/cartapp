package com.example.cartapp.controller;

import com.example.cartapp.service.ProductService;
import com.example.cartapp.common.SuccessResponse;
import com.example.cartapp.model.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")

public class ProductController {
    
    @Autowired
	private ProductService productService;

    @PostMapping("/save")
    public SuccessResponse saveProduct(@RequestBody Product product) {
        return new SuccessResponse(productService.saveProduct(product));
    }

    @GetMapping("/{id}")
    public SuccessResponse getAllProductById(@PathVariable("id") String Productid) {
           return new SuccessResponse(productService.getAllProductById(Productid));
    }

    
}
