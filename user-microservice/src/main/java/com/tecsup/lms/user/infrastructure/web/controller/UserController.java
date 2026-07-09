package com.tecsup.lms.user.infrastructure.web.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tecsup.lms.user.application.service.UserApplicationService;
import com.tecsup.lms.user.domain.model.User;
import com.tecsup.lms.user.infrastructure.web.dto.UserResponse;
import com.tecsup.lms.user.infrastructure.web.mapper.UserDtoMapper;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserApplicationService userApplicationService;
    private final UserDtoMapper userDtoMapper;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        log.info("REST request to get user by id: {}", id);
        User user = userApplicationService.getUserById(id);
        return ResponseEntity.ok(userDtoMapper.toResponse(user));
    }
}
