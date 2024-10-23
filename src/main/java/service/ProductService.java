package service;

import model.ProductTO;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class ProductService {

    private final JdbcTemplate jdbcTemplate;

    public ProductService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ProductTO getProductById(int id) {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM product_table WHERE id_product = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> new ProductTO(
                    rs.getInt("id_product"),
                    rs.getString("name_product"),
                    rs.getString("description_product"),
                    rs.getDouble("price_product"),
                    rs.getInt("stock_product"),
                    detailService.getDetailByCode(rs.getString("stock_status_product")),
                    rs.getInt("size_product"),
                    rs.getString("brand_product"),
                    detailService.getDetailByCode(rs.getString("type_product")),
                    rs.getString("image_product"),
                    detailService.getDetailByCode(rs.getString("status_product"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        }
    }

    public ProductTO updateProduct(ProductTO product) {
        if (product == null || product.getIdProduct() <= 0) {
            throw new IllegalArgumentException("Producto invalido");
        }

        String sql = "UPDATE product_table SET name_product = ?, description_product = ?,"
                + "price_product = ?, stock_product = ?, stock_status_product = ?, size_product = ?, brand_product = ?, type_product = ?, "
                + "image_product = ?, status_product = ? WHERE id_product = ?";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    product.getNameProduct(),
                    product.getDescriptionProduct(),
                    product.getPriceProduct(),
                    product.getStockProduct(),
                    product.getStockStatusProduct().getCodeDetail(),
                    product.getSizeProduct(),
                    product.getBrandProduct(),
                    product.getTypeProduct().getCodeDetail(),
                    product.getImageProduct(),
                    product.getStatusProduct().getCodeDetail(),
                    product.getIdProduct()
            );
            if (rowsAffected > 0) {
                String selectSql = "SELECT * FROM product_table WHERE id_product = ?";
                DetailService detailService = new DetailService(jdbcTemplate);
                return jdbcTemplate.queryForObject(selectSql, new Object[]{product.getIdProduct()}, (rs, rowNum) -> new ProductTO(
                        rs.getInt("id_product"),
                        rs.getString("name_product"),
                        rs.getString("description_product"),
                        rs.getDouble("price_product"),
                        rs.getInt("stock_product"),
                        detailService.getDetailByCode(rs.getString("stock_status_product")),
                        rs.getInt("size_product"),
                        rs.getString("brand_product"),
                        detailService.getDetailByCode(rs.getString("type_product")),
                        rs.getString("image_product"),
                        detailService.getDetailByCode(rs.getString("status_product"))
                ));
            } else {
                return null;
            }
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar el product: " + e.getMessage());
            throw new RuntimeException("Error al actualizar el producto", e);
        }
    }
}
