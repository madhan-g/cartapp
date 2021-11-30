package com.example.cartapp.model;


import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToMany;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class User extends BaseModel{
    
    private String name;
    private String email;
    private String mobileNumber;
    private String password;

    @ManyToMany
    @Column(name= "Cart")
    private Set<Cart> cart;
  
}