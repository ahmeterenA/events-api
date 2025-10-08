package com.aerenarslanoglu.eventsapi.user.repository;

import com.aerenarslanoglu.eventsapi.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
