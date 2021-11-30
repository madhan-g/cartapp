   package com.example.cartapp.model;

import javax.persistence.Entity;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

import lombok.Data;


@Entity
@Data
@Table(name = "order_table")

public class Order extends BaseModel{
  
   @Column(name="quantity")
   private int quantity;

   @ManyToMany
   @Column(name= "product")
   private Set<Product> product;
   

}
