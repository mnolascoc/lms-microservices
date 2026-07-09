package com.tecsup.lms.notification.infrastructure.notification;

import org.springframework.stereotype.Component;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.service.NotificationSender;

@Component
public class ConsoleNotificationSender implements NotificationSender {

    @Override
    public void send(Notification notification) {
        System.out.println("[NOTIFICATION] userId=" + notification.getUserId()
                + " message=\"" + notification.getMessage() + "\"");
    }
}
