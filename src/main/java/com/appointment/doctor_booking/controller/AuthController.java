package com.appointment.doctor_booking.controller;

import com.appointment.doctor_booking.entity.Patient;
import com.appointment.doctor_booking.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @Autowired
    private PatientRepository patientRepository;

    // Signup endpoint
    @PostMapping(value = "/signup", consumes = "application/json")
    public Patient signup(@RequestBody Patient patient) {
        System.out.println("[" + LocalDateTime.now() + "] Signup request received: " + patient);

        Optional<Patient> existing = patientRepository.findByEmail(patient.getEmail());
        if (existing.isPresent()) {
            System.out.println("[" + LocalDateTime.now() + "] Signup failed: Email already exists - " + patient.getEmail());
            throw new RuntimeException("Email already exists");
        }

        Patient savedPatient = patientRepository.save(patient);
        System.out.println("[" + LocalDateTime.now() + "] Signup successful: " + savedPatient);
        return savedPatient;
    }

    // Login endpoint
    @PostMapping(value = "/login", consumes = "application/json")
    public Patient login(@RequestBody Patient loginRequest) {
        System.out.println("[" + LocalDateTime.now() + "] Login request received: Email = " + loginRequest.getEmail());

        Optional<Patient> patient = patientRepository.findByEmailAndPassword(
                loginRequest.getEmail(), loginRequest.getPassword());

        if (patient.isEmpty()) {
            System.out.println("[" + LocalDateTime.now() + "] Login failed: Invalid email or password - " + loginRequest.getEmail());
            throw new RuntimeException("Invalid email or password");
        }

        System.out.println("[" + LocalDateTime.now() + "] Login successful: " + patient.get());
        return patient.get();
    }
}
