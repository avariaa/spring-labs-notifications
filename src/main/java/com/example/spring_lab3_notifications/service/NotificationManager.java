package com.example.spring_lab3_notifications.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationManager {
    private final List<MessageService> messageServices;

    @Autowired
    public NotificationManager(List<MessageService> messageServices) {
        this.messageServices = messageServices;
        // Spring передаст [emailService, smsService, telegramService]
    }

    public void notify(String message, String recipient) {
        messageServices.forEach(service ->
            service.sendMessage(message, recipient));
    }
}