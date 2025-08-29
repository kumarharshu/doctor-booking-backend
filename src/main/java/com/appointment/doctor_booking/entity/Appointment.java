package com.appointment.doctor_booking.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;

    private String status;
    private String description;
    private String diseaseDetail;

    @OneToOne
    @JoinColumn(name = "patient_id", unique = true)
    @JsonBackReference
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    @JsonIgnore   // 🔴 prevent infinite recursion Doctor <-> Appointment
    private Doctor doctor;

    @OneToOne
    @JoinColumn(name = "slot_id", unique = true)
    @JsonIgnore   // 🔴 also ignore slot if you don’t need nested slot in every response
    private Slot slot;

    // Getters and Setters
    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDiseaseDetail() { return diseaseDetail; }
    public void setDiseaseDetail(String diseaseDetail) { this.diseaseDetail = diseaseDetail; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public Slot getSlot() { return slot; }
    public void setSlot(Slot slot) { this.slot = slot; }
}
