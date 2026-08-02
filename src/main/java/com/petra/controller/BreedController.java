package com.petra.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.petra.entity.Breed;
import com.petra.service.BreedService;

@RestController
@RequestMapping("/breeds")
public class BreedController {

    @Autowired
    private BreedService service;

    @GetMapping
    public List<Breed> getAllBreeds() {
        return service.getAllBreeds();
    }
    
    @GetMapping("/{id}")
    public Breed getBreedById(@PathVariable Integer id) {
        return service.getBreedById(id);
    }

    @PostMapping
    public Breed saveBreed(@RequestBody Breed breed) {
        return service.saveBreed(breed);
    }
    @PutMapping("/{id}")
    public Breed updateBreed(@PathVariable Integer id, @RequestBody Breed breed) {
        return service.updateBreed(id, breed);
    }
}