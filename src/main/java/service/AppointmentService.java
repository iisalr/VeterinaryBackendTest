package service;

import java.sql.Timestamp;
import java.util.List;
import model.AppointmentTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataAccessException;

@Service
public class AppointmentService {

    /**
     *
     * @author Paulettet Cabal
     */
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AppointmentService(JdbcTemplate jdbcTemplate, UserService userService) {
        this.jdbcTemplate = jdbcTemplate;

    }

    // Obtener una cita por ID
    public AppointmentTO getAppointmentById(int idParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        String sql = "SELECT * FROM appointment_table WHERE id_appointment = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{idParam}, (rs, rowNum) -> new AppointmentTO(
                    rs.getInt("id_appointment"),
                    userService.getUserById(rs.getInt("user_appointment")), // Se usa userService inyectado
                    detailService.getDetailByCode(rs.getString("pet_appointment")),
                    rs.getTimestamp("date_appointment"),
                    detailService.getDetailByCode(rs.getString("type_appointment")),
                    detailService.getDetailByCode(rs.getString("status_appointment")),
                    rs.getString("vaccine_information_appointment")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        }
    }

    // Obtener todas las citas
    public List<AppointmentTO> getAllAppointments() {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        String sql = "SELECT * FROM appointment_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new AppointmentTO(
                    rs.getInt("id_appointment"),
                    userService.getUserById(rs.getInt("user_appointment")),
                    detailService.getDetailByCode(rs.getString("pet_appointment")),
                    rs.getTimestamp("date_appointment"),
                    detailService.getDetailByCode(rs.getString("type_appointment")),
                    detailService.getDetailByCode(rs.getString("status_appointment")),
                    rs.getString("vaccine_information_appointment")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public AppointmentTO createAppointment(AppointmentTO appointment) {
        UserService userService = new UserService(jdbcTemplate, null);
        String sql = "INSERT INTO appointment_table (user_appointment, pet_appointment, date_appointment, type_appointment, status_appointment, vaccine_information_appointment) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    appointment.getUserAppointment().getIdUser(),
                    appointment.getPetAppointment().getCodeDetail(),
                    appointment.getDateAppointment(),
                    appointment.getTypeAppointment().getCodeDetail(),
                    appointment.getStatusAppointment().getCodeDetail(),
                    appointment.getVaccineInformationAppointment()
            );
            if (rowsAffected > 0) {
                String getIdSql = "SELECT LAST_INSERT_ID()";
                int newAppointmentId = jdbcTemplate.queryForObject(getIdSql, Integer.class);
                String selectSql = "SELECT * FROM appointment_table WHERE id_appointment = ?";
                DetailService detailService = new DetailService(jdbcTemplate);
                return jdbcTemplate.queryForObject(selectSql, new Object[]{newAppointmentId}, (rs, rowNum) -> new AppointmentTO(
                        rs.getInt("id_appointment"),
                        userService.getUserById(rs.getInt("user_appointment")),
                        detailService.getDetailByCode(rs.getString("pet_appointment")),
                        rs.getTimestamp("date_appointment"),
                        detailService.getDetailByCode(rs.getString("type_appointment")),
                        detailService.getDetailByCode(rs.getString("status_appointment")),
                        rs.getString("vaccine_information_appointment")
                ));
            }
            return null;
        } catch (DataAccessException e) {
            System.err.println("Error al crear la cita: " + e.getMessage());
            throw new RuntimeException("Error al crear la cita", e);
        }
    }

    public AppointmentTO updateAppointment(AppointmentTO appointment) {
        if (appointment == null || appointment.getIdAppointment() <= 0) {
            throw new IllegalArgumentException("Cita invÃ¡lida o ID faltante");
        }

        String sql = "UPDATE appointment_table SET user_appointment = ?, pet_appointment = ?, date_appointment = ?, type_appointment = ?, status_appointment = ?, vaccine_information_appointment = ? WHERE id_appointment = ?";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    appointment.getUserAppointment().getIdUser(),
                    appointment.getPetAppointment().getCodeDetail(),
                    appointment.getDateAppointment(),
                    appointment.getTypeAppointment().getCodeDetail(),
                    appointment.getStatusAppointment().getCodeDetail(),
                    appointment.getVaccineInformationAppointment(),
                    appointment.getIdAppointment()
            );
            return rowsAffected > 0 ? this.getAppointmentById(appointment.getIdAppointment()) : null;
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar la cita: " + e.getMessage());
            throw new RuntimeException("Error al actualizar la cita", e);
        }
    }

    public List<Timestamp> getAppointmentsDateTime(Timestamp localDateTime) {
        String sql = "SELECT date_appointment FROM appointment_table "
                + "WHERE date_appointment > ? "
                + "AND status_appointment != 'CANCELLED_APPOINTMENT' "
                + "ORDER BY date_appointment";

        try {
            return jdbcTemplate.query(sql,
                    new Object[]{localDateTime},
                    (rs, rowNum) -> rs.getTimestamp("date_appointment")
            );
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
}
