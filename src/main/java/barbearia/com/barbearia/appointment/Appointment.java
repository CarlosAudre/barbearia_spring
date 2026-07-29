package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.worktime.CustomizedWorkTime;
import barbearia.com.barbearia.user.User;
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

   @ManyToOne
   @JoinColumn(name = "daily_work_time_id")
   private CustomizedWorkTime customWorkTime;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    private User user;
}
