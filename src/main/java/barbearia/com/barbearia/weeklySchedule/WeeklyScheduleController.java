package barbearia.com.barbearia.weeklySchedule;

import barbearia.com.barbearia.user.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedule")
public class WeeklyScheduleController {
    @Autowired
    WeeklyScheduleService weeklyScheduleService;

    @PutMapping("/update")
    public ResponseEntity<Void> configureWeeklySchedule(
            @RequestBody @Valid WeeklyScheduleRequestDTO dto,
            @AuthenticationPrincipal User user
    ){
        weeklyScheduleService.configureWeeklySchedule(dto, user);
        return ResponseEntity.ok().build();
    }

    @GetMapping()
    public ResponseEntity<WeeklyScheduleResponseDTO> getWeeklySchedule(
            @AuthenticationPrincipal User user
    ){
        return ResponseEntity.ok(weeklyScheduleService.getWeeklySchedule(user));
    }
}
