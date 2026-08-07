package barbearia.com.barbearia.appointment;

import java.time.LocalTime;

public record SlotTimeDTO(
        LocalTime StartTime,
        LocalTime EndTime
) {
}
