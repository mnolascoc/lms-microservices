package com.tecsup.lms.user.domain.repository;

import java.util.Optional;

import com.tecsup.lms.user.domain.model.User;

public interface UserRepository {

    Optional<User> findById(Long id);
}
