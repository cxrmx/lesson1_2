package com.example.lesson1_2.services;

import com.example.lesson1_2.events.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Profile("test")
public class SmsNotificationService implements NotificationService{
    private static final Logger logger = LoggerFactory.getLogger(SmsNotificationService.class);

    @Override
    @EventListener
    public void sendNotification(String recipient, String message) {
        logger.info("Notification sent via sms to recipient {} with message {}", recipient, message);
    }
}
