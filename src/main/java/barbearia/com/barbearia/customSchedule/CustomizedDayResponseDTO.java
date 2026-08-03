package barbearia.com.barbearia.customSchedule;

import barbearia.com.barbearia.worktime.WorkTimeDTO;

import java.time.LocalDate;
import java.util.List;

public record CustomizedDayResponseDTO(
        LocalDate date,
        Boolean active,
        List<WorkTimeDTO> workTimes
) {
}
