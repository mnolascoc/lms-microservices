package com.tecsup.lms.courses.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tecsup.lms.courses.application.usecase.CreateCourseUseCase;
import com.tecsup.lms.courses.application.usecase.GetAllCoursesUseCase;
import com.tecsup.lms.courses.application.usecase.GetCourseByIdUseCase;
import com.tecsup.lms.courses.application.usecase.PublishCourseUseCase;
import com.tecsup.lms.courses.domain.model.Course;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseApplicationService {

    private final CreateCourseUseCase createCourseUseCase;
    private final GetCourseByIdUseCase getCourseByIdUseCase;
    private final GetAllCoursesUseCase getAllCoursesUseCase;
    private final PublishCourseUseCase publishCourseUseCase;

    @Transactional
    public Course createCourse(Course course) {
        return createCourseUseCase.execute(course);
    }

    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return getCourseByIdUseCase.execute(id);
    }

    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return getAllCoursesUseCase.execute();
    }

    @Transactional
    public Course publishCourse(Long id) {
        return publishCourseUseCase.execute(id);
    }

}
