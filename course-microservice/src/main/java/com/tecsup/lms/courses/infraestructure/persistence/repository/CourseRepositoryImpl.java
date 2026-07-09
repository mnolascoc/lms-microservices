package com.tecsup.lms.courses.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.domain.repository.CourseRepository;
import com.tecsup.lms.courses.infraestructure.persistence.entity.CourseEntity;
import com.tecsup.lms.courses.infraestructure.persistence.mapper.CoursePersistenceMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class CourseRepositoryImpl implements CourseRepository {

    private final JpaCourseRepository jpaProductRepository;
    private final CoursePersistenceMapper mapper;

    @Override
    public List<Course> findAll() {
        log.debug("Finding all courses");
        return mapper.toDomainList(jpaProductRepository.findAll());
    }

    @Override
    public Optional<Course> findById(Long id) {
        log.debug("Finding by id: {}", id);
        return jpaProductRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Course save(Course course) {
        log.debug("Saving course: {}", course);
        return mapper.toDomain(jpaProductRepository.save(mapper.toEntity(course)));
    }

    @Override
    public Course publish(Long id) {
        log.debug("Publishing course with id: {}", id);
        Optional<CourseEntity> optionalCourse = jpaProductRepository.findById(id);
        if (optionalCourse.isPresent()) {
            CourseEntity course = optionalCourse.get();
            course.setPublished(true);
            return mapper.toDomain(jpaProductRepository.save(course));
        } else {
            log.warn("Course with id {} not found", id);
            return null;
        }
    }
}