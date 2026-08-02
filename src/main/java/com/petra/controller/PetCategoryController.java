package com.petra.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.petra.entity.PetCategory;
import com.petra.service.PetCategoryService;

@RestController
@RequestMapping("/api/categories")
public class PetCategoryController {

    @Autowired
    private PetCategoryService service;

    // Get all categories
    @GetMapping
    public List<PetCategory> getAllCategories() {
        return service.getAllCategories();
    }

    // Save a category
    @PostMapping
    public PetCategory saveCategory(@RequestBody PetCategory category) {
        return service.saveCategory(category);
    }
}