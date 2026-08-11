package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.catalog.CatalogItem;
import barbearia.com.barbearia.catalog.CatalogItemRepository;
import barbearia.com.barbearia.workdays.WeekDay;
import barbearia.com.barbearia.worktime.WorkTime;
import barbearia.com.barbearia.worktime.WorkTimeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    AppointmentRepository appointmentRepository;
    @Autowired
    WorkTimeRepository workTimeRepository;
    @Autowired
    ScheduleItemRepository scheduleItemRepository;
    @Autowired
    CatalogItemRepository catalogItemRepository;

    @Transactional
    public AppointmentDTO createAppointment(LocalDate date, AppointmentDTO dto) {

        List<CatalogItem> catalogItems =
                catalogItemRepository.findAllById(dto.scheduledItems());

        BigDecimal totalValue = catalogItems.stream()
                .map(CatalogItem::getValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int appointmentTime = catalogItems.stream()
                .mapToInt(CatalogItem::getDuration)
                .sum();

        Appointment appointment = new Appointment(
                dto.clientName(),
                dto.clientEmail(),
                dto.clientPhone(),
                Status.SCHEDULED,
                totalValue,
                date,
                dto.startTime(),
                dto.startTime().plusMinutes(appointmentTime)
        );

        appointmentRepository.save(appointment);

        for (CatalogItem catalogItem : catalogItems) {

            ScheduledItem scheduledItem = new ScheduledItem(
                    catalogItem.getName(),
                    catalogItem.getValue(),
                    catalogItem,
                    appointment
            );

            scheduleItemRepository.save(scheduledItem);
        }

        return dto;
    }

    public List<AvailableSlotTimeDTO> getAvailableSlots(LocalDate date, int duration) {

        WeekDay weekDay = WeekDay.valueOf(date.getDayOfWeek().name());

        List<WorkTime> workTimes = workTimeRepository.findAllByWeekDay(weekDay);

        List<SlotTimeDTO> slotTimeDTOS = generateSlots(workTimes);

        List<Appointment> appointments = appointmentRepository.findByDate(date);

        return slotTimeDTOS.stream()
                .filter(st -> appointments.stream()
                        .noneMatch(app -> {
                            LocalTime newStart = st.StartTime();
                            LocalTime newEnd = newStart.plusMinutes(duration);

                            return newStart.isBefore(app.getEndTime())
                                    && newEnd.isAfter(app.getStartTime());
                        }))
                .map(slotTimeDTO -> new AvailableSlotTimeDTO(
                        slotTimeDTO.StartTime(),
                        slotTimeDTO.EndTime(),
                        getPeriod(slotTimeDTO.StartTime())
                ))
                .toList();
    }

    private String getPeriod(LocalTime time) {

        if (!time.isAfter(LocalTime.of(12, 0))) {
            return "MORNING";
        }

        if (!time.isAfter(LocalTime.of(18, 0))) {
            return "AFTERNOON";
        }

        return "NIGHT";
    }

    private List<SlotTimeDTO> generateSlots(List<WorkTime> workTimes){
        List<SlotTimeDTO> slotTimeDTOS = new ArrayList<>();

        for (WorkTime workTime : workTimes){
            LocalTime current = workTime.getStartTime();
            LocalTime end = workTime.getEndTime();

            while(!current.plusMinutes(50).isAfter(end)){
                LocalTime slotEnd = current.plusMinutes(50);
                SlotTimeDTO slotTimeDTO = new SlotTimeDTO(
                        current, slotEnd
                );
                slotTimeDTOS.add(slotTimeDTO);
                current = slotEnd;
            }
        }
        return slotTimeDTOS;
    }
}
