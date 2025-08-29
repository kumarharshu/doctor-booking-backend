package com.appointment.doctor_booking.service;

import com.appointment.doctor_booking.entity.Slot;
import com.appointment.doctor_booking.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SlotService {

    @Autowired
    private SlotRepository slotRepository;

    // Get all slots
    public List<Slot> getAllSlots() {
        return slotRepository.findAll();
    }

    // Get slot by ID
    public Slot getSlotById(Long id) {
        return slotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found with ID: " + id));
    }

    // Add slot
    public Slot addSlot(Slot slot) {
        return slotRepository.save(slot);
    }

    // Update slot
    public Slot updateSlot(Long id, Slot updatedSlot) {
        Slot existingSlot = getSlotById(id);
        existingSlot.setTime(updatedSlot.getTime());
        existingSlot.setDoctor(updatedSlot.getDoctor());
        return slotRepository.save(existingSlot);
    }

    // Delete slot
    public String deleteSlot(Long id) {
        Slot existingSlot = getSlotById(id);
        slotRepository.delete(existingSlot);
        return "Slot deleted successfully";
    }

    // Get slots by doctor ID
    public List<Slot> getSlotsByDoctorId(Long doctorId) {
        List<Slot> slots = slotRepository.findByDoctorDoctorId(doctorId);
        if (slots.isEmpty()) {
            throw new RuntimeException("No slots found for doctor ID: " + doctorId);
        }
        return slots;
    }
}
