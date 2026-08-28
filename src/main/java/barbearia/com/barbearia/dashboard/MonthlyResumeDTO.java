package barbearia.com.barbearia.dashboard;

import java.math.BigDecimal;
import java.util.List;

public record MonthlyResumeDTO(
        BigDecimal revenue,
        Long appointmentCount,
        Integer totalWorkTime,
        Long completedServicesCount,
        List<DailyRevenueDTO> dailyRevenueDTOList,
        List<ServiceCountDTO> mostPerformedServices,
        List<AppointmentStatusCountDTO> appointmentStatusCountDTOS,
        List<ServiceRevenueDTO> revenueByService
) {
}
