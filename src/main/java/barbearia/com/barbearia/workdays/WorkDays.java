package barbearia.com.barbearia.workdays;

import barbearia.com.barbearia.user.User;
import barbearia.com.barbearia.worktime.WorkTime;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "work_days")
public class WorkDays {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private WeekDay weekDay;

    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @OneToMany(
            mappedBy = "workDays",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<WorkTime> workTimes;


    public WorkDays(WeekDay weekDay, Boolean active, User user) {
        this.weekDay = weekDay;
        this.active = active;
        this.user = user;
    }
}
