package barbearia.com.barbearia.worktime;

import java.time.LocalTime;

public record WorkTimeDTO(
        LocalTime startTime,
        LocalTime endTime
) {
}
