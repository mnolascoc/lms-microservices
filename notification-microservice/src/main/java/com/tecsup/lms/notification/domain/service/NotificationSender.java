package com.tecsup.lms.notification.domain.service;

import com.tecsup.lms.notification.domain.model.Notification;

public interface NotificationSender {

    void send(Notification notification);
}
