package com.appointment.doctor_booking.controller;

import com.appointment.doctor_booking.entity.Doctor;
import com.appointment.doctor_booking.service.DoctorService;
import com.appointment.doctor_booking.dto.DoctorSlotsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "http://localhost:4200")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // -------------------------
    // Get all doctors
    // -------------------------
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    // -------------------------
    // Get doctor by ID
    // -------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return doctor != null ? ResponseEntity.ok(doctor) : ResponseEntity.notFound().build();
    }

    // -------------------------
    // Add doctor
    // -------------------------
    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
        return ResponseEntity.ok(doctorService.addDoctor(doctor));
    }

    // -------------------------
    // Update doctor
    // -------------------------
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return updatedDoctor != null ? ResponseEntity.ok(updatedDoctor) : ResponseEntity.notFound().build();
    }

    // -------------------------
    // Delete doctor
    // -------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable Long id) {
        String result = doctorService.deleteDoctor(id);
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    // -------------------------
    // Get doctor with slots + availability
    // -------------------------
    @GetMapping("/{id}/slots")
    public ResponseEntity<DoctorSlotsDTO> getDoctorWithSlots(@PathVariable Long id) {
        DoctorSlotsDTO doctorSlots = doctorService.getDoctorWithSlots(id);
        return doctorSlots != null ? ResponseEntity.ok(doctorSlots) : ResponseEntity.notFound().build();
    }
}
