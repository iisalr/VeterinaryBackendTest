package service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.AppointmentTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataAccessException;

/**
 *
 * @author Paulettet Cabal
 */
@Service
public class AppointmentService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AppointmentService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

    }

    public AppointmentTO getAppointmentById(int idParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        EstablishmentService establishmentService = new EstablishmentService(jdbcTemplate);
        String sql = "SELECT * FROM appointment_table WHERE id_appointment = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{idParam}, (rs, rowNum) -> new AppointmentTO(
                    rs.getInt("id_appointment"),
                    userService.getUserById(rs.getInt("user_appointment")), // Se usa userService inyectado
                    detailService.getDetailByCode(rs.getString("pet_appointment")),
                    rs.getTimestamp("date_appointment"),
                    detailService.getDetailByCode(rs.getString("type_appointment")),
                    detailService.getDetailByCode(rs.getString("status_appointment")),
                    rs.getString("vaccine_information_appointment"),
                    establishmentService.getEstablishmentById(rs.getInt("establishment_appointment"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        }
    }

    public List<AppointmentTO> getAllAppointments() {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        EstablishmentService establishmentService = new EstablishmentService(jdbcTemplate);
        String sql = "SELECT * FROM appointment_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new AppointmentTO(
                    rs.getInt("id_appointment"),
                    userService.getUserById(rs.getInt("user_appointment")),
                    detailService.getDetailByCode(rs.getString("pet_appointment")),
                    rs.getTimestamp("date_appointment"),
                    detailService.getDetailByCode(rs.getString("type_appointment")),
                    detailService.getDetailByCode(rs.getString("status_appointment")),
                    rs.getString("vaccine_information_appointment"),
                    establishmentService.getEstablishmentById(rs.getInt("establishment_appointment"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public List<AppointmentTO> getAdminAppointments(Timestamp firstExactlyDateTime, Timestamp secondExactlyDateTime, String appointmentTypeParam, String appointmentStatusParam, Integer establishmentIdParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        EstablishmentService establishmentService = new EstablishmentService(jdbcTemplate);

        StringBuilder sql = new StringBuilder("SELECT * FROM appointment_table");
        List<Object> params = new ArrayList<>();
        boolean hasWhereClause = false;

        if (firstExactlyDateTime != null) {
            sql.append(" WHERE");
            hasWhereClause = true;

            if (secondExactlyDateTime != null) {
                sql.append(" DATE(date_appointment) >= ? AND DATE(date_appointment) <= ?");
                params.add(firstExactlyDateTime);
                params.add(secondExactlyDateTime);
            } else {
                sql.append(" DATE(date_appointment) = ?");
                params.add(firstExactlyDateTime);
            }
        }

        if (appointmentTypeParam != null && !appointmentTypeParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" type_appointment = ?");
            params.add(appointmentTypeParam);
            hasWhereClause = true;
        }
        
        if (appointmentStatusParam != null && !appointmentStatusParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" status_appointment = ?");
            params.add(appointmentStatusParam);
            hasWhereClause = true;
        }

        if (establishmentIdParam != null) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" establishment_appointment = ?");
            params.add(establishmentIdParam);
        }

        try {
            return jdbcTemplate.query(sql.toString(), params.isEmpty() ? null : params.toArray(),
                    (rs, rowNum) -> new AppointmentTO(
                            rs.getInt("id_appointment"),
                            userService.getUserById(rs.getInt("user_appointment")),
                            detailService.getDetailByCode(rs.getString("pet_appointment")),
                            rs.getTimestamp("date_appointment"),
                            detailService.getDetailByCode(rs.getString("type_appointment")),
                            detailService.getDetailByCode(rs.getString("status_appointment")),
                            rs.getString("vaccine_information_appointment"),
                            establishmentService.getEstablishmentById(rs.getInt("establishment_appointment"))
                    ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
    
    public List<AppointmentTO> getClientAppointments(Timestamp firstExactlyDateTime, Timestamp secondExactlyDateTime, String appointmentTypeParam, Integer establishmentIdParam, Integer userId) {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        EstablishmentService establishmentService = new EstablishmentService(jdbcTemplate);

        StringBuilder sql = new StringBuilder("SELECT * FROM appointment_table");
        List<Object> params = new ArrayList<>();
        boolean hasWhereClause = false;
        sql.append(" WHERE user_appointment = ?");
        params.add(userId);
        hasWhereClause = true;

        if (firstExactlyDateTime != null) {

            if (secondExactlyDateTime != null) {
                sql.append(" AND date_appointment BETWEEN ? AND ?");
                params.add(firstExactlyDateTime);
                params.add(secondExactlyDateTime);
            } else {
                sql.append(" AND DATE(date_appointment) = DATE(?)");
                params.add(firstExactlyDateTime);
            }
        }

        if (appointmentTypeParam != null && !appointmentTypeParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" type_appointment = ?");
            params.add(appointmentTypeParam);
            hasWhereClause = true;
        }

        if (establishmentIdParam != null) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" establishment_appointment = ?");
            params.add(establishmentIdParam);
        }

        try {
            return jdbcTemplate.query(sql.toString(), params.isEmpty() ? null : params.toArray(),
                    (rs, rowNum) -> new AppointmentTO(
                            rs.getInt("id_appointment"),
                            userService.getUserById(rs.getInt("user_appointment")),
                            detailService.getDetailByCode(rs.getString("pet_appointment")),
                            rs.getTimestamp("date_appointment"),
                            detailService.getDetailByCode(rs.getString("type_appointment")),
                            detailService.getDetailByCode(rs.getString("status_appointment")),
                            rs.getString("vaccine_information_appointment"),
                            establishmentService.getEstablishmentById(rs.getInt("establishment_appointment"))
                    ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public AppointmentTO createAppointment(AppointmentTO appointment) {
        UserService userService = new UserService(jdbcTemplate, null);
       String sql = "INSERT INTO appointment_table (user_appointment, pet_appointment, date_appointment, type_appointment, status_appointment, vaccine_information_appointment, establishment_appointment) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    appointment.getUserAppointment().getIdUser(),
                    appointment.getPetAppointment().getCodeDetail(),
                    appointment.getDateAppointment(),
                    appointment.getTypeAppointment().getCodeDetail(),
                    appointment.getStatusAppointment().getCodeDetail(),
                    appointment.getVaccineInformationAppointment(),
                    appointment.getEstablishmentAppointment().getIdEstablishment()
            );
            if (rowsAffected > 0) {
                String getIdSql = "SELECT LAST_INSERT_ID()";
                int newAppointmentId = jdbcTemplate.queryForObject(getIdSql, Integer.class);
                String selectSql = "SELECT * FROM appointment_table WHERE id_appointment = ?";
                DetailService detailService = new DetailService(jdbcTemplate);
                EstablishmentService establishmentService = new EstablishmentService(jdbcTemplate);
                return jdbcTemplate.queryForObject(selectSql, new Object[]{newAppointmentId}, (rs, rowNum) -> new AppointmentTO(
                        rs.getInt("id_appointment"),
                        userService.getUserById(rs.getInt("user_appointment")),
                        detailService.getDetailByCode(rs.getString("pet_appointment")),
                        rs.getTimestamp("date_appointment"),
                        detailService.getDetailByCode(rs.getString("type_appointment")),
                        detailService.getDetailByCode(rs.getString("status_appointment")),
                        rs.getString("vaccine_information_appointment"),
                        establishmentService.getEstablishmentById(rs.getInt("establishment_appointment"))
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

        String sql = "UPDATE appointment_table SET user_appointment = ?, pet_appointment = ?, date_appointment = ?, type_appointment = ?, status_appointment = ?, vaccine_information_appointment = ?, establishment_appointment = ? WHERE id_appointment = ?";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    appointment.getUserAppointment().getIdUser(),
                    appointment.getPetAppointment().getCodeDetail(),
                    appointment.getDateAppointment(),
                    appointment.getTypeAppointment().getCodeDetail(),
                    appointment.getStatusAppointment().getCodeDetail(),
                    appointment.getVaccineInformationAppointment(),
                    appointment.getEstablishmentAppointment().getIdEstablishment(),
                    appointment.getIdAppointment()
            );
            return rowsAffected > 0 ? this.getAppointmentById(appointment.getIdAppointment()) : null;
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar la cita: " + e.getMessage());
            throw new RuntimeException("Error al actualizar la cita", e);
        }
    }

    public List<Timestamp> getAppointmentsDateTimeByEstablishment(Timestamp localDateTime, Integer establishmentIdParam) {
        String sql = "SELECT date_appointment FROM appointment_table "
                + "WHERE date_appointment > ? "
                + "AND status_appointment != 'CANCELLED_APPOINTMENT' "
                + "AND establishment_appointment = ? "
                + "ORDER BY date_appointment";

        try {
            return jdbcTemplate.query(sql,
                    new Object[]{localDateTime, establishmentIdParam},
                    (rs, rowNum) -> rs.getTimestamp("date_appointment")
            );
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
    
    public List<AppointmentTO> getAppointmentsByUser(Integer userId) {
    DetailService detailService = new DetailService(jdbcTemplate);
    UserService userService = new UserService(jdbcTemplate, null);
    EstablishmentService establishmentService = new EstablishmentService(jdbcTemplate);
    
    String sql = "SELECT * FROM appointment_table WHERE user_appointment = ?";
    
    try {
        return jdbcTemplate.query(sql, 
            new Object[]{userId},
            (rs, rowNum) -> new AppointmentTO(
                rs.getInt("id_appointment"),
                userService.getUserById(rs.getInt("user_appointment")),
                detailService.getDetailByCode(rs.getString("pet_appointment")),
                rs.getTimestamp("date_appointment"),
                detailService.getDetailByCode(rs.getString("type_appointment")),
                detailService.getDetailByCode(rs.getString("status_appointment")),
                rs.getString("vaccine_information_appointment"),
                establishmentService.getEstablishmentById(rs.getInt("establishment_appointment"))
            )
        );
    } catch (DataAccessException e) {
        System.err.println("Error al obtener las citas del usuario: " + e.getMessage());
        return List.of();
    }
}
}
