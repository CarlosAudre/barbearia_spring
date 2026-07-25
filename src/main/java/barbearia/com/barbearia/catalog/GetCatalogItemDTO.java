package barbearia.com.barbearia.catalog;

import java.math.BigDecimal;

public record GetCatalogItemDTO(
        Long id,
        BigDecimal value,
        int duration,
        String name,
        String description,
        Boolean active
) {
}
