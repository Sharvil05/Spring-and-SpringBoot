
package com.example.SpringBootCRUDProject.service;

import com.example.SpringBootCRUDProject.entity.Student;
import com.example.SpringBootCRUDProject.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // 1. CREATE
    public Student saveStudent(Student student) {

        student.setDeleted(false);

        return studentRepository.save(student);
    }

    // 2. READ ALL
    public List<Student> getAllRecord() {

        return studentRepository.findByIsDeletedFalse();
    }

    // 3. READ BY ID
    public Student getRecordByID(int id) {

        return studentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElse(null);
    }

    // 4. UPDATE
    public Student updateStudent(int id, Student student) {

        Student existStudent = studentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElse(null);

        if (existStudent != null) {

            existStudent.setName(student.getName());
            existStudent.setEmail(student.getEmail());
            existStudent.setCourse(student.getCourse());

            return studentRepository.save(existStudent);
        }

        return null;
    }

    // 5. SOFT DELETE
    public void deleteStudent(int id) {

        Student student = studentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElse(null);

        if (student != null) {

            student.setDeleted(true);

            studentRepository.save(student);
        }
    }
}
