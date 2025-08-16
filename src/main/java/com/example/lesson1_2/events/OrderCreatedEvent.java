package com.example.lesson1_2.events;

import com.example.lesson1_2.models.Order;

public class OrderCreatedEvent extends OrderEvent {

    public OrderCreatedEvent(Order order, Object source) {
        super(order, source);
    }
}
