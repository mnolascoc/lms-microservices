package com.tecsup.lms.courses.infraestructure.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.infraestructure.web.dto.CourseResponse;
import com.tecsup.lms.courses.infraestructure.web.dto.CreateCourseRequest;

@Mapper(componentModel = "spring")
public interface CourseDtoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "published", ignore = true)
    Course toDomain(CreateCourseRequest request);

    CourseResponse toResponse(Course course);

    List<CourseResponse> toResponseList(List<Course> courses);
}
