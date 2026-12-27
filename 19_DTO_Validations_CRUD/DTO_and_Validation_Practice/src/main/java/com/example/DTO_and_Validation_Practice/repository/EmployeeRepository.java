package com.example.DTO_and_Validation_Practice.repository;

import com.example.DTO_and_Validation_Practice.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Get all active employees
    List<Employee> findByDeletedFalse();

    // Get employee by ID and active status
    Optional<Employee> findByIdAndDeletedFalse(Long id);
}