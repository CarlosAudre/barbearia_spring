package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.worktime.CustomizedWorkTime;
import barbearia.com.barbearia.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "appointment")
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String clientName;

    @Column(nullable = true)
    private String clientEmail;

    @Column(nullable = false)
    private String clientPhone;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(nullable = false)
    private BigDecimal totalValue;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    private User user;

    @OneToMany(mappedBy = "appointment")
    private List<ScheduledItem> scheduledItems;

    public Appointment(String clientName, String clientEmail, String clientPhone, Status status, BigDecimal totalValue, LocalDate date, LocalTime startTime, LocalTime endTime) {
        this.clientName = clientName;
        this.clientEmail = clientEmail;
        this.clientPhone = clientPhone;
        this.status = status;
        this.totalValue = totalValue;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
