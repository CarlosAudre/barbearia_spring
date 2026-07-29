package barbearia.com.barbearia.worktime;

import barbearia.com.barbearia.user.User;
import barbearia.com.barbearia.workdays.WorkDays;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "work_time", uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_workday_time",
                columnNames = {"work_days_id", "start_time", "end_time"}
        )
})
public class WorkTime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @JsonFormat(pattern = "HH:mm")
    private LocalTime startTime;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime endTime;

    private Boolean active = true;

    @ManyToOne
    @JoinColumn(name = "work_days_id")
    private WorkDays workDays;


    public WorkTime(LocalTime startTime, LocalTime endTime, WorkDays workDays) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.workDays = workDays;
    }
}
