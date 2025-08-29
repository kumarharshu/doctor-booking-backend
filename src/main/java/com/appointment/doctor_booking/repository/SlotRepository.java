package com.appointment.doctor_booking.repository;

import com.appointment.doctor_booking.entity.Slot;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SlotRepository extends JpaRepository<Slot, Long> {

	List<Slot> findByDoctorDoctorId(Long doctorId);

	
}
