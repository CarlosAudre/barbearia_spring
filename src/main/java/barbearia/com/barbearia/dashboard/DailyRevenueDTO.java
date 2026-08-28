package barbearia.com.barbearia.dashboard;

import java.math.BigDecimal;

public record DailyRevenueDTO(
        Integer day,
        BigDecimal value
) {
}
