package com.tecsup.lms.notification.application.usecase;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;
import com.tecsup.lms.notification.domain.service.NotificationSender;

@ExtendWith(MockitoExtension.class)
class CreateNotificationUseCaseTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private NotificationSender notificationSender;

    @InjectMocks
    private CreateNotificationUseCase createNotificationUseCase;

    @Test
    void shouldSendNotificationAndMarkAsSent() {
        Notification notification = Notification.builder()
                .userId(10L)
                .message("Your enrollment is confirmed")
                .build();
        when(notificationRepository.save(any(Notification.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Notification result = createNotificationUseCase.execute(notification);

        verify(notificationSender).send(any(Notification.class));
        assertTrue(result.isSent());
    }
}
