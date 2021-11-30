package com.example.cartapp.repository;

import java.util.List;

import com.example.cartapp.model.Category;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CategoryRespository extends JpaRepository<Category,String> {
    List<Category> getAllCategoryById(int id);
}
