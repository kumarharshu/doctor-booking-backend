package com.appointment.doctor_booking.service;

import com.appointment.doctor_booking.entity.Patient;
import com.appointment.doctor_booking.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // Login patient by email and password
    public Patient login(String email, String password) {
        Optional<Patient> patientOpt = patientRepository.findByEmail(email);
        if (patientOpt.isPresent() && patientOpt.get().getPassword().equals(password)) {
            return patientOpt.get();
        }
        return null; // login failed
    }

    // Get patient by ID
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));
    }

    // Update patient details
    public Patient updatePatient(Long id, Patient updatedPatient) {
        Patient existingPatient = getPatientById(id);
        existingPatient.setName(updatedPatient.getName());
        existingPatient.setAge(updatedPatient.getAge());
        existingPatient.setContact(updatedPatient.getContact());
        existingPatient.setEmail(updatedPatient.getEmail());
        existingPatient.setPassword(updatedPatient.getPassword());
        return patientRepository.save(existingPatient);
    }

    // Signup new patient
    public Patient savePatient(Patient patient) {
        // Optional: check if email already exists
        if(patientRepository.findByEmail(patient.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists: " + patient.getEmail());
        }
        return patientRepository.save(patient);
    }
}
