package com.example.lesson1_2.services;

import com.example.lesson1_2.enums.OrderStatus;
import com.example.lesson1_2.models.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Component("standard")
public class StandardOrderProcessor implements OrderProcessor{
    private static final Logger logger = LoggerFactory.getLogger(StandardOrderProcessor.class);

    @Override
    public void processOrder(Order order) {

        LocalDateTime deliveredTime = order.getCreatedOn().plusDays(5);
        order.setDeliveringTime(deliveredTime);

        logger.info("Order was standard-processed, estimated delivering time is: {}. Price is: {}", order.getDeliveringTime(), order.getSum());
    }
}
