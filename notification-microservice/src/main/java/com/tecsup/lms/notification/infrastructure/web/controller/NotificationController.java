package com.tecsup.lms.notification.infrastructure.web.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tecsup.lms.notification.application.service.NotificationApplicationService;
import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.infrastructure.web.dto.CreateNotificationRequest;
import com.tecsup.lms.notification.infrastructure.web.dto.NotificationResponse;
import com.tecsup.lms.notification.infrastructure.web.mapper.NotificationDtoMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationApplicationService notificationApplicationService;
    private final NotificationDtoMapper notificationDtoMapper;

    @PostMapping
    public ResponseEntity<NotificationResponse> createNotification(
            @Valid @RequestBody CreateNotificationRequest request) {
        log.info("REST request to send notification to user {}", request.getUserId());
        Notification notification = notificationDtoMapper.toDomain(request);
        Notification createdNotification = notificationApplicationService.createNotification(notification);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(notificationDtoMapper.toResponse(createdNotification));
    }

    @GetMapping(params = "userId")
    public ResponseEntity<List<NotificationResponse>> getNotificationsByUserId(@RequestParam Long userId) {
        log.info("REST request to get notifications for user id: {}", userId);
        List<Notification> notifications = notificationApplicationService.getNotificationsByUserId(userId);
        return ResponseEntity.ok(notificationDtoMapper.toResponseList(notifications));
    }
}
