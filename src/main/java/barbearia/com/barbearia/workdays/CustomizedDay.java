package barbearia.com.barbearia.workdays;
import barbearia.com.barbearia.user.User;
import barbearia.com.barbearia.worktime.CustomizedWorkTime;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "customized_day")
public class CustomizedDay {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Boolean active;

    private LocalDate date;


    @OneToMany(
            mappedBy = "customizedDay",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<CustomizedWorkTime> workTimes = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
