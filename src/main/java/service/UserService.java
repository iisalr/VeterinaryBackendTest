package service;

import java.util.List;
import model.UserTO;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DataAccessException;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class UserService {

    private final JdbcTemplate jdbcTemplate;

    public UserService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<UserTO> getAllUsers() {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM user_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new UserTO(
                    rs.getInt("id_user"),
                    rs.getString("name_user"),
                    rs.getString("email_user"),
                    rs.getString("id_document_user"),
                    rs.getString("phone_user"),
                    detailService.getDetailByCode(rs.getString("type_user")),
                    rs.getString("image_user"),
                    rs.getString("password_user"),
                    detailService.getDetailByCode(rs.getString("status_user"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

}
