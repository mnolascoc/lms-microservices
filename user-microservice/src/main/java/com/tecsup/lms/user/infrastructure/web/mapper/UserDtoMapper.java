package com.tecsup.lms.user.infrastructure.web.mapper;

import org.mapstruct.Mapper;

import com.tecsup.lms.user.domain.model.User;
import com.tecsup.lms.user.infrastructure.web.dto.UserResponse;

@Mapper(componentModel = "spring")
public interface UserDtoMapper {

    UserResponse toResponse(User user);
}
