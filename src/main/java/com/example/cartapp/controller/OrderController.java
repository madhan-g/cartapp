package com.example.cartapp.controller;

import com.example.cartapp.common.SuccessResponse;
import com.example.cartapp.model.Order;
import com.example.cartapp.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/order")

public class OrderController{

    @Autowired
	private OrderService orderService;

    @PostMapping("/save")
    public SuccessResponse saveOrder(@RequestBody Order order){
            return new SuccessResponse(orderService.save(order));
    }   

    @GetMapping("/list")
    public SuccessResponse getAllOrderById(@PathVariable("id") int Orderid) {

        return new SuccessResponse(orderService.getAllOrderById(Orderid));

    }
    
    

    
}