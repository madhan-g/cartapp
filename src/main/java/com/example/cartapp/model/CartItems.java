package com.example.cartapp.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import lombok.Data;

@Entity
@Data
public class CartItems extends BaseModel{
    
    @Column(name ="quantity")
    private int quantity;
    
    @Column(name ="price")
    private float price;
    
    @OneToOne
    @JoinColumn(name = "cartid")
    private Cart cartid;

    @OneToOne
    @JoinColumn(name="orderid")
    private Order orderid;
}
