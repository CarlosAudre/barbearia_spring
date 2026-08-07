package barbearia.com.barbearia.customSchedule;

import barbearia.com.barbearia.user.User;
import barbearia.com.barbearia.workdays.CustomizedDay;
import barbearia.com.barbearia.workdays.CustomizedDayRepository;
import barbearia.com.barbearia.worktime.CustomizedWorkTime;
import barbearia.com.barbearia.worktime.WorkTimeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class CustomizedScheduleService {
    @Autowired
    CustomizedDayRepository customizedDayRepository;

    @Transactional
    public void configureCustomizedDay(CustomizedDayRequestDTO dto, User user){

        CustomizedDay customizedDay = customizedDayRepository.findByUserAndDate(user, dto.date())
                .orElseGet(() -> {
                    CustomizedDay newDay = new CustomizedDay();
                    newDay.setDate(dto.date());
                    newDay.setUser(user);
                    return newDay;
                });

        customizedDay.setActive(dto.active());

        customizedDay.getWorkTimes().clear();

        dto.workTimes().forEach(timeDTO -> {

            CustomizedWorkTime workTime = new CustomizedWorkTime();

            workTime.setStartTime(timeDTO.startTime());
            workTime.setEndTime(timeDTO.endTime());
            workTime.setCustomizedDay(customizedDay);

            customizedDay.getWorkTimes().add(workTime);
        });


        customizedDayRepository.save(customizedDay);
    }

    public CustomizedDayResponseDTO getCustomizedDay(LocalDate date, User user){
        CustomizedDay customizedDay = customizedDayRepository.findByUserAndDate(user, date)
                .orElse(null);

        if(customizedDay == null){
            return null;
        }
        return new CustomizedDayResponseDTO(
                customizedDay.getDate(),
                customizedDay.getActive(),
                customizedDay.getWorkTimes().stream()
                        .map(wt -> new WorkTimeDTO(
                                wt.getStartTime(),
                                wt.getEndTime()
                        )).toList()
        );
    }

    public List<CustomizedDayResponseDTO> getCustomizedDays(int year, int month, User user){
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = LocalDate.of(year, month, start.lengthOfMonth());

        return customizedDayRepository.findByUserAndDateBetween(user, start, end).stream()
                .map(day -> new CustomizedDayResponseDTO(
                        day.getDate(),
                        day.getActive(),
                        day.getWorkTimes().stream()
                                .map(wt -> new WorkTimeDTO(
                                        wt.getStartTime(),
                                        wt.getEndTime()
                                )).toList()
                )).toList();
    }
}
