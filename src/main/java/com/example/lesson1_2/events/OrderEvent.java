package com.example.lesson1_2.events;

import com.example.lesson1_2.models.Order;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

import java.time.Clock;
@Component
public class OrderEvent extends ApplicationEvent {
    private Order order;

    public OrderEvent(Order order, Object source) {
        super(source);
        this.order = order;
    }

    public Order getOrder () {
        return this.order;
    }

    @Override
    public String toString() {
        return "OrderEvent{" +
                "order=" + order.toString() +
                '}';
    }

    //    public OrderEvent(Object source, Clock clock) {
//        super(source, clock);
//    }
}
