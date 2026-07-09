package com.tecsup.lms.courses.infraestructure.web.controler;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tecsup.lms.courses.application.service.CourseApplicationService;
import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.infraestructure.web.dto.CourseResponse;
import com.tecsup.lms.courses.infraestructure.web.dto.CreateCourseRequest;
import com.tecsup.lms.courses.infraestructure.web.mapper.CourseDtoMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    private final CourseApplicationService courseApplicationService;
    private final CourseDtoMapper courseDtoMapper;

    @GetMapping
    public ResponseEntity<List<CourseResponse>> getAllCourses() {
        log.info("REST request to get all courses");
        List<Course> courses = courseApplicationService.getAllCourses();
        return ResponseEntity.ok(courseDtoMapper.toResponseList(courses));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourseById(@PathVariable Long id) {
        log.info("REST request to get course by id: {}", id);
        Course course = courseApplicationService.getCourseById(id);
        return ResponseEntity.ok(courseDtoMapper.toResponse(course));
    }

    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        log.info("REST request to create course: {}", request.getTitle());
        Course course = courseDtoMapper.toDomain(request);
        Course createdCourse = courseApplicationService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseDtoMapper.toResponse(createdCourse));
    }

    @PostMapping("/{id}/publish")
    public ResponseEntity<CourseResponse> publishCourse(@PathVariable Long id) {
        log.info("REST request to publish course with id: {}", id);
        Course publishedCourse = courseApplicationService.publishCourse(id);
        return ResponseEntity.ok(courseDtoMapper.toResponse(publishedCourse));

    }
}
