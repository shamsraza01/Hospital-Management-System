package com.hospital.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.entity.Patient;
import com.hospital.repositry.PatientRepositry;
import com.hospital.service.PatientService;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepositry repository;

    public PatientServiceImpl(PatientRepositry repository) {
        this.repository = repository;
    }

    @Override
    public Patient savePatient(Patient patient) {
        return repository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    @Override
    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Override
    public void deletePatient(Long id) {
        repository.deleteById(id);
    }
}
