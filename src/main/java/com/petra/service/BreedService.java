package com.petra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petra.entity.Breed;
import com.petra.repository.BreedRepository;

@Service
public class BreedService {

    @Autowired
    private BreedRepository repository;

    public List<Breed> getAllBreeds() {
        return repository.findAll();
    }

    public Breed saveBreed(Breed breed) {
        return repository.save(breed);
    }
    public Breed getBreedById(Integer id) {
        return repository.findById(id).orElse(null);
    }
    public Breed updateBreed(Integer id, Breed breed) {
        Breed existingBreed = repository.findById(id).orElse(null);

        if (existingBreed != null) {
            existingBreed.setBreedName(breed.getBreedName());
            return repository.save(existingBreed);
        }

        return null;
    }
}