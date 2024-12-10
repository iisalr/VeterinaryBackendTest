package controller;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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

    @GetMapping("/adminAppointments")
    public List<AppointmentTO> getAdminAppointments(
            @RequestParam(required = false) String firstExactlyDateTime,
            @RequestParam(required = false) String secondExactlyDateTime,
            @RequestParam(required = false, defaultValue = "EMPTY") String appointmentTypeParam,
            @RequestParam(required = false, defaultValue = "EMPTY") String appointmentStatusParam,
            @RequestParam(required = false) Integer establishmentIdParam) {
        try {
            Timestamp firstTimeStamp = null;
            Timestamp secondTimeStamp = null;
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            if (firstExactlyDateTime != null && !firstExactlyDateTime.isEmpty()) {
                Date firstDate = dateFormat.parse(firstExactlyDateTime);
                firstTimeStamp = new Timestamp(firstDate.getTime());
            }

            if (secondExactlyDateTime != null && !secondExactlyDateTime.isEmpty()) {
                Date secondDate = dateFormat.parse(secondExactlyDateTime);
                secondTimeStamp = new Timestamp(secondDate.getTime());
            }

            return appointmentService.getAdminAppointments(firstTimeStamp, secondTimeStamp, appointmentTypeParam, appointmentStatusParam, establishmentIdParam);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
    }
    
    @GetMapping("/clientAppointments")
    public List<AppointmentTO> getClientAppointments(
            @RequestParam(required = false) String firstExactlyDateTime,
            @RequestParam(required = false) String secondExactlyDateTime,
            @RequestParam(required = false, defaultValue = "EMPTY") String appointmentTypeParam,
            @RequestParam(required = false) Integer establishmentIdParam,
            @RequestParam(required = true) Integer idUser) {
        try {
            Timestamp firstTimeStamp = null;
            Timestamp secondTimeStamp = null;
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            if (firstExactlyDateTime != null && !firstExactlyDateTime.isEmpty()) {
                Date firstDate = dateFormat.parse(firstExactlyDateTime);
                firstTimeStamp = new Timestamp(firstDate.getTime());
            }

            if (secondExactlyDateTime != null && !secondExactlyDateTime.isEmpty()) {
                Date secondDate = dateFormat.parse(secondExactlyDateTime);
                secondTimeStamp = new Timestamp(secondDate.getTime());
            }

            return appointmentService.getClientAppointments(firstTimeStamp, secondTimeStamp, appointmentTypeParam, establishmentIdParam, idUser);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
    }

    @PostMapping("/createAppointment")
    public AppointmentTO createAppointment(@RequestBody AppointmentTO appointment) {
        return appointmentService.createAppointment(appointment);
    }

    @PutMapping("/updateAppointment")
    public AppointmentTO updateAppointment(@RequestBody AppointmentTO appointment) {
        return appointmentService.updateAppointment(appointment);
    }

    @GetMapping("/datesAppointmentsByEstablishment")
    public List<Timestamp> datesAppointmentsByEstablishment(
            @RequestParam("localDateTime") String localDateTime,
            @RequestParam("establishmentIdParam") Integer establishmentIdParam) {

        try {
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date date = dateFormat.parse(localDateTime);
            Timestamp timestamp = new Timestamp(date.getTime());
            return appointmentService.getAppointmentsDateTimeByEstablishment(timestamp, establishmentIdParam);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
    }
    
    @GetMapping("/appointmentsByUser")
    public List<AppointmentTO> getAppointmentsByUser(@RequestParam("userIdParam") Integer userId) {
        return appointmentService.getAppointmentsByUser(userId);
    }
}
