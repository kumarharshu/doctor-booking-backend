package com.appointment.doctor_booking.dto;

import java.util.List;

public class DoctorSlotsDTO {
    private Long doctorId;
    private String name;
    private String specialization;
    private List<SlotDTO> slots;

    public DoctorSlotsDTO(Long doctorId, String name, String specialization, List<SlotDTO> slots) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.slots = slots;
    }

    // Getters & Setters
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public List<SlotDTO> getSlots() { return slots; }
    public void setSlots(List<SlotDTO> slots) { this.slots = slots; }
}
