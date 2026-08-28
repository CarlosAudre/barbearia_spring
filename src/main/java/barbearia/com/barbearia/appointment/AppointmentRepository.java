package barbearia.com.barbearia.appointment;
import barbearia.com.barbearia.dashboard.AppointmentStatusCountDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDate(LocalDate date);

    List<Appointment> findAllByDate(LocalDate date);

    @Query("""
    SELECT COUNT(a) FROM Appointment a
    WHERE a.date >= :startDate
    AND a.date < :endDate
""")
    Long countByMonth(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("""
    SELECT new barbearia.com.barbearia.dashboard.AppointmentStatusCountDTO(
        a.status,
        COUNT(a)
    )
    FROM Appointment a
    WHERE a.date >= :startDate
    AND a.date < :endDate
    GROUP BY a.status
""")
    List<AppointmentStatusCountDTO> countAppointmentsByStatus(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}

