package com.example.EmployeeApplication.controller;

import com.example.EmployeeApplication.entity.Employee;
import com.example.EmployeeApplication.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    //1. POST

    @PostMapping
    public Employee saveEmployee(
            @RequestBody Employee employee
    ){

        return employeeService.saveEmployee(employee);
    }

    //2.GET

    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployee();
    }

    //3.GET by ID

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeByID(@PathVariable int id){

        Employee employee = employeeService.getEmployeeById(id);

        if(employee==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(employee);
    }

    //4. UPDATE- PUT

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody Employee employee){

        Employee updateEmployee = employeeService.updateEmployee(id,employee);

        if(updateEmployee==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updateEmployee);
    }


    // 5.Soft Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id){

        Employee employee = employeeService.getEmployeeById(id);

        if(employee==null){
            return ResponseEntity.notFound().build();
        }
        employeeService.deleteEmployee(id);

        return ResponseEntity.ok("Employee deleted Sucessfully");
    }


}
