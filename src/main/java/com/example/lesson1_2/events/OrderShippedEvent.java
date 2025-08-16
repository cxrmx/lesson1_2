package com.example.lesson1_2.events;

import com.example.lesson1_2.models.Order;

public class OrderShippedEvent extends OrderEvent{
    public OrderShippedEvent(Order order, Object source) {
        super(order, source);
    }
}
