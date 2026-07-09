package com.tecsup.lms.user.application.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import com.tecsup.lms.user.domain.exception.UserNotFoundException;
import com.tecsup.lms.user.domain.model.User;
import com.tecsup.lms.user.domain.repository.UserRepository;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetUserByIdUseCase {

    private final UserRepository userRepository;

    public User execute(Long id) {
        log.debug("Executing GetUserByIdUseCase for id: {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
