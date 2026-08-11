package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.workdays.WeekDay;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record AppointmentDTO(
        String clientName,
        String clientPhone,
        String clientEmail,
        LocalDate date,
        LocalTime startTime,
        WeekDay weekDay,
        List<Long> scheduledItems

) {
}
