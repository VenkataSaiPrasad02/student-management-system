package com.prasad.studentmanagementsystem.repository;

import com.prasad.studentmanagementsystem.entity.Student;
import com.prasad.studentmanagementsystem.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);

 Optional<Student> findByRegistrationNumber(String registrationNUmber);
List<Student> findByStatus(Status status);

    List<Student> findByCourseIgnoreCase(String course);

    List<Student> findByNameContainingIgnoreCase(String name);

    Optional<Student> findByPhone(String phone);
}
