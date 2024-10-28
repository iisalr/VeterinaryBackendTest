
package controller;

import model.OrderTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import service.OrderService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
  

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
        
    }

    @GetMapping("/ordersById")
    public OrderTO getOrderById(@RequestParam int idParam) {
        return orderService.getOrdersById(idParam);
    }
}
