package com.appointment.doctor_booking.repository;

import com.appointment.doctor_booking.entity.Appointment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

	List<Appointment> findByPatient_PatientId(Long patientId);

	List<Appointment> findByDoctor_DoctorId(Long doctorId);
}
