package com.tecsup.lms.courses.domain.repository;

import java.util.List;
import java.util.Optional;

import com.tecsup.lms.courses.domain.model.Course;

public interface CourseRepository {

    List<Course> findAll();

    Optional<Course> findById(Long id);

    Course save(Course course);

    Course publish(Long id);
}
