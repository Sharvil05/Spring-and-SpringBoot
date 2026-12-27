package com.example.DTO_and_Validation_Practice.controller;

import com.example.DTO_and_Validation_Practice.dto.*;
import com.example.DTO_and_Validation_Practice.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public  EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @PostMapping

    public ResponseEntity<Create_EmployeeResponseDTO> createEmp(
           @Valid @RequestBody Create_EmployeeRequestDTO dto
    ){
        Create_EmployeeResponseDTO response = employeeService.createEmployee(dto);

        return ResponseEntity.status(201).body(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Get_EmployeeResponseDTO> getEmployee(
            @PathVariable Long id
    ){

        Get_EmployeeResponseDTO response = employeeService.findEmployee(id);

        if(response==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Get_EmployeeResponseDTO>> getAllEmployees() {

        List<Get_EmployeeResponseDTO> response =
                employeeService.getAllEmployees();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Update_EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Update_EmployeeRequestDTO dto) {

        Update_EmployeeResponseDTO response =
                employeeService.updateEmployee(id, dto);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {

        boolean deleted = employeeService.deleteEmployee(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Employee Deleted Successfully");
    }



}
