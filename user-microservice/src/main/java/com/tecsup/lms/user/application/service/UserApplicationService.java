package com.tecsup.lms.user.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tecsup.lms.user.application.usecase.*;
import com.tecsup.lms.user.domain.model.User;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserApplicationService {
    private final GetUserByIdUseCase getUserByIdUseCase;

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return getUserByIdUseCase.execute(id);
    }
}