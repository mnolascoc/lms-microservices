package com.tecsup.lms.payment.infrastructure.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.tecsup.lms.payment.domain.client.EnrollmentDetails;
import com.tecsup.lms.payment.domain.client.EnrollmentValidationClient;
import com.tecsup.lms.payment.domain.exception.EnrollmentNotFoundException;
import com.tecsup.lms.payment.infrastructure.client.dto.EnrollmentClientResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class EnrollmentServiceClient implements EnrollmentValidationClient {

    private final RestTemplate restTemplate;

    @Value("${services.enrollment.url}")
    private String enrollmentServiceUrl;

    @Override
    public EnrollmentDetails getEnrollment(Long enrollmentId) {
        log.info("Fetching enrollment with id: {} from {}", enrollmentId, enrollmentServiceUrl);

        EnrollmentClientResponse response;
        try {
            response = restTemplate.getForObject(enrollmentServiceUrl + "/enrollments/{id}",
                    EnrollmentClientResponse.class, enrollmentId);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new EnrollmentNotFoundException(enrollmentId);
        }

        return EnrollmentDetails.builder()
                .id(response.getId())
                .userId(response.getUserId())
                .courseId(response.getCourseId())
                .status(response.getStatus())
                .build();
    }
}
