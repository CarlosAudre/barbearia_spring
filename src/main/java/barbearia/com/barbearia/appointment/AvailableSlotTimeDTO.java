package barbearia.com.barbearia.appointment;

import java.time.LocalTime;

public record AvailableSlotTimeDTO(
        LocalTime startTime,
        LocalTime endTime,
        String period
) {}