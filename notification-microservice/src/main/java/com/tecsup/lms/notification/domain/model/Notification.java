package com.tecsup.lms.notification.domain.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    private Long id;
    private Long userId;
    private String message;
    private boolean sent;
    private LocalDateTime createdAt;

    public void markAsSent() {
        sent = true;
    }
}
