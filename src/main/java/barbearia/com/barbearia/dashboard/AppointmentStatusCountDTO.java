package barbearia.com.barbearia.dashboard;

import barbearia.com.barbearia.appointment.Status;

public record AppointmentStatusCountDTO(
        Status status,
        Long count
) {}