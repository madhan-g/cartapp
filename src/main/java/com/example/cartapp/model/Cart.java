package com.example.cartapp.model;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;

import javax.persistence.ManyToMany;


import lombok.Data;

@Entity
@Data
public class Cart extends BaseModel {

    @Column(name ="quantity")
    private int quantity;
    
    @Column(name ="price")
    private float price; 

    @ManyToMany
    @Column(name= "product")
    private Set<Product> product;

}
