package com.petra.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.petra.entity.VaccinationRecord;
import com.petra.service.VaccinationRecordService;

@RestController
@RequestMapping("/vaccinations")
public class VaccinationRecordController {

    @Autowired
    private VaccinationRecordService service;

    // Get all vaccination records
    @GetMapping
    public List<VaccinationRecord> getAllRecords() {
        return service.getAllRecords();
    }

    // Get vaccination record by ID
    @GetMapping("/{id}")
    public VaccinationRecord getRecordById(@PathVariable Integer id) {
        return service.getRecordById(id);
    }

    // Get vaccination records by Pet ID
    @GetMapping("/pet/{petId}")
    public List<VaccinationRecord> getRecordsByPetId(@PathVariable Integer petId) {
        return service.getRecordsByPetId(petId);
    }

    // Add vaccination record
    @PostMapping
    public VaccinationRecord saveRecord(@RequestBody VaccinationRecord record) {
        return service.saveRecord(record);
    }

    // Update vaccination record
    @PutMapping("/{id}")
    public VaccinationRecord updateRecord(@PathVariable Integer id,
                                          @RequestBody VaccinationRecord record) {
        return service.updateRecord(id, record);
    }
}