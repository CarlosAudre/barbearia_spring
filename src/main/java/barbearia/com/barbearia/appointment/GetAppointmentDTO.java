package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.workdays.WeekDay;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record GetAppointmentDTO(
        Long id,
        String clientName,
        String clientPhone,
        String clientEmail,
        LocalDate date,
        LocalTime startTime,
        BigDecimal totalValue,
        WeekDay weekDay,
        Status status,
        int totalTime,
        List<ScheduleItemDTO> scheduledItems
) {
}
