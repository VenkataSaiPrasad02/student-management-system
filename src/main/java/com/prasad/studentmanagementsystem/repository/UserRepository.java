package com.prasad.studentmanagementsystem.repository;

import com.prasad.studentmanagementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findBYUsername(String username);
}
