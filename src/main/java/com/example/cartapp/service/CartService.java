package com.example.cartapp.service;

import java.util.List;

import com.example.cartapp.model.Cart;
import com.example.cartapp.repository.CartRespository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service 
public class CartService {
    
@Autowired
private CartRespository cartRespository;

public Cart saveCart(Cart cart) {
   return cartRespository.save(cart);
}

public List<Cart>  getAllCartById(int id){
   return cartRespository.getAllCartById(id);
}


}
