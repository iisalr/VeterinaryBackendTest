package controller;

import configuration.JwtUtil;
import java.util.List;
import model.ProductTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
    
    @GetMapping("/allProducts")
    public List<ProductTO> getAllProducts() {
        return productService.getAllProducts();
    }
    
    @GetMapping("/productById")
    public ProductTO getProductById(@RequestParam int idParam) {
        return productService.getProductById(idParam);
    }
    
    @GetMapping("/productsBySearchAdmin")
    public List<ProductTO> getProductsBySearchAdmin(@RequestParam String searchParam, @RequestParam String statusParam, @RequestParam String stockParam, @RequestParam String typeParam) {
        return productService.getProductssBySearchAdmin(searchParam, statusParam, stockParam, typeParam);
    }
    
    @GetMapping("/productsBySearchClient")
    public List<ProductTO> getProductsBySearchClient(@RequestParam String searchParam, @RequestParam String foodTypeParam, @RequestParam String medicalTypeParam, @RequestParam String suppliesTypeParam, @RequestParam String orderByParam) {
        return productService.getProductsBySearchClient(searchParam, foodTypeParam, medicalTypeParam, suppliesTypeParam, orderByParam);
    }
    
    @PostMapping("/createProduct")
    public ProductTO createProduct(@RequestBody(required = true) ProductTO product) {
        return productService.createProduct(product);
    }
    
    @PutMapping("/updateProduct")
    public ProductTO updateProduct(@RequestBody(required = true) ProductTO product) {
        return productService.updateProduct(product);
    }
}
