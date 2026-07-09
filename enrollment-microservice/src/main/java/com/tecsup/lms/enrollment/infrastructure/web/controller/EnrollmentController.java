package com.tecsup.lms.enrollment.infrastructure.web.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tecsup.lms.enrollment.application.service.EnrollmentApplicationService;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.infrastructure.web.dto.CreateEnrollmentRequest;
import com.tecsup.lms.enrollment.infrastructure.web.dto.EnrollmentResponse;
import com.tecsup.lms.enrollment.infrastructure.web.mapper.EnrollmentDtoMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
@Slf4j
public class EnrollmentController {

    private final EnrollmentApplicationService enrollmentApplicationService;
    private final EnrollmentDtoMapper enrollmentDtoMapper;

    @PostMapping
    public ResponseEntity<EnrollmentResponse> createEnrollment(@Valid @RequestBody CreateEnrollmentRequest request) {
        log.info("REST request to create enrollment for user {} in course {}", request.getUserId(),
                request.getCourseId());
        Enrollment enrollment = enrollmentDtoMapper.toDomain(request);
        Enrollment createdEnrollment = enrollmentApplicationService.createEnrollment(enrollment);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(enrollmentDtoMapper.toResponse(createdEnrollment));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> getEnrollmentById(@PathVariable Long id) {
        log.info("REST request to get enrollment by id: {}", id);
        Enrollment enrollment = enrollmentApplicationService.getEnrollmentById(id);
        return ResponseEntity.ok(enrollmentDtoMapper.toResponse(enrollment));
    }

    @GetMapping(params = "userId")
    public ResponseEntity<List<EnrollmentResponse>> getEnrollmentsByUserId(@RequestParam Long userId) {
        log.info("REST request to get enrollments for user id: {}", userId);
        List<Enrollment> enrollments = enrollmentApplicationService.getEnrollmentsByUserId(userId);
        return ResponseEntity.ok(enrollmentDtoMapper.toResponseList(enrollments));
    }
}
