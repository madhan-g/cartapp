package com.example.cartapp.model;

import javax.persistence.GenerationType;
import javax.persistence.Id;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

import lombok.Data;

@Entity
@Data
public class Product extends BaseModel{
    
    // @JoinColumn(name = "productType_id")
    // private int productTypeId;

    @Column(name ="price")
    private  float price;

    @Column(name="quantity")
    private int quantity;

    


  

}
