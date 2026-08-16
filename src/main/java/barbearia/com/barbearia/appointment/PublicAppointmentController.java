package barbearia.com.barbearia.appointment;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/appointment")
public class PublicAppointmentController {
    @Autowired
    AppointmentService appointmentService;


    @PostMapping("/create/{date}") //Used to create an appointment by a client
    public ResponseEntity<AppointmentDTO> createAppointment(
            @PathVariable("date") LocalDate date,
            @RequestBody @Valid AppointmentDTO dto
    ){
        return ResponseEntity.ok(appointmentService.createAppointment(date, dto));
    }

    @GetMapping("/{date}") //Used to get available slots of time (ex: 09:00, 09:50 ...)
    public ResponseEntity<List<AvailableSlotTimeDTO>> getAvailableSlots(
            @PathVariable("date") LocalDate date,
            @RequestParam("duration") int duration
    ) {
        return ResponseEntity.ok(
                appointmentService.getAvailableSlots(date, duration)
        );
    }
}
