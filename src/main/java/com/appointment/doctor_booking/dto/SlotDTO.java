package com.appointment.doctor_booking.dto;

public class SlotDTO {
    private Long slotId;
    private String time;
    private String status; // "Available" or "Booked"

    public SlotDTO(Long slotId, String time, String status) {
        this.slotId = slotId;
        this.time = time;
        this.status = status;
    }

    // Getters & Setters
    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
