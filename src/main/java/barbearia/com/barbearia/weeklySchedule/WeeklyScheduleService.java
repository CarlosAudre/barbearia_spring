package barbearia.com.barbearia.weeklySchedule;

import barbearia.com.barbearia.user.User;
import barbearia.com.barbearia.workdays.WorkDayDTO;
import barbearia.com.barbearia.workdays.WorkDayRepository;
import barbearia.com.barbearia.workdays.WorkDays;
import barbearia.com.barbearia.worktime.WorkTime;
import barbearia.com.barbearia.worktime.WorkTimeDTO;
import barbearia.com.barbearia.worktime.WorkTimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class WeeklyScheduleService {
    @Autowired
    WorkDayRepository workDayRepository;

    @Autowired
    WorkTimeRepository workTimeRepository;



    @Transactional
    public void configureWeeklySchedule(WeeklyScheduleRequestDTO dto, User user){   
        List<WorkDays> existingDays = workDayRepository.findAllByUser(user);

        if (!existingDays.isEmpty()) {
            workTimeRepository.deleteByWorkDays(existingDays);
        }

        dto.workDays().forEach(dayDTO -> {

            WorkDays workDay = workDayRepository
                    .findByUserAndWeekDay(user, dayDTO.weekDay())
                    .orElseGet(() ->
                            new WorkDays(
                                    dayDTO.weekDay(),
                                    dayDTO.active(),
                                    user
                            )
                    );

            workDay.setActive(dayDTO.active());

            WorkDays savedDay = workDayRepository.save(workDay);


            dayDTO.workTimes().forEach(timeDTO -> {

                WorkTime workTime = new WorkTime(
                        timeDTO.startTime(),
                        timeDTO.endTime(),
                        savedDay
                );

                workTimeRepository.save(workTime);
            });
        });
    }

    public WeeklyScheduleResponseDTO getWeeklySchedule(User user){
        List<WorkDays> workDays = workDayRepository.findAllByUserOrderByWeekDayAsc( user);
        return new WeeklyScheduleResponseDTO(
                workDays.stream().map(wk -> new WorkDayDTO(
                        wk.getWeekDay(),
                        wk.getActive(),
                        wk.getWorkTimes()
                                .stream().map(wt -> new WorkTimeDTO(
                                        wt.getStartTime(),
                                        wt.getEndTime()
                                )).toList()
                )).toList()
        );
    }

}
