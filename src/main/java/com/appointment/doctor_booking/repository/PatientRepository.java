package com.appointment.doctor_booking.repository;

import com.appointment.doctor_booking.entity.Patient;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {

	Optional<Patient> findByEmail(String email);

	Optional<Patient> findByEmailAndPassword(String email, String password);
}
