
package service;

import model.OrderTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DataAccessException;
/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class OrderService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public OrderService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public OrderTO getOrdersById(Integer idParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        if (idParam == null && idParam <= 0) {
            throw new IllegalArgumentException("Los valores no pueden estar vacíos");
        }
        String sql = "SELECT * FROM order_table WHERE id_order = ?";
        try {
            OrderTO order = jdbcTemplate.queryForObject(sql, new Object[]{idParam}, (rs, rowNum) -> new OrderTO(
                    rs.getInt("id_order"),
                    userService.getUserById(rs.getInt("user_order")),
                    rs.getString("products_order"),
                    detailService.getDetailByCode(rs.getString("status_order")),
                    rs.getTimestamp("date_order")
            ));
            return order;
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            return null;
        }
    }
}
