package barbearia.com.barbearia.appointment;

import java.math.BigDecimal;

public record ScheduleItemDTO(
        Long id,
        String name,
        Integer duration,
        BigDecimal price
) {
}
