package com.appointment.doctor_booking.service;

import com.appointment.doctor_booking.entity.Appointment;
import com.appointment.doctor_booking.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // -------------------------
    // Get all appointments
    // -------------------------
    public List<Appointment> getAllAppointments() {
        System.out.println("[" + LocalDateTime.now() + "] Fetching all appointments...");
        return appointmentRepository.findAll();
    }

    // -------------------------
    // Get appointment by ID
    // -------------------------
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));
    }

    // -------------------------
    // Book appointment
    // -------------------------
    public Appointment addAppointment(Appointment appointment) {
        appointment.setStatus("BOOKED"); // default status
        System.out.println("[" + LocalDateTime.now() + "] Booking new appointment...");
        return appointmentRepository.save(appointment);
    }

    // -------------------------
    // Update appointment
    // -------------------------
    public Appointment updateAppointment(Long id, Appointment appointment) {
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));

        existing.setStatus(appointment.getStatus());
        existing.setDescription(appointment.getDescription());
        existing.setDiseaseDetail(appointment.getDiseaseDetail());
        existing.setDoctor(appointment.getDoctor());
        existing.setPatient(appointment.getPatient());
        existing.setSlot(appointment.getSlot());

        System.out.println("[" + LocalDateTime.now() + "] Updating appointment ID: " + id);
        return appointmentRepository.save(existing);
    }

    // -------------------------
    // Cancel appointment
    // -------------------------
    public String deleteAppointment(Long id) {
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));

        appointmentRepository.deleteById(id);
        System.out.println("[" + LocalDateTime.now() + "] Cancelled appointment ID: " + id);
        return "Appointment removed with id " + id;
    }

    // -------------------------
    // Get all appointments for a patient
    // -------------------------
    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        System.out.println("[" + LocalDateTime.now() + "] Fetching appointments for patient ID: " + patientId);
        return appointmentRepository.findByPatient_PatientId(patientId);
    }

    // -------------------------
    // Get all appointments for a doctor
    // -------------------------
    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        System.out.println("[" + LocalDateTime.now() + "] Fetching appointments for doctor ID: " + doctorId);
        return appointmentRepository.findByDoctor_DoctorId(doctorId);
    }
}
