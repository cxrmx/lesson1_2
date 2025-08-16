package com.example.lesson1_2.listeners;

import com.example.lesson1_2.events.OrderCreatedEvent;
import com.example.lesson1_2.models.Order;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AllOrders {
    Map<Integer, Order> orders = new HashMap<>();

    @EventListener
    public void orderCreated(OrderCreatedEvent event) {
        if (event.getOrder() != null) {
            orders.put(event.getOrder().getId(), event.getOrder());
        }
    }

    public Map<Integer, Order> getOrders() {
        return orders;
    }
}
