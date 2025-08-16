package com.example.lesson1_2.services;

import com.example.lesson1_2.events.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class PushNotificationService implements NotificationService{
    private static final Logger logger = LoggerFactory.getLogger(PushNotificationService.class);

    @Override
    @EventListener
    public void sendNotification(String recipient, String message) {
        logger.info("Notification sent via push to recipient {} with message {}", recipient, message);
    }
}
