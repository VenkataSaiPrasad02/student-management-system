package com.prasad.studentmanagementsystem.service;

import com.prasad.studentmanagementsystem.dto.StudentRequestDTO;
import com.prasad.studentmanagementsystem.dto.StudentResponseDTO;
import com.prasad.studentmanagementsystem.entity.Student;
import com.prasad.studentmanagementsystem.enums.Status;
import com.prasad.studentmanagementsystem.exception.DuplicateResourceException;
import com.prasad.studentmanagementsystem.exception.ResourceNotFoundException;
import com.prasad.studentmanagementsystem.mapper.StudentMapper;
import com.prasad.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository ;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentResponseDTO createStudent(StudentRequestDTO requestDTO) {
        if (studentRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists.");
        }
        if(studentRepository.findByPhone(requestDTO.getPhone()).isPresent()){
            throw new DuplicateResourceException("Phone number already exist");
        }
        Student student = StudentMapper.toEntity(requestDTO);

        long count = studentRepository.count() + 1;
        student.setRegistrationNumber("STU" + String.format("%03d", count));

        if (student.getStatus() == null) {
            student.setStatus(Status.ACTIVE);
        }
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.toDTO(savedStudent);
    }

    @Override
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return StudentMapper.toDTO(student);
    }
    @Override
    public StudentResponseDTO getStudentByRegistrationNumber(String registrationNumber) {
        Student students = studentRepository.findByRegistrationNumber(registrationNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with registration number:" + registrationNumber));
        return StudentMapper.toDTO(students);
    }
    @Override
    public List<StudentResponseDTO> searchStudentsByName(String name) {
       List<Student> students=studentRepository.findByNameContainingIgnoreCase(name);
       return students.stream()
               .map(StudentMapper::toDTO)
               .toList();

    }
    @Override
    public List<StudentResponseDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
       return students.stream().filter(s -> s.getStatus() == Status.ACTIVE)
        .map(StudentMapper::toDTO).toList();

    }



    @Override
    public List<StudentResponseDTO> getStudentsByStatus(Status status) {
       List<Student> students=studentRepository.findByStatus(status);
        return students.stream()
                .map(StudentMapper::toDTO)
                .toList();
    }

    @Override
    public List<StudentResponseDTO> getStudentsByCourse(String course) {
        List<Student> students=studentRepository.findByCourseIgnoreCase(course);
        return students.stream()
                .map(StudentMapper::toDTO)
                .toList();
    }


    @Override
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not Found with id:" + id));
        //check duplicate email
        studentRepository.findByEmail(requestDTO.getEmail())
                        .filter(s->!s.getId().equals(id))
                                .ifPresent(s->{throw new DuplicateResourceException("Email already Exist.");});
        studentRepository.findByPhone(requestDTO.getPhone())
                        .filter(s->!s.getId().equals(id))
                                .ifPresent(s->{throw new DuplicateResourceException("Phone already exists.");});
        existingStudent.setName(requestDTO.getName());
        existingStudent.setCountryCode(requestDTO.getCountryCode());
        existingStudent.setEmail(requestDTO.getEmail());
        existingStudent.setPhone(requestDTO.getPhone());
        existingStudent.setCourse(requestDTO.getCourse());
        existingStudent.setCity(requestDTO.getCity());
        existingStudent.setAddress(requestDTO.getAddress());
        existingStudent.setDob(requestDTO.getDob());

        Student updatedStudent = studentRepository.save(existingStudent);
        return StudentMapper.toDTO(updatedStudent);

    }

    @Override
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Student not found with id:" + id));
       studentRepository.delete(student);
    }

@Override
    public void deactivateStudentById(Long id){
        Student student=studentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student not found with id:"+id));
        student.setStatus(Status.INACTIVE);
        studentRepository.save(student);
}
@Override
    public void activateStudentById(Long id){
        Student student=studentRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Student not found with id:"+id));
        student.setStatus(Status.ACTIVE);
        studentRepository.save(student);
}
@Override
    public long getStudentCount(){
       return studentRepository.count();

}
@Override
    public StudentResponseDTO updateStudentStatus(Long id,Status status){
        Student student=studentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student not found with id:"+id));
        student.setStatus(status);
        Student updatedStudent=studentRepository.save(student);
        return StudentMapper.toDTO(updatedStudent);
}


}
