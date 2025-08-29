package com.appointment.doctor_booking.controller;

import com.appointment.doctor_booking.entity.Slot;
import com.appointment.doctor_booking.service.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/slots")
public class SlotController {

    @Autowired
    private SlotService slotService;

    // -------------------------
    // Get all slots
    // -------------------------
    @GetMapping
    public ResponseEntity<List<Slot>> getAllSlots() {
        List<Slot> slots = slotService.getAllSlots();
        return ResponseEntity.ok(slots);
    }

    // -------------------------
    // Get slot by ID
    // -------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getSlotById(@PathVariable Long id) {
        try {
            Slot slot = slotService.getSlotById(id);
            return ResponseEntity.ok(slot);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // -------------------------
    // Add slot
    // -------------------------
    @PostMapping
    public ResponseEntity<Slot> addSlot(@RequestBody Slot slot) {
        Slot savedSlot = slotService.addSlot(slot);
        return ResponseEntity.ok(savedSlot);
    }

    // -------------------------
    // Update slot
    // -------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSlot(@PathVariable Long id, @RequestBody Slot slot) {
        try {
            Slot updatedSlot = slotService.updateSlot(id, slot);
            return ResponseEntity.ok(updatedSlot);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // -------------------------
    // Delete slot
    // -------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSlot(@PathVariable Long id) {
        try {
            String msg = slotService.deleteSlot(id);
            return ResponseEntity.ok(msg);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // -------------------------
    // Get slots by doctor ID
    // -------------------------
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<?> getSlotsByDoctor(@PathVariable Long doctorId) {
        try {
            List<Slot> slots = slotService.getSlotsByDoctorId(doctorId);
            return ResponseEntity.ok(slots);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
