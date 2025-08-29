package com.appointment.doctor_booking.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long slotId;

    private String time;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    @JsonBackReference   // prevents infinite loop with Doctor
    private Doctor doctor;

    @OneToOne(mappedBy = "slot")
    @JsonIgnore          // prevent recursion Slot → Appointment → Doctor
    private Appointment appointment;

    // Getters and Setters
    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }
}
