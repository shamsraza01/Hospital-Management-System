package com.hospital.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.Patient;

public interface PatientRepositry extends JpaRepository<Patient, Long>{

}
