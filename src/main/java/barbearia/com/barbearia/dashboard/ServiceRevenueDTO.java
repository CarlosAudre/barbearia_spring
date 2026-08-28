package barbearia.com.barbearia.dashboard;

import java.math.BigDecimal;

public record ServiceRevenueDTO(
        String name,
        BigDecimal value
) {
}
