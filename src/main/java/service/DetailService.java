
package service;

import java.util.List;
import model.DetailTO;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;
/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class DetailService{
    
    private final JdbcTemplate jdbcTemplate;

    public DetailService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<DetailTO> getAllDetails() {
        MasterService masterService = new MasterService(jdbcTemplate);
        String sql = "SELECT * FROM detail_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new DetailTO(
                    rs.getInt("id_detail"),
                    rs.getString("code_detail"),
                    rs.getString("value_detail"),
                    rs.getString("description_detail"),
                    masterService.getMasterByCode(rs.getString("master_detail"))
                    
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public DetailTO getDetailByCode(String detailCode) {
        MasterService masterService = new MasterService(jdbcTemplate);
        if (!StringUtils.hasText(detailCode)) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        String sql = "SELECT * FROM detail_table WHERE code_detail = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{detailCode}, (rs, rowNum) -> new DetailTO(
                    rs.getInt("id_detail"),
                    rs.getString("code_detail"),
                    rs.getString("value_detail"),
                    rs.getString("description_detail"),
                    masterService.getMasterByCode(rs.getString("master_detail"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            return null;
        }
    }
    
    public List<DetailTO> getDetailsByMaster(String masterCode) {
        MasterService masterService = new MasterService(jdbcTemplate);
        if (!StringUtils.hasText(masterCode)) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        String sql = "SELECT * FROM detail_table WHERE master_detail = ?";
        try {
            return jdbcTemplate.query(sql, new Object[]{masterCode}, (rs, rowNum) -> new DetailTO(
                    rs.getInt("id_detail"),
                    rs.getString("code_detail"),
                    rs.getString("value_detail"),
                    rs.getString("description_detail"),
                    masterService.getMasterByCode(rs.getString("master_detail"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
}
