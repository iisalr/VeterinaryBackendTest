package service;

import java.util.List;
import model.MasterTO;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class MasterService {

    private final JdbcTemplate jdbcTemplate;

    public MasterService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<MasterTO> getAllMasters() {
        String sql = "SELECT * FROM master_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new MasterTO(
                    rs.getInt("id_master"),
                    rs.getString("code_master"),
                    rs.getString("description_master")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public MasterTO getMasterByCode(String masterCode) {
        if (!StringUtils.hasText(masterCode)) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }

        String sql = "SELECT * FROM master_table WHERE code_master = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{masterCode}, (rs, rowNum) -> new MasterTO(
                    rs.getInt("id_master"),
                    rs.getString("code_master"),
                    rs.getString("description_master")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            return null;
        }
    }

}
