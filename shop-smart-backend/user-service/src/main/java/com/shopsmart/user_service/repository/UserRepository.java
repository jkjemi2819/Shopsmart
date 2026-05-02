package com.shopsmart.user_service.repository;

import com.shopsmart.user_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmailIgnoreCase(String email);  // 🔥 better

    boolean existsByEmailIgnoreCase(String email);       // 🔥 better
}