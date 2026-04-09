package com.prasad.studentmanagementsystem.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StudentResponseDTO {
    private Long id;
    private String name;
    private String registrationNumber;
    private String email;
    private String fullPhone;
    private String course;
    private String status;
    private LocalDate dob;
    private String address;
    private String gender;
    private String city;
}
