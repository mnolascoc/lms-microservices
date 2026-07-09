package com.tecsup.lms.user.infrastructure.persistence.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import com.tecsup.lms.user.domain.model.User;
import com.tecsup.lms.user.domain.repository.UserRepository;
import com.tecsup.lms.user.infrastructure.persistence.mapper.UserPersistenceMapper;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Slf4j
public class UserRepositoryImpl implements UserRepository {

    private final JpaUserRepository jpaUserRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    @Override
    public Optional<User> findById(Long id) {
        log.debug("Finding user by id: {}", id);
        return jpaUserRepository.findById(id)
                .map(userPersistenceMapper::toDomain);
    }
}
