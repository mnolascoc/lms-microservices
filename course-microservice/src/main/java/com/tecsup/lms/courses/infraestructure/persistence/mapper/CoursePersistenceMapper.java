package com.tecsup.lms.courses.infraestructure.persistence.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.infraestructure.persistence.entity.CourseEntity;

@Mapper(componentModel = "spring")
public interface CoursePersistenceMapper {

    Course toDomain(CourseEntity entity);

    CourseEntity toEntity(Course product);

    List<Course> toDomainList(List<CourseEntity> entities);
}
