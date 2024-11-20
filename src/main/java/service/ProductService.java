package service;

import java.util.ArrayList;
import java.util.List;
import model.ProductTO;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.util.StringUtils;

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

    public ProductTO getProductById(int idParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM product_table WHERE id_product = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{idParam}, (rs, rowNum) -> new ProductTO(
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

    public List<ProductTO> getAllProducts() {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM product_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new ProductTO(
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
            return List.of();
        }
    }

    public List<ProductTO> getProductssBySearchAdmin(String searchParam, String statusParam, String stockParam, String typeParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        StringBuilder sql = new StringBuilder("SELECT * FROM product_table");
        List<Object> params = new ArrayList<>();
        boolean hasWhereClause = false;
        if (!searchParam.equals("EMPTY")) {
            searchParam = "%" + searchParam + "%";
            sql.append(" WHERE (name_product LIKE ? OR brand_product LIKE ?)");
            params.add(searchParam);
            params.add(searchParam);
            hasWhereClause = true;
        }
        if (!statusParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" status_product = ?");
            params.add(statusParam);
            hasWhereClause = true;
        }
        if (!stockParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" stock_status_product = ?");
            params.add(stockParam);
            hasWhereClause = true;
        }
        if (!typeParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" type_product = ?");
            params.add(typeParam);
        }
        try {
            return jdbcTemplate.query(sql.toString(), params.isEmpty() ? null : params.toArray(), (rs, rowNum) -> new ProductTO(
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
            return List.of();
        }
    }

    public List<ProductTO> getProductsBySearchClient(String searchParam, String foodTypeParam, String medicalTypeParam, String suppliesTypeParam, String orderByParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        StringBuilder sql = new StringBuilder("SELECT * FROM product_table WHERE status_product = ?");
        List<Object> params = new ArrayList<>();
        params.add("ACTIVED_PRODUCT");

        if (!searchParam.equals("EMPTY")) {
            searchParam = "%" + searchParam + "%";
            sql.append(" AND (name_product LIKE ? OR brand_product LIKE ?)");
            params.add(searchParam);
            params.add(searchParam);
        }

        if (!foodTypeParam.equals("EMPTY") || !medicalTypeParam.equals("EMPTY") || !suppliesTypeParam.equals("EMPTY")) {
            sql.append(" AND (");
            boolean addedType = false;
            if (!foodTypeParam.equals("EMPTY")) {
                sql.append("type_product = ?");
                params.add("FOOD_PRODUCT");
                addedType = true;
            }
            if (!medicalTypeParam.equals("EMPTY")) {
                if (addedType) {
                    sql.append(" OR ");
                }
                sql.append("type_product = ?");
                params.add("PHARMACY_PRODUCT");
                addedType = true;
            }
            if (!suppliesTypeParam.equals("EMPTY")) {
                if (addedType) {
                    sql.append(" OR ");
                }
                sql.append("type_product = ?");
                params.add("SUPPLIES_PRODUCT");
            }
            sql.append(")");
        }

        if (!orderByParam.equals("EMPTY")) {
            sql.append(" ORDER BY price_product ").append(orderByParam);
        }
        try {
            return jdbcTemplate.query(sql.toString(), params.isEmpty() ? null : params.toArray(), (rs, rowNum) -> new ProductTO(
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
            return List.of();
        }
    }

    public ProductTO createProduct(ProductTO product) {
        if (!validateCreateProductData(product)) {
            throw new IllegalArgumentException("Datos del producto inválidos o incompletos");
        }

        String sql = "INSERT INTO product_table (name_product, description_product, price_product, stock_product, size_product, brand_product, type_product, image_product) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    product.getNameProduct(),
                    product.getDescriptionProduct(),
                    product.getPriceProduct(),
                    product.getStockProduct(),
                    product.getSizeProduct(),
                    product.getBrandProduct(),
                    product.getTypeProduct().getCodeDetail(),
                    product.getImageProduct()
            );
            if (rowsAffected > 0) {
                String getIdSql = "SELECT LAST_INSERT_ID()";
                int newProductId = jdbcTemplate.queryForObject(getIdSql, Integer.class);
                String selectSql = "SELECT * FROM product_table WHERE id_product = ?";
                DetailService detailService = new DetailService(jdbcTemplate);
                return jdbcTemplate.queryForObject(selectSql, new Object[]{newProductId}, (rs, rowNum) -> new ProductTO(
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
            }
            return null;
        } catch (DataAccessException e) {
            System.err.println("Error al crear el producto: " + e.getMessage());
            throw new RuntimeException("Error al crear el producto", e);
        }
    }

    public ProductTO updateProduct(ProductTO product) {
        DetailService detailService = new DetailService(jdbcTemplate);
        if (product == null || product.getIdProduct() <= 0) {
            throw new IllegalArgumentException("Producto invalido");
        }
        if(product.getStockProduct() <= 0){
            product.setStockProduct(0);
            product.setStockStatusProduct(detailService.getDetailByCode("INACTIVED_PRODUCT"));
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
                return this.getProductById(product.getIdProduct());
            } else {
                return null;
            }
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar el product: " + e.getMessage());
            throw new RuntimeException("Error al actualizar el producto", e);
        }
    }

    private boolean validateCreateProductData(ProductTO product) {
        return product != null
                && StringUtils.hasText(product.getNameProduct())
                && StringUtils.hasText(product.getDescriptionProduct())
                && product.getPriceProduct() > 0.0
                && product.getStockProduct() > 0
                && product.getSizeProduct() > 0
                && StringUtils.hasText(product.getBrandProduct())
                && StringUtils.hasText(product.getTypeProduct().getCodeDetail())
                && StringUtils.hasText(product.getImageProduct());
    }
}
