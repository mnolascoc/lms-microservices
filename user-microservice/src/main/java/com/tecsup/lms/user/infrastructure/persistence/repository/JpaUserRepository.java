package com.tecsup.lms.user.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tecsup.lms.user.infrastructure.persistence.entity.UserEntity;

import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findById(Long id);

}
