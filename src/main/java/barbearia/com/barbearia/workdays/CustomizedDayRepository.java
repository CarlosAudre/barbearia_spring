package barbearia.com.barbearia.workdays;

import barbearia.com.barbearia.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface CustomizedDayRepository extends JpaRepository<CustomizedDay, Long> {

    Optional<CustomizedDay> findByUserAndDate(User user, LocalDate date);
}
