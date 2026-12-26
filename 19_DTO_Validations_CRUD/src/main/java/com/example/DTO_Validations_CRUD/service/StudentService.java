package com.example.DTO_Validations_CRUD.service;

import com.example.DTO_Validations_CRUD.dto.*;
import com.example.DTO_Validations_CRUD.entity.Student;
import com.example.DTO_Validations_CRUD.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE STUDENT

    public Create_StudentResponseDTO createStudent(
            Create_StudentRequestDTO requestDTO) {

        Student student = mapToEntity(requestDTO);

        student.setCreateAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(student);

        return mapToDTO(savedStudent);
    }

    // GET STUDENT BY ID

    public Student getStudent(Long id) {

        Optional<Student> studentResp =
                studentRepository.findByIdAndDeletedIsFalse(id);

        if (studentResp.isPresent()) {
            return studentResp.get();
        }

        return null;
    }

    // GET ALL STUDENTS

    public List<Student> getAllStudent() {

        return studentRepository.findByDeletedIsFalse();
    }

    // UPDATE STUDENT

    public Update_StudentResponseDTO updateStudent(
            Long id, Update_StudentRequestDTO requestDTO) {

        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(requestDTO.getName());
        studentToSave.setAge(requestDTO.getAge());
        studentToSave.setRollNo(requestDTO.getRollNo());
        studentToSave.setSubject(requestDTO.getSubject());

        studentToSave.setUpdatedAt(LocalDateTime.now());

        Student savedStudent =
                studentRepository.save(studentToSave);

        return mapToUpdateDTO(savedStudent);
    }

    // HARD DELETE

    public Boolean deleteStudent(Long id) {

        Boolean isStudent = studentRepository.existsById(id);

        if (!isStudent) {
            return false;
        }

        studentRepository.deleteById(id);

        return true;
    }

    // SOFT DELETE

    public Boolean deleteStudentSoftly(Long id) {

        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()) {
            return false;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);
        studentToSave.setUpdatedAt(LocalDateTime.now());

        studentRepository.save(studentToSave);

        return true;
    }

    // REQUEST DTO TO ENTITY

    private Student mapToEntity(
            Create_StudentRequestDTO requestDTO) {

        Student student = new Student();

        student.setName(requestDTO.getName());
        student.setAge(requestDTO.getAge());
        student.setEmail(requestDTO.getEmail());
        student.setRollNo(requestDTO.getRollNo());
        student.setSubject(requestDTO.getSubject());

        student.setDeleted(false);

        return student;
    }

    // ENTITY TO CREATE RESPONSE DTO

    private Create_StudentResponseDTO mapToDTO(
            Student student) {

        Create_StudentResponseDTO responseDTO =
                new Create_StudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSubject(student.getSubject());

        responseDTO.setMessage("Student saved successfully");

        responseDTO.setCreateAt(student.getCreateAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());

        return responseDTO;
    }

    // ENTITY TO UPDATE RESPONSE DTO

    private Update_StudentResponseDTO mapToUpdateDTO(
            Student student) {

        Update_StudentResponseDTO responseDTO =
                new Update_StudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSubject(student.getSubject());

        responseDTO.setMessage("Student updated successfully");
        responseDTO.setUpdatedAt(student.getUpdatedAt());

        return responseDTO;
    }
}