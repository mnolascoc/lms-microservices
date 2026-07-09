package com.tecsup.lms.enrollment.application.usecase;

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

import com.tecsup.lms.enrollment.domain.exception.EnrollmentNotFoundException;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.model.EnrollmentStatusEnum;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;

@ExtendWith(MockitoExtension.class)
class GetEnrollmentByIdUseCaseTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @InjectMocks
    private GetEnrollmentByIdUseCase getEnrollmentByIdUseCase;

    @Test
    void shouldReturnEnrollmentWhenFound() {
        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .userId(10L)
                .courseId(20L)
                .status(EnrollmentStatusEnum.PENDING_PAYMENT)
                .build();
        when(enrollmentRepository.findById(1L)).thenReturn(Optional.of(enrollment));

        Enrollment result = getEnrollmentByIdUseCase.execute(1L);

        assertEquals(enrollment, result);
        verify(enrollmentRepository).findById(1L);
    }

    @Test
    void shouldThrowWhenEnrollmentDoesNotExist() {
        when(enrollmentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EnrollmentNotFoundException.class, () -> getEnrollmentByIdUseCase.execute(99L));
        verify(enrollmentRepository).findById(99L);
    }
}
