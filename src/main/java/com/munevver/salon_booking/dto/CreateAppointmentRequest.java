package com.munevver.salon_booking.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateAppointmentRequest {

    private Long customerId;
    private Long serviceId;
    private Long employeeId;


    private LocalDateTime startTime;


    private Integer durationMinutes;

    private String note;
}
