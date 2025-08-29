package com.appointment.doctor_booking.controller;

import com.appointment.doctor_booking.entity.Appointment;
import com.appointment.doctor_booking.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // -------------------------
    // Get all appointments
    // -------------------------
    @GetMapping
    public List<Appointment> getAllAppointments() {
        System.out.println("[" + LocalDateTime.now() + "] Fetching all appointments...");
        return appointmentService.getAllAppointments();
    }

    // -------------------------
    // Get appointment by ID
    // -------------------------
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        System.out.println("[" + LocalDateTime.now() + "] Fetching appointment ID: " + id);
        return appointmentService.getAppointmentById(id);
    }

    // -------------------------
    // Book new appointment
    // -------------------------
    @PostMapping
    public Appointment addAppointment(@RequestBody Appointment appointment) {
        System.out.println("[" + LocalDateTime.now() + "] Booking appointment: " + appointment);
        return appointmentService.addAppointment(appointment);
    }

    // -------------------------
    // Update appointment
    // -------------------------
    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        System.out.println("[" + LocalDateTime.now() + "] Updating appointment ID: " + id);
        return appointmentService.updateAppointment(id, appointment);
    }

    // -------------------------
    // Cancel appointment
    // -------------------------
    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        System.out.println("[" + LocalDateTime.now() + "] Canceling appointment ID: " + id);
        return appointmentService.deleteAppointment(id);
    }

    // -------------------------
    // Get all appointments for a patient
    // -------------------------
    @GetMapping("/patient/{patientId}")
    public List<Appointment> getAppointmentsByPatient(@PathVariable Long patientId) {
        System.out.println("[" + LocalDateTime.now() + "] Fetching appointments for patient ID: " + patientId);
        return appointmentService.getAppointmentsByPatientId(patientId);
    }

    // -------------------------
    // Get all appointments for a doctor
    // -------------------------
    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> getAppointmentsByDoctor(@PathVariable Long doctorId) {
        System.out.println("[" + LocalDateTime.now() + "] Fetching appointments for doctor ID: " + doctorId);
        return appointmentService.getAppointmentsByDoctorId(doctorId);
    }
}
