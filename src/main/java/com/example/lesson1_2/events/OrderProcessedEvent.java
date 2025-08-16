package com.example.lesson1_2.events;

import com.example.lesson1_2.models.Order;

public class OrderProcessedEvent extends OrderEvent{
    public OrderProcessedEvent(Order order, Object source) {
        super(order, source);
    }
}
