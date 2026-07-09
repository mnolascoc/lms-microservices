package com.tecsup.lms.enrollment.domain.repository;

import java.util.List;
import java.util.Optional;

import com.tecsup.lms.enrollment.domain.model.Enrollment;

public interface EnrollmentRepository {

    Optional<Enrollment> findById(Long id);

    List<Enrollment> findByUserId(Long userId);

    Enrollment save(Enrollment enrollment);
}
