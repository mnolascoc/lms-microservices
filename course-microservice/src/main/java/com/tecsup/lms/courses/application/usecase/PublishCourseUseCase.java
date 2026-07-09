package com.tecsup.lms.courses.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.domain.repository.CourseRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class PublishCourseUseCase {

    private final CourseRepository courseRepository;

    public Course execute(Long id) {
        log.debug("Executing PublishCourseUseCase for course with id: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));
        course.publish();
        return courseRepository.save(course);
    }
}
