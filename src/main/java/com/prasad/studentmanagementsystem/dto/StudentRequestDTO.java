package com.prasad.studentmanagementsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor // default constructor
public class StudentRequestDTO {
    @NotBlank(message = "Name is required.")
    private String name;
    @NotBlank(message = "Email is required.")
    @Email(message = "Invalid email format.")
    private String email;
    @NotBlank(message = "Country code is required.")
    private String countryCode;
    @NotBlank(message = "Phone is required.")
    @Pattern(regexp = "^[0-9]{6,15}$", message = "Phone must contain 6 to 15 digits.")
    private String phone;
    @NotBlank(message = "Course is required.")
    private String course;

    private LocalDate dob;
    private String address;
    private String gender;
    private String city;


}
