package com.aharamOps.aaharaops_backend.repository;

import com.aharamOps.aaharaops_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
