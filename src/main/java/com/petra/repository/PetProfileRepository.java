package com.petra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petra.entity.PetProfile;

public interface PetProfileRepository extends JpaRepository<PetProfile, Integer> {

    List<PetProfile> findByUserId(Integer userId);

}