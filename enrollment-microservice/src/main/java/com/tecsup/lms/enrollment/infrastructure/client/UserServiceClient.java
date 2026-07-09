package com.tecsup.lms.enrollment.infrastructure.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.tecsup.lms.enrollment.domain.client.UserValidationClient;
import com.tecsup.lms.enrollment.infrastructure.client.dto.UserClientResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserServiceClient implements UserValidationClient {

    private static final String ACTIVE_STATUS = "ACTIVE";

    private final RestTemplate restTemplate;

    @Value("${services.user.url}")
    private String userServiceUrl;

    @Override
    public boolean validateUser(Long userId) {
        log.info("Validating user with id: {} against {}", userId, userServiceUrl);

        UserClientResponse user;
        try {
            user = restTemplate.getForObject(userServiceUrl + "/users/{id}", UserClientResponse.class, userId);
        } catch (HttpClientErrorException.NotFound ex) {
            return false;
        }

        return user != null && ACTIVE_STATUS.equalsIgnoreCase(user.getStatus());
    }
}
