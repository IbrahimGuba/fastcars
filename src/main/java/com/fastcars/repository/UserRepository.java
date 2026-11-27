package com.fastcars.repository;

import com.fastcars.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Spring builds both queries from the method names
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}