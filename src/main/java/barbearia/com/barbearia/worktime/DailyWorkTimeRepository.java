package barbearia.com.barbearia.worktime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DailyWorkTimeRepository extends JpaRepository<CustomizedWorkTime, Long> {
}
