package com.tecsup.lms.courses.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.domain.repository.CourseRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreateCourseUseCase {

    private final CourseRepository courseRepository;

    public Course execute(Course course) {
        log.debug("Executing CreateCourseUseCase for course: {}", course.getTitle());

        // validar course data

        return courseRepository.save(course);
    }

}
