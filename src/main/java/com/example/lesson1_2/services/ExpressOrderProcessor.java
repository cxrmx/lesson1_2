package com.example.lesson1_2.services;

import com.example.lesson1_2.models.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component("express")
public class ExpressOrderProcessor implements  OrderProcessor{
    private static final Logger logger = LoggerFactory.getLogger(ExpressOrderProcessor.class);

    @Override
    public void processOrder(Order order) {
        LocalDateTime deliveredTime = order.getCreatedOn().plusDays(1);
        order.setSum(order.getSum() + 200);

        logger.info("Order was express-processed, estimated delivering time is: {}. Price is: {}", order.getDeliveringTime(), order.getSum());
    }
}
