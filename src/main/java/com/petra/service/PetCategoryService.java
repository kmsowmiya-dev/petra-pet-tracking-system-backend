package com.petra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petra.entity.PetCategory;
import com.petra.repository.PetCategoryRepository;

@Service
public class PetCategoryService {

    @Autowired
    private PetCategoryRepository repository;

    // Get all categories
    public List<PetCategory> getAllCategories() {
        return repository.findAll();
    }

    // Save category
    public PetCategory saveCategory(PetCategory category) {
        return repository.save(category);
    }
}