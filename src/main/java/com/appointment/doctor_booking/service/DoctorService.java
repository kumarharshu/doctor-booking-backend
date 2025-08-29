package com.appointment.doctor_booking.service;

import com.appointment.doctor_booking.dto.DoctorSlotsDTO;
import com.appointment.doctor_booking.dto.SlotDTO;
import com.appointment.doctor_booking.entity.Doctor;
import com.appointment.doctor_booking.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    // Existing methods
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor existing = doctorRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(doctor.getName());
            existing.setSpecialization(doctor.getSpecialization());
            return doctorRepository.save(existing);
        }
        return null;
    }

    public String deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
        return "Doctor removed with id " + id;
    }

    //  New method: get doctor with slots + availability
    public DoctorSlotsDTO getDoctorWithSlots(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        if (doctor == null) return null;

        List<SlotDTO> slotDTOs = doctor.getSlots().stream().map(slot -> {
            String status = (slot.getAppointment() != null) ? "Booked" : "Available";
            return new SlotDTO(slot.getSlotId(), slot.getTime(), status);
        }).collect(Collectors.toList());

        return new DoctorSlotsDTO(doctor.getDoctorId(), doctor.getName(), doctor.getSpecialization(), slotDTOs);
    }
}
