package com.example.cartapp.model;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data

public class OrderItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name="product_id")
    private int productId;

    @Column(name = "name")
    String name;
    
    @Column(name= "amount")
    private int amount;

    @Column(name = "price")
    private float price;
    
    @Column(name = "quantity")
    private int quantity;

}
