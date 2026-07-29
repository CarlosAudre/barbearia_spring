package barbearia.com.barbearia.worktime;

import barbearia.com.barbearia.weeklySchedule.WeeklyScheduleRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WorkTimeService {
    @Autowired
    WorkTimeRepository workTimeRepository;

}
