package barbearia.com.barbearia.appointment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/appointment")
public class AppointmentController {
    @Autowired
    AppointmentService appointmentService;

    @GetMapping("/{date}")
    public ResponseEntity<List<AvailableSlotTimeDTO>> getAvailableSlots(
            @PathVariable("date") LocalDate date
    ){
        return ResponseEntity.ok(appointmentService.getAvailableSlots(date));
    }
}
