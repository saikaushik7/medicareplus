package com.example.medicareplus.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.medicareplus.model.Doctor;
import com.example.medicareplus.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor addDoctor(Doctor doctor) {

        // Check duplicate email
        if (doctorRepository.existsByEmail(doctor.getEmail())) {
            throw new RuntimeException("Email already exists!");
        }

        // Check duplicate phone
        if (doctorRepository.existsByPhone(doctor.getPhone())) {
            throw new RuntimeException("Phone number already exists!");
        }

        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(String id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found!"));
    }

    // ✅ DELETE DOCTOR
    public void deleteDoctor(String id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Doctor not found!");
        }
        doctorRepository.deleteById(id);
    }
}
