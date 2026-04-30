package com.hospital.service.impl;

import org.springframework.stereotype.Service;

import com.hospital.entity.Appointment;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;
import com.hospital.repositry.AppointmentRepositry;
import com.hospital.repositry.DoctorRepository;
import com.hospital.repositry.PatientRepositry;
import com.hospital.service.AppointmentService;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepositry appointmentRepo;
    private final DoctorRepository doctorRepo;
    private final PatientRepositry patientRepo;

    public AppointmentServiceImpl(AppointmentRepositry appointmentRepo,
                                  DoctorRepository doctorRepo,
                                  PatientRepositry patientRepo) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }

    @Override
    public Appointment bookAppointment(Long doctorId, Long patientId, Appointment appointment) {

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        return appointmentRepo.save(appointment);
    }
}
