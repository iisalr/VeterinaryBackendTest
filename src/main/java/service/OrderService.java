package service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.OrderTO;
import model.ProductTO;
import model.ShoppingCartProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

/**
 *
 * @author Erick Araya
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

    public List<OrderTO> getAllOrders() {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);

        String sql = "SELECT * FROM order_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new OrderTO(
                    rs.getInt("id_order"),
                    userService.getUserById(rs.getInt("user_order")),
                    rs.getString("products_order"),
                    detailService.getDetailByCode(rs.getString("status_order")),
                    rs.getTimestamp("date_order")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public List<OrderTO> getOrdersBySearchAdmin(Timestamp firstExactlyDateTime, Timestamp secondExactlyDateTime, String statusParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        StringBuilder sql = new StringBuilder("SELECT * FROM order_table");
        List<Object> params = new ArrayList<>();
        boolean hasWhere = false;
        if (firstExactlyDateTime != null) {
            if (secondExactlyDateTime != null) {
                if (!hasWhere) {
                    sql.append(" WHERE");
                    hasWhere = true;
                } else {
                    sql.append(" AND");
                }
                sql.append(" DATE(date_order) >= ? AND DATE(date_order) <= ?");
                params.add(firstExactlyDateTime);
                params.add(secondExactlyDateTime);
            }else{
                if (!hasWhere) {
                    sql.append(" WHERE");
                    hasWhere = true;
                } else {
                    sql.append(" AND");
                }
                sql.append(" DATE(date_order) = ?");
                params.add(firstExactlyDateTime);
            }
        }
        if (!statusParam.equals("EMPTY")) {
            if (!hasWhere) {
                sql.append(" WHERE");
                hasWhere = true;
            } else {
                sql.append(" AND");
            }
            sql.append(" status_order = ?");
            params.add(statusParam);
        }
        sql.append(" ORDER BY date_order DESC");
        try {
            return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) -> new OrderTO(
                    rs.getInt("id_order"),
                    userService.getUserById(rs.getInt("user_order")),
                    rs.getString("products_order"),
                    detailService.getDetailByCode(rs.getString("status_order")),
                    rs.getTimestamp("date_order")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public List<OrderTO> getOrdersBySearchClient(Integer userParam, Timestamp firstExactlyDateTime, Timestamp secondExactlyDateTime, String statusParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        UserService userService = new UserService(jdbcTemplate, null);
        StringBuilder sql = new StringBuilder("SELECT * FROM order_table WHERE user_order = ? ");
        List<Object> params = new ArrayList<>();
        params.add(userParam);
        if (firstExactlyDateTime != null) {
            if (secondExactlyDateTime != null) {
                sql.append(" AND DATE(date_order) >= ? AND DATE(date_order) <= ?");
                params.add(firstExactlyDateTime);
                params.add(secondExactlyDateTime);
            } else {
                sql.append(" AND DATE(date_order) = ?");
                params.add(firstExactlyDateTime);
            }
        }
        if (!statusParam.equals("EMPTY")) {
            sql.append(" AND status_order = ?");
            params.add(statusParam);
        }
        sql.append(" ORDER BY date_order DESC");
        try {
            return jdbcTemplate.query(sql.toString(), params.isEmpty() ? null : params.toArray(), (rs, rowNum) -> new OrderTO(
                    rs.getInt("id_order"),
                    userService.getUserById(rs.getInt("user_order")),
                    rs.getString("products_order"),
                    detailService.getDetailByCode(rs.getString("status_order")),
                    rs.getTimestamp("date_order")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
    
    public OrderTO getProductsByOrder(Integer idOrder) {
        if (idOrder == null) {
            throw new RuntimeException("Error procesando la orden : {}");
        }
        OrderTO order;
        ProductService productService = new ProductService(jdbcTemplate);
        List<ShoppingCartProduct> productList = new ArrayList<>();
        StringBuilder updatedProductString = new StringBuilder();
        boolean needsUpdate = false;
        try {
            order = this.getOrdersById(idOrder);
            String[] productStringList = order.getProductsOrder().split(",");
            for (String product : productStringList) {
                try {
                    String[] data = product.split("/");
                    if (data.length != 2) {
                        System.out.println("Formato inválido para el producto: {} " + product);
                        needsUpdate = true;
                        continue;
                    }
                    String id = data[0].trim();
                    String count = data[1].trim();

                    ProductTO productToAdd = productService.getProductById(Integer.parseInt(id));

                    if (productToAdd != null) {
                        productList.add(new ShoppingCartProduct(productToAdd, Integer.parseInt(count)));

                        if (updatedProductString.length() > 0) {
                            updatedProductString.append(",");
                        }
                        updatedProductString.append(id).append("/").append(count);
                    } else {
                        needsUpdate = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error en formato de número para el producto: {} " + product);
                    needsUpdate = true;
                }
            }
            if (needsUpdate) {
                order.setProductsOrder(updatedProductString.toString());
                order = this.updateOrder(order);
            }
            order.setProductList(productList);
            return order;
        } catch (Exception e) {
            throw new RuntimeException("Error procesando el carrito de compras: {}", e);
        }
    }

    public Integer createOrder(OrderTO order) {
        if (!validateCreateOrderData(order)) {
            throw new IllegalArgumentException("Datos de orden inválidos o incompletos");
        }

        String sql = "INSERT INTO order_table (user_order,products_order,status_order, date_order) "
                + "VALUES (?, ?, ?,?)";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    order.getUserOrder().getIdUser(),
                    order.getProductsOrder(),
                    order.getStatusOrder().getCodeDetail(),
                    order.getDateOrder()
            );
            if (rowsAffected > 0) {
                return rowsAffected;
            }
            return null;
        } catch (DataAccessException e) {
            System.err.println("Error al crear orden: " + e.getMessage());
            throw new RuntimeException("Error al crear orden", e);
        }
    }

    public OrderTO updateOrder(OrderTO order) {
        if (order == null || order.getIdOrder() <= 0) {
            throw new IllegalArgumentException("Orden inválido o dato faltante");
        }

        String sql = "UPDATE order_table SET user_order = ?, products_order = ?, status_order = ?, date_order = ? "
                + "WHERE id_order = ?";

        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    order.getUserOrder().getIdUser(),
                    order.getProductsOrder(),
                    order.getStatusOrder().getCodeDetail(),
                    order.getDateOrder(),
                    order.getIdOrder()
            );
            if (rowsAffected > 0) {
                return this.getOrdersById(order.getIdOrder());
            } else {
                return null;
            }
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar la orden: " + e.getMessage());
            throw new RuntimeException("Error al actualizar la orden", e);
        }
    }

    private boolean validateCreateOrderData(OrderTO order) {
        return order != null
                && order.getUserOrder() != null
                && StringUtils.hasText(order.getProductsOrder())
                && order.getStatusOrder() != null
                && order.getUserOrder() != null;
    }

}
