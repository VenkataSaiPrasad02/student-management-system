package com.prasad.studentmanagementsystem.mapper;

import com.prasad.studentmanagementsystem.dto.StudentRequestDTO;
import com.prasad.studentmanagementsystem.dto.StudentResponseDTO;
import com.prasad.studentmanagementsystem.entity.Student;

public class StudentMapper {
    public static Student toEntity(StudentRequestDTO dto){
        Student student=new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCountryCode(dto.getCountryCode());
        student.setPhone(dto.getPhone());
        student.setCourse(dto.getCourse());
        student.setDob(dto.getDob());
        student.setAddress(dto.getAddress());
        student.setGender(dto.getGender());
        student.setCity(dto.getCity());
        return student;
    }
    public static StudentResponseDTO toDTO(Student student){
        StudentResponseDTO dto=new StudentResponseDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setRegistrationNumber(student.getRegistrationNumber());
        dto.setEmail(student.getEmail());
     dto.setFullPhone(formatPhone(student.getCountryCode(),student.getPhone()));
        dto.setCourse(student.getCourse());
        dto.setStatus(student.getStatus().name());
        dto.setDob(student.getDob());
        dto.setAddress(student.getAddress());
        dto.setGender(student.getGender());
        dto.setCity(student.getCity());

        return dto;
    }
    public static String formatPhone(String countryCode,String phone){
        if (phone!=null && phone.length()==10) {
            return countryCode+" "+phone.substring(0,5)+" "+phone.substring(5);
        }
        return countryCode+" "+phone;
    }
}
