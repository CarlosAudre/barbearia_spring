package barbearia.com.barbearia.worktime;

import barbearia.com.barbearia.workdays.WorkDays;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkTimeRepository extends JpaRepository<WorkTime, Long> {
    @Modifying
    @Query("DELETE FROM WorkTime wt WHERE wt.workDays IN :days")
    void deleteByWorkDays(@Param("days") List<WorkDays> days);
}
