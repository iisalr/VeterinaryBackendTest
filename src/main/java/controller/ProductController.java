package controller;

import configuration.JwtUtil;
import model.ProductTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.ProductService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/products")
public class ProductController {
    
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService, JwtUtil jwtUtil) {
        this.productService = productService;
    }
    
    @GetMapping("/productById")
    public ProductTO getProductById(@RequestParam int idParam) {
        return productService.getProductById(idParam);
    }
    
    @PutMapping("/updateProduct")
    public ProductTO updateProduct(@RequestBody(required = true) ProductTO product) {
        return productService.updateProduct(product);
    }
}
