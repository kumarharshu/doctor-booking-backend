package com.appointment.doctor_booking.controller;

import com.appointment.doctor_booking.entity.Patient;
import com.appointment.doctor_booking.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    // -------------------------
    // Signup Endpoint
    // -------------------------
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Patient patient) {
        System.out.println("[" + LocalDateTime.now() + "] Signup request received: " + patient);
        try {
            Patient savedPatient = patientService.savePatient(patient);
            System.out.println("[" + LocalDateTime.now() + "] Signup successful: " + savedPatient);
            return ResponseEntity.ok(savedPatient);
        } catch (RuntimeException e) {
            System.out.println("[" + LocalDateTime.now() + "] Signup failed: " + e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // -------------------------
    // Login Endpoint
    // -------------------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Patient loginRequest) {
        System.out.println("[" + LocalDateTime.now() + "] Login request received: Email = " + loginRequest.getEmail());
        Patient patient = patientService.login(loginRequest.getEmail(), loginRequest.getPassword());
        if (patient == null) {
            System.out.println("[" + LocalDateTime.now() + "] Login failed: Invalid email or password - " + loginRequest.getEmail());
            return ResponseEntity.status(401).body("Invalid email or password");
        }
        System.out.println("[" + LocalDateTime.now() + "] Login successful: " + patient);
        return ResponseEntity.ok(patient);
    }

    // -------------------------
    // Get Patient by ID
    // -------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable Long id) {
        try {
            Patient patient = patientService.getPatientById(id);
            return ResponseEntity.ok(patient);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // -------------------------
    // Update Patient Details
    // -------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePatient(@PathVariable Long id, @RequestBody Patient updatedPatient) {
        try {
            Patient patient = patientService.updatePatient(id, updatedPatient);
            return ResponseEntity.ok(patient);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
