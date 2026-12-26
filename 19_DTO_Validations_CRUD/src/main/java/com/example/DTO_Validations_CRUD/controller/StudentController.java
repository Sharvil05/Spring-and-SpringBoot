package com.example.DTO_Validations_CRUD.controller;

import com.example.DTO_Validations_CRUD.dto.*;
import com.example.DTO_Validations_CRUD.entity.Student;
import com.example.DTO_Validations_CRUD.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE STUDENT

    @PostMapping("/create")
    public ResponseEntity<Create_StudentResponseDTO> createStudent(
            @Valid @RequestBody
            Create_StudentRequestDTO requestDTO) {

        Create_StudentResponseDTO createdStudent =
                studentService.createStudent(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    // GET STUDENT BY ID

    @GetMapping("/get")
    public ResponseEntity<Student> getStudent(
            @RequestParam Long id) {

        Student studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    // GET ALL STUDENTS

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent() {

        List<Student> studentList =
                studentService.getAllStudent();

        return ResponseEntity.ok(studentList);
    }

    // UPDATE STUDENT

    @PutMapping("/update")
    public ResponseEntity<Update_StudentResponseDTO> updateStudent(
            @RequestParam Long id,
            @Valid @RequestBody
            Update_StudentRequestDTO requestDTO) {

        Update_StudentResponseDTO studentResp =
                studentService.updateStudent(id, requestDTO);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    // HARD DELETE

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(
            @RequestParam Long id) {

        Boolean isDeleted = studentService.deleteStudent(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record deleted");
    }

    // SOFT DELETE

    @PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteStudentSoftly(
            @RequestParam Long id) {

        Boolean isDeleted =
                studentService.deleteStudentSoftly(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record soft deleted");
    }
}