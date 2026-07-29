package barbearia.com.barbearia.workdays;

import barbearia.com.barbearia.worktime.WorkTimeDTO;

import java.util.List;

public record WorkDayDTO(
        WeekDay weekDay,
        Boolean active,
        List<WorkTimeDTO> workTimes
) {
}
