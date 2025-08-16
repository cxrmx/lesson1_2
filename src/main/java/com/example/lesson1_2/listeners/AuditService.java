package com.example.lesson1_2.listeners;

import com.example.lesson1_2.events.OrderEvent;
import com.example.lesson1_2.services.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AuditService {
    private static final Logger logger = LoggerFactory.getLogger(AuditService.class);


    @EventListener
    public void audit(OrderEvent event) {
        logger.info(event.toString());
    }
}
