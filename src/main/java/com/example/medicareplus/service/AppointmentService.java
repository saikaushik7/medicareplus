package com.example.medicareplus.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.medicareplus.model.Appointment;
import com.example.medicareplus.model.Doctor;
import com.example.medicareplus.repository.AppointmentRepository;
import com.example.medicareplus.repository.DoctorRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
    }

    public Appointment bookAppointment(Appointment appointment) {

        Doctor doctor = doctorRepository.findById(appointment.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found!"));

        if (appointmentRepository.existsByDoctorIdAndAppointmentTime(
                appointment.getDoctorId(), appointment.getAppointmentTime())) {

            throw new RuntimeException("This time slot is already booked!");
        }

        appointment.setDoctorName(doctor.getName());

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointments() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> getDoctorAppointments(String doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public List<Appointment> getAppointmentsByEmail(String email) {
        return appointmentRepository.findByPatientEmail(email);
    }

    public Appointment getAppointmentById(String id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found!"));
    }

    public void cancelAppointment(String id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found!"));

        // Use delete(entity) — more reliable in MongoDB
        appointmentRepository.delete(appointment);
    }
}
