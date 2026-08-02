package com.petra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petra.entity.Breed;

@Repository
public interface BreedRepository extends JpaRepository<Breed, Integer> {

}