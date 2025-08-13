package com.springboot.thymeleaf.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.thymeleaf.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}

