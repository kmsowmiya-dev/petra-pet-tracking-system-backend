package com.petra.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.petra.entity.PetProfile;
import com.petra.service.PetProfileService;

@RestController
@RequestMapping("/pets")
public class PetProfileController {

    @Autowired
    private PetProfileService service;

    @GetMapping
    public List<PetProfile> getAllPets() {
        return service.getAllPets();
    }

    @GetMapping("/{id}")
    public PetProfile getPetById(@PathVariable Integer id) {
        return service.getPetById(id);
    }

    @PostMapping
    public PetProfile savePet(@RequestBody PetProfile pet) {
        return service.savePet(pet);
    }

    @PutMapping("/{id}")
    public PetProfile updatePet(@PathVariable Integer id,
                                @RequestBody PetProfile pet) {
        return service.updatePet(id, pet);
    }
    @GetMapping("/user/{userId}")
    public List<PetProfile> getPetsByUserId(@PathVariable Integer userId) {
        return service.getPetsByUserId(userId);
    }
}