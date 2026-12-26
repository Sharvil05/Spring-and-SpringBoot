package com.example.SpringBootCRUDProject.repository;

import com.example.SpringBootCRUDProject.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByIsDeletedFalse();

    Optional<Student> findByIdAndIsDeletedFalse(int id);

}