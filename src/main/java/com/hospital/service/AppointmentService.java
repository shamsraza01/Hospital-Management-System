package com.hospital.service;

import com.hospital.entity.Appointment;

public interface AppointmentService {
    Appointment bookAppointment(Long doctorId, Long patientId, Appointment appointment);
}
