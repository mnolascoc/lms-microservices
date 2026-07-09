package com.tecsup.lms.enrollment.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;
import com.tecsup.lms.enrollment.infrastructure.persistence.mapper.EnrollmentPersistenceMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class EnrollmentRepositoryImpl implements EnrollmentRepository {

    private final JpaEnrollmentRepository jpaEnrollmentRepository;
    private final EnrollmentPersistenceMapper mapper;

    @Override
    public Optional<Enrollment> findById(Long id) {
        log.debug("Finding enrollment by id: {}", id);
        return jpaEnrollmentRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Enrollment> findByUserId(Long userId) {
        log.debug("Finding enrollments by user id: {}", userId);
        return mapper.toDomainList(jpaEnrollmentRepository.findByUserId(userId));
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        log.debug("Saving enrollment: {}", enrollment);
        return mapper.toDomain(jpaEnrollmentRepository.save(mapper.toEntity(enrollment)));
    }
}
