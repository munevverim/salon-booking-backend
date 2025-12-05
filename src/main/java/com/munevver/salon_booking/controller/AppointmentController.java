package com.munevver.salon_booking.controller;

import com.munevver.salon_booking.dto.CreateAppointmentRequest;
import com.munevver.salon_booking.dto.UpdateAppointmentStatusRequest;
import com.munevver.salon_booking.model.*;
import com.munevver.salon_booking.repository.AppointmentRepository;
import com.munevver.salon_booking.repository.CustomerRepository;
import com.munevver.salon_booking.repository.EmployeeRepository;
import com.munevver.salon_booking.repository.ServiceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final ServiceRepository serviceRepository;

    public AppointmentController(AppointmentRepository appointmentRepository,
                                 CustomerRepository customerRepository,
                                 EmployeeRepository employeeRepository,
                                 ServiceRepository serviceRepository) {
        this.appointmentRepository = appointmentRepository;
        this.customerRepository = customerRepository;
        this.employeeRepository = employeeRepository;
        this.serviceRepository = serviceRepository;
    }


    @PostMapping
    public ResponseEntity<?> createAppointment(@RequestBody CreateAppointmentRequest request) {


        if (request.getStartTime() == null) {
            return ResponseEntity.badRequest().body("startTime alanı boş olamaz.");
        }


        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElse(null);
        if (customer == null) {
            return ResponseEntity.badRequest().body("Geçersiz customerId.");
        }


        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElse(null);
        if (employee == null || !employee.getActive()) {
            return ResponseEntity.badRequest().body("Geçersiz veya pasif employeeId.");
        }


        ServiceEntity service = serviceRepository.findById(request.getServiceId())
                .orElse(null);
        if (service == null || !service.isActive()) {
            return ResponseEntity.badRequest().body("Geçersiz veya pasif serviceId.");
        }


        Integer durationMinutes = request.getDurationMinutes() != null
                ? request.getDurationMinutes()
                : service.getDurationMinutes();

        LocalDateTime startTime = request.getStartTime();
        LocalDateTime endTime = startTime.plusMinutes(durationMinutes);


        LocalDate date = startTime.toLocalDate();
        LocalDateTime dayStart = date.atStartOfDay();
        LocalDateTime dayEnd = dayStart.plusDays(1);

        List<Appointment> sameDayAppointments =
                appointmentRepository.findByEmployeeIdAndStartTimeBetween(
                        employee.getId(), dayStart, dayEnd
                );

        boolean hasConflict = sameDayAppointments.stream().anyMatch(a -> {
            LocalDateTime existingStart = a.getStartTime();
            LocalDateTime existingEnd = existingStart.plusMinutes(a.getDurationMinutes());

            return existingStart.isBefore(endTime) && existingEnd.isAfter(startTime);
        });

        if (hasConflict) {
            return ResponseEntity
                    .badRequest()
                    .body("Seçtiğiniz saat aralığında bu çalışan için zaten randevu bulunmaktadır.");
        }


        Appointment appointment = Appointment.builder()
                .customer(customer)
                .employee(employee)
                .service(service)
                .startTime(startTime)
                .durationMinutes(durationMinutes)
                .note(request.getNote())
                .status(AppointmentStatus.PENDING)
                .build();

        Appointment saved = appointmentRepository.save(appointment);
        return ResponseEntity.ok(saved);
    }


    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id) {
        return appointmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping("/customer/{customerId}")
    public List<Appointment> getByCustomer(@PathVariable Long customerId) {
        return appointmentRepository.findByCustomerId(customerId);
    }


    @GetMapping("/employee/{employeeId}")
    public List<Appointment> getByEmployee(@PathVariable Long employeeId) {

        return appointmentRepository.findByEmployeeIdAndStartTimeBetween(
                employeeId,
                LocalDate.now().atStartOfDay(),
                LocalDate.now().plusDays(1).atStartOfDay()
        );
    }


    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestBody UpdateAppointmentStatusRequest request) {

        return appointmentRepository.findById(id)
                .map(appointment -> {
                    if (request.getStatus() == null) {
                        return ResponseEntity.badRequest().body("status alanı boş olamaz.");
                    }
                    appointment.setStatus(request.getStatus());
                    Appointment updated = appointmentRepository.save(appointment);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping("/{id}/cancel")
    public ResponseEntity<?> cancel(@PathVariable Long id) {
        return appointmentRepository.findById(id)
                .map(appointment -> {
                    appointment.setStatus(AppointmentStatus.CANCELLED);
                    Appointment updated = appointmentRepository.save(appointment);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
