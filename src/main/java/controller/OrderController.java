package controller;

import java.util.List;
import model.OrderTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import service.OrderService;

/**
 *
 * @author Erick Araya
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

    @GetMapping("/allOrders")
    public List<OrderTO> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping("/createOrder")
    public Integer createOrder(@RequestBody(required = true) OrderTO order) {
        return orderService.createOrder(order);
    }

    @PutMapping("/updateOrder")
    public OrderTO updateOrder(@RequestBody(required = true) OrderTO order) {
        return orderService.updateOrder(order);
    }
}