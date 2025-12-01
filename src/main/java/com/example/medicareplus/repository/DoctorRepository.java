package com.example.medicareplus.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.medicareplus.model.Doctor;

public interface DoctorRepository extends MongoRepository<Doctor, String> {
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
}
