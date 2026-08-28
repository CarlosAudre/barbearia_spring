package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.dashboard.DailyRevenueDTO;
import barbearia.com.barbearia.dashboard.ServiceCountDTO;
import barbearia.com.barbearia.dashboard.ServiceRevenueDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ScheduleItemRepository extends JpaRepository<ScheduledItem, Long> {
    @Query("""
    SELECT SUM(si.serviceValue) FROM ScheduledItem si
    JOIN si.appointment a
    WHERE a.date >= :startDate
    AND a.date < :endDate
""")
    BigDecimal findTotalByMonth(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("""
    SELECT COUNT(si) FROM ScheduledItem si
    JOIN si.appointment a
    WHERE a.status = :status
    AND a.date >= :startDate
    AND a.date < :endDate
""")
    Long completedServicesCount(
            @Param("status") Status status,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("""
    SELECT a.date, SUM(si.serviceValue)
    FROM ScheduledItem si
    JOIN si.appointment a
    WHERE a.date >= :startDate
    AND a.date < :endDate
    GROUP BY a.date
    ORDER BY a.date
""")
    List<Object[]> findDailyRevenue(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("""
    SELECT new barbearia.com.barbearia.dashboard.ServiceCountDTO(
        si.serviceName,
        COUNT(si)
    )
    FROM ScheduledItem si
    JOIN si.appointment a
    WHERE a.status = :status
    AND a.date >= :startDate
    AND a.date < :endDate
    GROUP BY si.serviceName
    ORDER BY COUNT(si) DESC
""")
    List<ServiceCountDTO> mostPerformedServices(
            @Param("status") Status status,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("""
    SELECT new barbearia.com.barbearia.dashboard.ServiceRevenueDTO(
        si.serviceName,
        SUM(si.serviceValue)
    )
    FROM ScheduledItem si
    JOIN si.appointment a
    WHERE a.status = :status
    AND a.date >= :startDate
    AND a.date < :endDate
    GROUP BY si.serviceName
""")
    List<ServiceRevenueDTO> revenueByService(
            @Param("status") Status status,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

}
