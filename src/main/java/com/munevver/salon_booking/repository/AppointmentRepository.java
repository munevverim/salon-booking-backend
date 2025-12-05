package com.munevver.salon_booking.repository;

import com.munevver.salon_booking.model.Appointment;
import com.munevver.salon_booking.model.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {


    List<Appointment> findByEmployeeIdAndStartTimeBetween(
            Long employeeId,
            LocalDateTime start,
            LocalDateTime end
    );


    List<Appointment> findByStatus(AppointmentStatus status);


    List<Appointment> findByCustomerId(Long customerId);
}
