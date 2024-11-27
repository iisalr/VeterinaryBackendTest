package service;

import java.util.ArrayList;
import java.util.List;
import model.ProductTO;
import model.ShoppingCartProduct;
import model.ShoppingCartTO;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class ShoppingCartService {

    private final JdbcTemplate jdbcTemplate;

    public ShoppingCartService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ShoppingCartTO getShoppingCartById(int idParam) {
    UserService userService = new UserService(jdbcTemplate, null);
    String sql = "SELECT * FROM shopping_cart_table WHERE id_shopping_cart = ?";
    
    try {
        return jdbcTemplate.queryForObject(sql, new Object[]{idParam}, (rs, rowNum) -> new ShoppingCartTO(
                rs.getInt("id_shopping_cart"),
                userService.getUserById(rs.getInt("user_shopping_cart")),
                rs.getString("products_shopping_cart")
        ));
    } catch (DataAccessException e) {
        System.err.println("Error al acceder a la base de datos: " + e.getMessage());
        return null;
    }
}

    public ShoppingCartTO getShoppingCartByUser(Integer idUserParam) {
        UserService detailService = new UserService(jdbcTemplate, null);
        String sql = "SELECT * FROM shopping_cart_table WHERE user_shopping_cart = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{idUserParam}, (rs, rowNum) -> new ShoppingCartTO(
                    rs.getInt("id_shopping_cart"),
                    detailService.getUserById(rs.getInt("user_shopping_cart")),
                    rs.getString("products_shopping_cart")
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        }
    }

    public ShoppingCartTO getProductsByShoppingCart(ShoppingCartTO shoppingCart) {
        if (shoppingCart == null || shoppingCart.getProductsShoppingCart() == null) {
            throw new RuntimeException("Error procesando el carrito de compras: {}");
        }
        ProductService productService = new ProductService(jdbcTemplate);
        List<ShoppingCartProduct> productList = new ArrayList<>();
        StringBuilder updatedProductString = new StringBuilder();
        boolean needsUpdate = false;
        try {
            String[] productStringList = shoppingCart.getProductsShoppingCart().split(",");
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

                    if (productToAdd != null && !productToAdd.getStatusProduct().getCodeDetail().equals("INACTIVED_PRODUCT") && !(productToAdd.getStockProduct() > 0) && !productToAdd.getStockStatusProduct().getCodeDetail().equals("NOT_IN_STOCK_PRODUCT")) {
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
                shoppingCart.setProductsShoppingCart(updatedProductString.toString());
                shoppingCart = this.updateShoppingCart(shoppingCart);
            }
            shoppingCart.setProductList(productList);
            return shoppingCart;
        } catch (Exception e) {
            throw new RuntimeException("Error procesando el carrito de compras: {}", e);
        }
    }

    public ShoppingCartTO updateShoppingCart(ShoppingCartTO shoppingCart) {
        if (shoppingCart == null || shoppingCart.getIdShoppingCart() <= 0) {
            throw new IllegalArgumentException("Carrito de compras inválido");
        }

        String sql = "UPDATE shopping_cart_table SET products_shopping_cart = ? WHERE id_shopping_cart = ?";

        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    shoppingCart.getProductsShoppingCart(),
                    shoppingCart.getIdShoppingCart()
            );

            if (rowsAffected > 0) {
                return this.getShoppingCartById(shoppingCart.getIdShoppingCart());
            } else {
                return null;
            }

        } catch (DataAccessException e) {
            throw new RuntimeException("Error al actualizar el carrito de compras", e);
        }
    }
    
    public ShoppingCartTO createShoppingCart(ShoppingCartTO shoppingCart) {
        if (shoppingCart == null || shoppingCart.getUserShoppingCart() == null) {
            throw new IllegalArgumentException("Carrito de compras o usuario inválido");
        }

        String sql = "INSERT INTO shopping_cart_table (user_shopping_cart, products_shopping_cart) VALUES (?, ?)";

        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    shoppingCart.getUserShoppingCart().getIdUser(),
                    shoppingCart.getProductsShoppingCart()
            );

            if (rowsAffected > 0) {
                String sqlGetLastInsert = "SELECT * FROM shopping_cart_table WHERE id_shopping_cart = LAST_INSERT_ID()";
                return jdbcTemplate.queryForObject(sqlGetLastInsert, (rs, rowNum) -> new ShoppingCartTO(
                        rs.getInt("id_shopping_cart"),
                        shoppingCart.getUserShoppingCart(),
                        shoppingCart.getProductsShoppingCart()
                ));
            } else {
                return null;
            }

        } catch (DataAccessException e) {
            throw new RuntimeException("Error al crear el carrito de compras", e);
        }
    }
}
