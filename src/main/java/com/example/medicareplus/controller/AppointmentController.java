package com.example.medicareplus.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.medicareplus.model.Appointment;
import com.example.medicareplus.service.AppointmentService;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/book")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        return appointmentService.bookAppointment(appointment);
    }

    @GetMapping("/all")
    public List<Appointment> getAll() {
        return appointmentService.getAppointments();
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> doctorAppointments(@PathVariable String doctorId) {
        return appointmentService.getDoctorAppointments(doctorId);
    }

    @GetMapping("/patient/{email}")
    public List<Appointment> getAppointmentsByEmail(@PathVariable String email) {
        return appointmentService.getAppointmentsByEmail(email);
    }

    @GetMapping("/{id}")
    public Appointment getAppointment(@PathVariable String id) {
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/cancel/{id}")
    public String cancelAppointment(@PathVariable String id) {
        appointmentService.cancelAppointment(id);
        return "Appointment cancelled successfully!";
    }
}
