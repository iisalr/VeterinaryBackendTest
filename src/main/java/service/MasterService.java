package service;

import java.util.List;
import model.MasterTO;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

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
    return jdbcTemplate.query(sql, (rs, rowNum) -> 
        new MasterTO(
            rs.getInt("id_master"),
            rs.getString("code_master"),
            rs.getString("description_master")
        )
    );
}
}
