package barbearia.com.barbearia.customSchedule;


import barbearia.com.barbearia.user.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/customized-schedule")
public class CustomizedScheduleController {
    @Autowired
    CustomizedScheduleService customizedScheduleService;

    @PutMapping("/update")
    public ResponseEntity<Void> updateCustomizedDay(@RequestBody @Valid CustomizedDayRequestDTO dto,
                                                    @AuthenticationPrincipal User user){
        customizedScheduleService.configureCustomizedDay(dto, user);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{date}")
    public ResponseEntity<CustomizedDayResponseDTO> getCustomizedDay(
            @PathVariable("date") LocalDate date,
            @AuthenticationPrincipal User user
    ){

        CustomizedDayResponseDTO response =
                customizedScheduleService.getCustomizedDay(date, user);

        if(response == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{year}/{month}")
    public ResponseEntity<List<CustomizedDayResponseDTO>> getCustomizedDays(
            @PathVariable("year") int year,
            @PathVariable("month") int month,
            @AuthenticationPrincipal User user
    ){
        return ResponseEntity.ok(
                customizedScheduleService.getCustomizedDays(year, month, user)
        );
    }
}
