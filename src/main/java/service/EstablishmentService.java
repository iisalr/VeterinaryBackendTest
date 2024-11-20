
package service;

import java.util.List;
import model.EstablishmentTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class EstablishmentService {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public EstablishmentService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

    }
    
    public EstablishmentTO getEstablishmentById(int idParam) {
        String sql = "SELECT * FROM establishment_table WHERE id_establishment = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{idParam}, (rs, rowNum) -> new EstablishmentTO(
                    rs.getInt("id_establishment"),
                    rs.getString("name_establishment"),
                    rs.getString("location_establishment"),
                    rs.getString("phone_establishment"),
                    rs.getString("facebook_establishment"),
                    rs.getString("whatsapp_establishment"),
                    rs.getString("instagram_establishment")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        }
    }

    public List<EstablishmentTO> getAllEstablishment() {
        String sql = "SELECT * FROM establishment_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new EstablishmentTO(
                    rs.getInt("id_establishment"),
                    rs.getString("name_establishment"),
                    rs.getString("location_establishment"),
                    rs.getString("phone_establishment"),
                    rs.getString("facebook_establishment"),
                    rs.getString("whatsapp_establishment"),
                    rs.getString("instagram_establishment")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
}
