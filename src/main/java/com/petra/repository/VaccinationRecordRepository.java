package com.petra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petra.entity.VaccinationRecord;

public interface VaccinationRecordRepository extends JpaRepository<VaccinationRecord, Integer> {

    List<VaccinationRecord> findByPetPetId(Integer petId);

}