package com.petra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petra.entity.VaccinationRecord;
import com.petra.repository.VaccinationRecordRepository;

@Service
public class VaccinationRecordService {

    @Autowired
    private VaccinationRecordRepository repository;

    // Get all vaccination records
    public List<VaccinationRecord> getAllRecords() {
        return repository.findAll();
    }

    // Save vaccination record
    public VaccinationRecord saveRecord(VaccinationRecord record) {
        return repository.save(record);
    }

    // Get record by ID
    public VaccinationRecord getRecordById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // Get records by Pet ID
    public List<VaccinationRecord> getRecordsByPetId(Integer petId) {
        return repository.findByPetPetId(petId);
    }

    // Update vaccination record
    public VaccinationRecord updateRecord(Integer id, VaccinationRecord record) {

        VaccinationRecord existingRecord = repository.findById(id).orElse(null);

        if (existingRecord != null) {

            existingRecord.setPet(record.getPet());
            existingRecord.setVaccineName(record.getVaccineName());
            existingRecord.setVaccinationDate(record.getVaccinationDate());
            existingRecord.setNextDueDate(record.getNextDueDate());
            existingRecord.setStatus(record.getStatus());

            return repository.save(existingRecord);
        }

        return null;
    }
}