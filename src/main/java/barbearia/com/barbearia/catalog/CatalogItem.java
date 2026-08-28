package barbearia.com.barbearia.catalog;

import barbearia.com.barbearia.appointment.ScheduledItem;
import barbearia.com.barbearia.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "catalog_item")
public class CatalogItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal value;

    @Column(nullable = false)
    private int duration;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    private Boolean active;

    @OneToMany(mappedBy = "catalogItem")
    private List<ScheduledItem> scheduledItems;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public CatalogItem(BigDecimal value, int duration, String name, String description, Boolean active) {
        this.value = value;
        this.duration = duration;
        this.name = name;
        this.description = description;
        this.active = active;
    }
}
