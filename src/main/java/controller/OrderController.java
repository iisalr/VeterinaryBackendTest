package controller;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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

    @GetMapping("/ordersBySearchAdmin")
    public List<OrderTO> getOrdersBySearchAdmin(
            @RequestParam(required = false) String firstExactlyDateTime,
            @RequestParam(required = false) String secondExactlyDateTime,
            @RequestParam String statusParam) {
        try {
            Timestamp firstTimeStamp = null;
            Timestamp secondTimeStamp = null;
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            if (firstExactlyDateTime != null && !firstExactlyDateTime.isEmpty()) {
                Date firstDate = dateFormat.parse(firstExactlyDateTime);
                firstTimeStamp = new Timestamp(firstDate.getTime());
            }

            if (secondExactlyDateTime != null && !secondExactlyDateTime.isEmpty()) {
                Date secondDate = dateFormat.parse(secondExactlyDateTime);
                secondTimeStamp = new Timestamp(secondDate.getTime());
            }

            return orderService.getOrdersBySearchAdmin(firstTimeStamp, secondTimeStamp, statusParam);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
    }

    @GetMapping("/ordersBySearchClient")
    public List<OrderTO> getOrdersBySearchClient(
            @RequestParam Integer userParam,
            @RequestParam(required = false) String firstExactlyDateTime,
            @RequestParam(required = false) String secondExactlyDateTime,
            @RequestParam String statusParam) {
        try {
            Timestamp firstTimeStamp = null;
            Timestamp secondTimeStamp = null;
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd ");

            if (firstExactlyDateTime != null && !firstExactlyDateTime.isEmpty()) {
                Date firstDate = dateFormat.parse(firstExactlyDateTime);
                firstTimeStamp = new Timestamp(firstDate.getTime());
            }

            if (secondExactlyDateTime != null && !secondExactlyDateTime.isEmpty()) {
                Date secondDate = dateFormat.parse(secondExactlyDateTime);
                secondTimeStamp = new Timestamp(secondDate.getTime());
            }

            return orderService.getOrdersBySearchClient(userParam, firstTimeStamp, secondTimeStamp, statusParam);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
    }
    @GetMapping("/productsByorder")
    public OrderTO getProductsByOrder(@RequestParam(required = true) Integer idOrder) {
        return orderService.getProductsByOrder(idOrder);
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
