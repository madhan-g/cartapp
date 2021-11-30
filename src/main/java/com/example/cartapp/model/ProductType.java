package com.example.cartapp.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="productType")
public class ProductType {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name= "productType_id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category categoryId;
}