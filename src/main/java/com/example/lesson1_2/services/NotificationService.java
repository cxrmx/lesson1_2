package com.example.lesson1_2.services;

import com.example.lesson1_2.events.OrderEvent;

public interface NotificationService {
    void sendNotification(String recipient, String message);
}
