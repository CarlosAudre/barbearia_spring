package barbearia.com.barbearia.appointment;

import barbearia.com.barbearia.workdays.WeekDay;
import barbearia.com.barbearia.worktime.WorkTime;
import barbearia.com.barbearia.worktime.WorkTimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public List<AvailableSlotTimeDTO> getAvailableSlots(LocalDate date){
        WeekDay weekDay = WeekDay.valueOf(date.getDayOfWeek().name());
        List<WorkTime> workTimes = workTimeRepository.findAllByWeekDay(weekDay);
        List<SlotTimeDTO> slotTimeDTOS = generateSlots(workTimes);

        List<Appointment> appointments = appointmentRepository.findByDate(date);

        return slotTimeDTOS.stream()
                .filter(st -> appointments.stream()
                        .noneMatch(app -> st.StartTime().equals(app.getStartTime())
                        )).toList().stream()
                .map(slotTimeDTO -> new AvailableSlotTimeDTO(
                        slotTimeDTO.StartTime(),
                        slotTimeDTO.EndTime(),
                        getPeriod(slotTimeDTO.StartTime())
                )).toList();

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
