package barbearia.com.barbearia.workdays;

import barbearia.com.barbearia.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkDayRepository extends JpaRepository<WorkDays, Long> {
    List<WorkDays> findAllByUser(User user);
    List<WorkDays> findAllByUserOrderByWeekDayAsc(User user);
    Optional<WorkDays> findByUserAndWeekDay(User user, WeekDay weekDay);


}
