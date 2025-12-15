package com.dawan.medical_api.repository;

import java.util.Optional;

import com.dawan.medical_api.entity.User;

public interface UserRepository extends GenericRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
