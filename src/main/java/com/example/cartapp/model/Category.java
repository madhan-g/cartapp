package com.example.cartapp.model;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToMany;

import javax.persistence.Table;

@Entity
@Table(name="category")
public class Category extends BaseModel {

    @Column(name = "categoryName")
    private String categoryName;

    @ManyToMany
    @Column(name= "product")
    private Set<Product> product;
    
}
