package com.munevver.salon_booking.dto;

import com.munevver.salon_booking.model.AppointmentStatus;
import lombok.Data;

@Data
public class UpdateAppointmentStatusRequest {

    private AppointmentStatus status;
}
