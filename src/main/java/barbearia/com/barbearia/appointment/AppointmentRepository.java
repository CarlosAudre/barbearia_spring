package barbearia.com.barbearia.appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDate(LocalDate date);

    Optional<Appointment> findByDateAndStartTime(LocalDate date, LocalTime startTime);

    List<Appointment> findAllByDate(LocalDate date);
}
