package com.prasad.studentmanagementsystem.controller;

import com.prasad.studentmanagementsystem.dto.StudentRequestDTO;
import com.prasad.studentmanagementsystem.dto.StudentResponseDTO;
import com.prasad.studentmanagementsystem.enums.Status;
import com.prasad.studentmanagementsystem.response.ApiResponse;
import com.prasad.studentmanagementsystem.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponseDTO>> createStudent(@Valid @RequestBody StudentRequestDTO requestDTO){
        StudentResponseDTO savedStudent= studentService.createStudent(requestDTO);
        ApiResponse<StudentResponseDTO> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.CREATED.value(),
                "Student created successfully",
                savedStudent
        );
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> updateStudent(@PathVariable Long id,@Valid @RequestBody StudentRequestDTO requestDTO){
        StudentResponseDTO updatedStudent= studentService.updateStudent(id,requestDTO);
        ApiResponse<StudentResponseDTO> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Student updated successfully.",
                updatedStudent

        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
@GetMapping()
    public ResponseEntity<ApiResponse<
            List<StudentResponseDTO>>> getAllStudents(){
        List<StudentResponseDTO> students=studentService.getAllStudents();
        ApiResponse<List<StudentResponseDTO>> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Student fetched successfully.",
                students
        );
    return ResponseEntity.status(HttpStatus.OK).body(response);
}
@GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getStudentById(@PathVariable Long id){
        StudentResponseDTO student= studentService.getStudentById(id);
    ApiResponse<StudentResponseDTO> response=new ApiResponse<>(
            LocalDateTime.now(),
            HttpStatus.OK.value(),
            "Student fetched successfully.",
            student

    );
        return ResponseEntity.ok(response);
}
@DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudentById(@PathVariable Long id){
        studentService.deleteStudent(id);
    ApiResponse<Void> response=new ApiResponse<>(
            LocalDateTime.now(),
            HttpStatus.OK.value(),
            "Student deleted successfully.",
            null

    );
        return ResponseEntity.ok(response);
}
@GetMapping("/reg/{registrationNumber}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getByRegistrationNumber(@PathVariable String registrationNumber){
        StudentResponseDTO student=studentService.getStudentByRegistrationNumber(registrationNumber);
        ApiResponse<StudentResponseDTO> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Student fetched successfully.",
                student
        );
        return ResponseEntity.ok(response);
}
@GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<List<StudentResponseDTO>>> getByName(@PathVariable String name){
        List<StudentResponseDTO> student=studentService.searchStudentsByName(name);
        ApiResponse<List<StudentResponseDTO>> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Students fetched successfully by name.",
                student
        );
        return ResponseEntity.ok(response);
}@GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<StudentResponseDTO>>> getByStatus(@PathVariable String status){
        Status enumStatus=Status.valueOf(status.toUpperCase());
        List<StudentResponseDTO> student=studentService.getStudentsByStatus(enumStatus);
        ApiResponse<List<StudentResponseDTO>> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Students fetched successfully by status.",
                student
        );
        return ResponseEntity.ok(response);
}
@PatchMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> deactivateStudentById(@PathVariable Long id){
       studentService.deactivateStudentById(id);
        ApiResponse<Void> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Student deactivated successfully.",
                null
        );
return ResponseEntity.ok(null);


}
@PatchMapping("/activate/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> activateStudentById(@PathVariable Long id){
       studentService.activateStudentById(id);
        ApiResponse<Void> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Student deactivated successfully.",
                null
        );
return ResponseEntity.ok(null);


}
@GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> countStudents(){
        long count=studentService.getStudentCount();
        ApiResponse<Long> response=new ApiResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Total students count",
                count
        );
        return ResponseEntity.ok(response);
}

}
