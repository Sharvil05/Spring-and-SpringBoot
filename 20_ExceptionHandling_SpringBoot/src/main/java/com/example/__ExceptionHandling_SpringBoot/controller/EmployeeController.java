package com.example.__ExceptionHandling_SpringBoot.controller;



import com.example.__ExceptionHandling_SpringBoot.dto.*;
import com.example.__ExceptionHandling_SpringBoot.service.EmployeeService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE EMPLOYEE
    @PostMapping
    public ResponseEntity<CreateEmployeeResponseDTO> createEmployee(
            @Valid @RequestBody CreateEmployeeRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(employeeService.createEmployee(dto));
    }

    // GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        EmployeeResponseDTO response =
                employeeService.getEmployeeById(id);

        return ResponseEntity.ok(response);
    }

    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<UpdateEmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEmployeeRequestDTO dto) {

        UpdateEmployeeResponseDTO response =
                employeeService.updateEmployee(id, dto);

        return ResponseEntity.ok(response);
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        String response = employeeService.deleteEmployee(id);


        return ResponseEntity.ok(response);
    }
}