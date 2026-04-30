package com.hospital.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.Appointment;

public interface AppointmentRepositry extends JpaRepository<Appointment, Long>{

}
