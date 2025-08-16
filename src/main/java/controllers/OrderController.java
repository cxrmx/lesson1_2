package controllers;

import com.example.lesson1_2.enums.OrderStatus;
import com.example.lesson1_2.models.Order;
import com.example.lesson1_2.services.ExpressOrderProcessor;
import com.example.lesson1_2.services.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderController {
    @Autowired
    OrderService orderService;

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @PostMapping("order/create")
    public void createOrder(@RequestBody Order body) {
        Order order = new Order(body);
        logger.info("Order {} was created", order);
    }

    @GetMapping("order/get-status")
    public OrderStatus getStatus(@RequestParam int id) {
        return orderService.findOrder(id).getStatus();
    }

    @PostMapping("order/process/{process-type}/{order-id}")
    public void processOrder(@RequestParam String type ,@RequestParam int id) {
        Order order = orderService.findOrder(id);
        orderService.processOrder(order, type);
    }

}
