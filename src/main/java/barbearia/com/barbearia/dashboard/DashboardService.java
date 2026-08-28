package barbearia.com.barbearia.dashboard;

import barbearia.com.barbearia.appointment.AppointmentRepository;
import barbearia.com.barbearia.appointment.ScheduleItemRepository;
import barbearia.com.barbearia.appointment.Status;
import barbearia.com.barbearia.catalog.CatalogItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    @Autowired
    CatalogItemRepository catalogItemRepository;
    @Autowired
    ScheduleItemRepository scheduleItemRepository;
    @Autowired
    AppointmentRepository appointmentRepository;

    public MonthlyResumeDTO getMonthlyResume(LocalDate date){
        LocalDate startDate = date.withDayOfMonth(1);
        LocalDate endDate = startDate.plusMonths(1);

        BigDecimal revenue = Optional.ofNullable(
                scheduleItemRepository.findTotalByMonth(startDate, endDate)
        ).orElse(BigDecimal.ZERO);

        Long appointmentCount = appointmentRepository.countByMonth(startDate, endDate);

        Integer totalWorkTime = Optional.ofNullable(
                catalogItemRepository.totalMonthlyWorkTime(startDate, endDate)
        ).orElse(0);

        Long completedServicesCount = scheduleItemRepository.completedServicesCount(Status.COMPLETED, startDate, endDate);

        List<Object[]> results = scheduleItemRepository
                .findDailyRevenue(startDate, endDate);

        Map<Integer, BigDecimal> revenueByDay = results.stream()
                .collect(Collectors.toMap(
                        result -> ((LocalDate) result[0]).getDayOfMonth(),
                        result -> (BigDecimal) result[1]
                ));

        List<DailyRevenueDTO> dailyRevenueDTOList = startDate
                .datesUntil(endDate)
                .map(date1 -> new DailyRevenueDTO(
                        date1.getDayOfMonth(),
                        revenueByDay.getOrDefault(date1.getDayOfMonth(), BigDecimal.ZERO)
                ))
                .toList();


        return new MonthlyResumeDTO(
                revenue,
                appointmentCount,
                totalWorkTime,
                completedServicesCount,
                dailyRevenueDTOList,
                scheduleItemRepository.mostPerformedServices(Status.COMPLETED, startDate, endDate),
                appointmentRepository.countAppointmentsByStatus(startDate, endDate),
                scheduleItemRepository.revenueByService(Status.COMPLETED, startDate, endDate)
        );
    }
}
