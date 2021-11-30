package com.example.cartapp.service;

import java.util.List;

import com.example.cartapp.model.Category;
import com.example.cartapp.repository.CategoryRespository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@Service
public class CategoryService {
   @Autowired  
   private CategoryRespository categoryRespository;
   
   @PostMapping("/save")
   public Category save(Category category){
       return categoryRespository.save(category);
   }
   
   @GetMapping("/list")
   public List<Category> getAllCategoryById(int id){
      return categoryRespository.getAllCategoryById(id);
   }
}
