package com.tecsup.lms.enrollment.infrastructure.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.tecsup.lms.enrollment.domain.client.CourseValidationClient;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class CourseServiceClient implements CourseValidationClient {

    private final RestTemplate restTemplate;

    @Value("${services.course.url}")
    private String courseServiceUrl;

    @Override
    public boolean validateCourseExists(Long courseId) {
        log.info("Validating course with id: {} against {}", courseId, courseServiceUrl);
        try {
            restTemplate.getForEntity(courseServiceUrl + "/courses/{id}", Void.class, courseId);
            return true;
        } catch (HttpClientErrorException.NotFound ex) {
            return false;
        }
    }
}
