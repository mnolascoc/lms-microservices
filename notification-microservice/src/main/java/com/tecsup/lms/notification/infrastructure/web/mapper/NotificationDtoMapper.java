package com.tecsup.lms.notification.infrastructure.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.infrastructure.web.dto.CreateNotificationRequest;
import com.tecsup.lms.notification.infrastructure.web.dto.NotificationResponse;

@Mapper(componentModel = "spring")
public interface NotificationDtoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sent", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Notification toDomain(CreateNotificationRequest request);

    NotificationResponse toResponse(Notification notification);

    List<NotificationResponse> toResponseList(List<Notification> notifications);
}
