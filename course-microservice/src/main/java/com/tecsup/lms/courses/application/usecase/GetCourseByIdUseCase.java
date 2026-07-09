package com.tecsup.lms.courses.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.courses.domain.exception.CourseNotFoundException;
import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.domain.repository.CourseRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetCourseByIdUseCase {

    private final CourseRepository courseRepository;

    public Course execute(Long courseId) {
        log.debug("Executing GetCourseByIdUseCase for course ID: {}", courseId);

        return courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException(courseId));
    }
}
