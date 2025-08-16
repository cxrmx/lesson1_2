package com.example.lesson1_2.events;

import com.example.lesson1_2.models.Order;

public class OrderProcessingStartedEvent extends OrderEvent{
    public OrderProcessingStartedEvent(Order order, Object source) {
        super(order, source);
    }


}
