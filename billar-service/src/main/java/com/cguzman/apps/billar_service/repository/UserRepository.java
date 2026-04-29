package com.cguzman.apps.billar_service.repository;

import com.cguzman.apps.billar_service.model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByName(String name);
}
