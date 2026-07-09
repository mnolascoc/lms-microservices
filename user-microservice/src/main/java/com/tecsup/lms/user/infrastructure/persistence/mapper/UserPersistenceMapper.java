package com.tecsup.lms.user.infrastructure.persistence.mapper;

import org.mapstruct.Mapper;

import com.tecsup.lms.user.domain.model.User;
import com.tecsup.lms.user.infrastructure.persistence.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    User toDomain(UserEntity entity);

    UserEntity toEntity(User product);
}
