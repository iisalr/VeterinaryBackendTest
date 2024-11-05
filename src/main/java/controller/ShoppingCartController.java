package controller;

import model.ShoppingCartTO;
import model.UserTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.ShoppingCartService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/shoppingcarts")
public class ShoppingCartController {
    
    private final ShoppingCartService shoppingCartService;
    
    @Autowired
    public ShoppingCartController(ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }
    
    @GetMapping("/shoppingCartById")
    public ShoppingCartTO getShoppingCartById(@RequestParam int idParam) {
        return shoppingCartService.getShoppingCartById(idParam);
    }
    
    @GetMapping("/shoppingCartByUser")
    public ShoppingCartTO getShoppingCartByUser(@RequestBody(required = true) UserTO user) {
        return shoppingCartService.getShoppingCartByUser(user);
    }
    
    @GetMapping("/productsByShoppingCart")
    public ShoppingCartTO getProductsByShoppingCart(@RequestBody(required = true) ShoppingCartTO shoppingCart) {
        return shoppingCartService.getProductsByShoppingCart(shoppingCart);
    }
    
    @PutMapping("/updateShoppingCart")
    public ShoppingCartTO updateShoppingCart(@RequestBody(required = true) ShoppingCartTO shoppingCart) {
        return shoppingCartService.updateShoppingCart(shoppingCart);
    }
    
    @PostMapping("/createShoppingCart")
    public ShoppingCartTO createShoppingCart(@RequestBody(required = true) ShoppingCartTO shoppingCart) {
        return shoppingCartService.createShoppingCart(shoppingCart);
    }
}
