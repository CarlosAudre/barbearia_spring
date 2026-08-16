package barbearia.com.barbearia.appointment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/adm/appointment")
public class AdmAppointmentController {
    @Autowired
    AppointmentService appointmentService;

    @GetMapping("/{date}")
    public ResponseEntity<List<GetAppointmentDTO>> getAllAppointmentsOfDay(
            @PathVariable("date") LocalDate date
            ){
        return ResponseEntity.ok(appointmentService.getAllAppointmentsOfDay(date));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Void> completeAppointment(@PathVariable Long id) {
        appointmentService.completeAppointment(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.ok().build();
    }
}
