package com.tecsup.lms.notification.infrastructure.persistence.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.infrastructure.persistence.entity.NotificationEntity;

@Mapper(componentModel = "spring")
public interface NotificationPersistenceMapper {

    Notification toDomain(NotificationEntity entity);

    NotificationEntity toEntity(Notification notification);

    List<Notification> toDomainList(List<NotificationEntity> entities);
}
