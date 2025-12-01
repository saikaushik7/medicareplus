package com.example.medicareplus.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.medicareplus.model.Appointment;

public interface AppointmentRepository extends MongoRepository<Appointment, String> {

    boolean existsByDoctorIdAndAppointmentTime(String doctorId, String appointmentTime);

    List<Appointment> findByDoctorId(String doctorId);

    List<Appointment> findByPatientEmail(String email);
}
