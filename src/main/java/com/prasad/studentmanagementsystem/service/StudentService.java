package com.prasad.studentmanagementsystem.service;

import com.prasad.studentmanagementsystem.dto.StudentRequestDTO;
import com.prasad.studentmanagementsystem.dto.StudentResponseDTO;
import com.prasad.studentmanagementsystem.enums.Status;

import java.util.List;

public interface StudentService {

    StudentResponseDTO createStudent(StudentRequestDTO requestDTO);

    StudentResponseDTO getStudentById(Long id);

    StudentResponseDTO getStudentByRegistrationNumber(String registrationNumber);

    List<StudentResponseDTO> getAllStudents();

    List<StudentResponseDTO> searchStudentsByName(String name);

    List<StudentResponseDTO> getStudentsByStatus(Status status);

    List<StudentResponseDTO> getStudentsByCourse(String course);

    StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO);

    StudentResponseDTO updateStudentStatus(Long id, Status status);

    void deleteStudent(Long id);

    void deactivateStudentById(Long id);

    void activateStudentById(Long id);

    long getStudentCount();

}