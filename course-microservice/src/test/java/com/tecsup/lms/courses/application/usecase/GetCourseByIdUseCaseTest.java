package com.tecsup.lms.courses.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tecsup.lms.courses.domain.exception.CourseNotFoundException;
import com.tecsup.lms.courses.domain.model.Course;
import com.tecsup.lms.courses.domain.repository.CourseRepository;

@ExtendWith(MockitoExtension.class)
class GetCourseByIdUseCaseTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private GetCourseByIdUseCase getCourseByIdUseCase;

    @Test
    void shouldReturnCourseWhenFound() {
        Course course = Course.builder().id(1L).title("Spring Boot").build();
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));

        Course result = getCourseByIdUseCase.execute(1L);

        assertEquals(course, result);
        verify(courseRepository).findById(1L);
    }

    @Test
    void shouldThrowWhenCourseDoesNotExist() {
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CourseNotFoundException.class, () -> getCourseByIdUseCase.execute(99L));
        verify(courseRepository).findById(99L);
    }
}
