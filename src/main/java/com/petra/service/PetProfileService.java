package com.petra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petra.entity.PetProfile;
import com.petra.repository.PetProfileRepository;

@Service
public class PetProfileService {

    @Autowired
    private PetProfileRepository repository;

    // Get all pets
    public List<PetProfile> getAllPets() {
        return repository.findAll();
    }

    // Save a pet
    public PetProfile savePet(PetProfile pet) {
        return repository.save(pet);
    }

    // Get pet by ID
    public PetProfile getPetById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // Update pet
    public PetProfile updatePet(Integer id, PetProfile pet) {

        PetProfile existingPet = repository.findById(id).orElse(null);

        if (existingPet != null) {
            existingPet.setPetName(pet.getPetName());
            existingPet.setGender(pet.getGender());
            existingPet.setWeight(pet.getWeight());
            existingPet.setColor(pet.getColor());
            existingPet.setAgeMonths(pet.getAgeMonths());
            existingPet.setDateOfBirth(pet.getDateOfBirth());
            existingPet.setAdoptionDate(pet.getAdoptionDate());
            existingPet.setPetPhoto(pet.getPetPhoto());
            existingPet.setBreed(pet.getBreed());

            return repository.save(existingPet);
        }

        return null;
    }
    public List<PetProfile> getPetsByUserId(Integer userId) {
        return repository.findByUserId(userId);
    }
}