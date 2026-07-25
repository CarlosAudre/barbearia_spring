package barbearia.com.barbearia.catalog;

import java.math.BigDecimal;

public record CatalogItemDTO(
        BigDecimal value,
        int duration,
        String name,
        String description,
        Boolean active
) {
}
