package controller;

import java.sql.Timestamp;
import java.util.List;
import model.AppointmentTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import service.AppointmentService;

/**
 *
 * @author Paulettet Cabal
 */
@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @Autowired
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/appointmentById")
    public AppointmentTO getAppointmentById(@RequestParam int id) {
        return appointmentService.getAppointmentById(id);
    }

    @GetMapping("/allAppointments")
    public List<AppointmentTO> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @PostMapping("/createAppointment")
    public ResponseEntity<Integer> createAppointment(@RequestBody AppointmentTO appointment) {
        Integer result = appointmentService.createAppointment(appointment);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/updateAppointment")
    public AppointmentTO updateAppointment(@RequestBody AppointmentTO appointment) {
        return appointmentService.updateAppointment(appointment);
    }
    
    @GetMapping("/datesAppointments")
    public List<Timestamp> datesAppointments(@RequestParam Timestamp localDateTime){
        return appointmentService.getAppointmentsDateTime(localDateTime);
    }
}
