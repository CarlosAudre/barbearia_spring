package barbearia.com.barbearia.worktime;

import barbearia.com.barbearia.workdays.WeekDay;
import barbearia.com.barbearia.workdays.WorkDays;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface WorkTimeRepository extends JpaRepository<WorkTime, Long> {
    @Modifying
    @Query("DELETE FROM WorkTime wt WHERE wt.workDays IN :days")
    void deleteByWorkDays(@Param("days") List<WorkDays> days);

    @Query("""
    SELECT wt
    FROM WorkTime wt
    JOIN wt.workDays wd
    WHERE wd.weekDay = :weekDay
""")
    List<WorkTime> findAllByWeekDay(@Param("weekDay") WeekDay weekDay);
}
