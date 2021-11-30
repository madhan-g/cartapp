package com.example.cartapp.controller;

import com.example.cartapp.common.SuccessResponse;
import com.example.cartapp.model.Cart;
import com.example.cartapp.repository.CartRespository;
import com.example.cartapp.service.CartService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired 
    public CartService cartService;

    @PostMapping("/save")
    public SuccessResponse saveCart(@RequestBody Cart cart) {
       return new SuccessResponse(cartService.saveCart(cart));
    }
    
     @GetMapping("/list")
     public SuccessResponse getallProductById(@PathVariable("id") int Cartid) {
         return new SuccessResponse(cartService.getAllCartById(Cartid));
    }


}
