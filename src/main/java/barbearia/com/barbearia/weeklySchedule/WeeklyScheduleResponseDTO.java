package barbearia.com.barbearia.weeklySchedule;

import barbearia.com.barbearia.workdays.WorkDayDTO;

import java.util.List;

public record WeeklyScheduleResponseDTO(
        List<WorkDayDTO> workDays
) {
}
