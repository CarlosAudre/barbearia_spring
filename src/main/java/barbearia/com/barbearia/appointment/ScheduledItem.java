package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.catalog.CatalogItem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ScheduledItem")
public class ScheduledItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;

    private BigDecimal serviceValue;

    @ManyToOne
    @JoinColumn(name = "service_fk", nullable = false)
    private CatalogItem catalog;

    @ManyToOne
    @JoinColumn(name = "appointment_fk", nullable = false)
    private Appointment appointment;
}
