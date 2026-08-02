package com.petra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petra.entity.PetCategory;

@Repository
public interface PetCategoryRepository extends JpaRepository<PetCategory, Integer> {

}