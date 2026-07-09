package com.tecsup.lms.courses.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tecsup.lms.courses.infraestructure.persistence.entity.CourseEntity;

public interface JpaCourseRepository extends JpaRepository<CourseEntity, Long> {

    Optional<CourseEntity> findById(Long id);

    List<CourseEntity> findAll();

    CourseEntity save(CourseEntity courseEntity);

}
