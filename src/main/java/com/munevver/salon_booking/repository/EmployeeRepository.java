package com.munevver.salon_booking.repository;

import com.munevver.salon_booking.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee , Long> {
    List<Employee> findByActiveTrue();
}
