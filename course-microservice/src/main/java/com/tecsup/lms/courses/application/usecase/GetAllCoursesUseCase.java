package com.tecsup.lms.courses.application.usecase;

import java.util.List;

import org.springframework.stereotype.Component;

import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.domain.repository.CourseRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetAllCoursesUseCase {
    private final CourseRepository courseRepository;

    public List<Course> execute() {
        log.debug("Executing GetAllCoursesUseCase");

        return courseRepository.findAll();
    }
}
