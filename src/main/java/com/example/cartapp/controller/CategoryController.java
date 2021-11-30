package com.example.cartapp.controller;

import com.example.cartapp.common.SuccessResponse;
import com.example.cartapp.model.Category;
import com.example.cartapp.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/category")

public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/save")
    public SuccessResponse saveCategory(@RequestBody Category category){
        return new SuccessResponse(categoryService.save(category));
    }

    @GetMapping("/list")
    public SuccessResponse getAllCategoryById(@PathVariable("id") int Categoryid) {
        return new SuccessResponse(categoryService.getAllCategoryById(Categoryid));

    }
    
}
