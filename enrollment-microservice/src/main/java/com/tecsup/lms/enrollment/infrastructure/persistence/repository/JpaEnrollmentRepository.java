package com.tecsup.lms.enrollment.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tecsup.lms.enrollment.infrastructure.persistence.entity.EnrollmentEntity;

public interface JpaEnrollmentRepository extends JpaRepository<EnrollmentEntity, Long> {

    Optional<EnrollmentEntity> findById(Long id);

    List<EnrollmentEntity> findByUserId(Long userId);

    EnrollmentEntity save(EnrollmentEntity enrollmentEntity);
}
