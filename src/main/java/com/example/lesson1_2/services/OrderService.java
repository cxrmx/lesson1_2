package com.example.lesson1_2.services;

import com.example.lesson1_2.enums.OrderStatus;
import com.example.lesson1_2.events.OrderCreatedEvent;
import com.example.lesson1_2.events.OrderProcessedEvent;
import com.example.lesson1_2.events.OrderProcessingStartedEvent;
import com.example.lesson1_2.events.OrderShippedEvent;
import com.example.lesson1_2.listeners.AllOrders;
import com.example.lesson1_2.models.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrderService {
    private AllOrders ordersMap;
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);
    @Autowired
    private ApplicationEventPublisher eventPublisher;
    @Autowired
    NotificationService notificationService;

    Map<String, OrderProcessor> orderProcessorMap;

    public OrderService(Map<String, OrderProcessor> orderProcessorMap, @Autowired AllOrders ordersMap) {
        this.orderProcessorMap = orderProcessorMap;
        this.ordersMap = ordersMap;
    }

    public void processOrder(Order order, String orderType) {
        order.setStatus(OrderStatus.PROCESSING);
        eventPublisher.publishEvent(new OrderProcessingStartedEvent(order, this));
        OrderProcessor orderProcessor = orderProcessorMap.get(orderType);
        orderProcessor.processOrder(order);
        eventPublisher.publishEvent(new OrderProcessedEvent(order, this));
        logger.info("Order was processed, now is going to ship.");
        order.setStatus(OrderStatus.SHIPPED);
        eventPublisher.publishEvent(new OrderShippedEvent(order, this));
        notificationService.sendNotification(order.getCustomer(), "Your order is on the way to you :)");
    }

    public Order findOrder(int id) {
        if (ordersMap.getOrders().containsKey(id)) {
            return ordersMap.getOrders().get(id);
        } else {
            throw new IllegalArgumentException("Wrong id");
        }
    }
}
