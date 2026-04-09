package com.prasad.studentmanagementsystem.entity;

import com.prasad.studentmanagementsystem.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "registration_number",nullable = false,unique = true)
    private String registrationNumber;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String countryCode;
    @Column(nullable = false, unique = true)
    private String phone;
    @Column(nullable = false)
    private String course;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    private String city;
    private String address;
    private String gender;
    private LocalDate dob;
    @CreationTimestamp
    @Column(name = "created_at",nullable = false,updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
