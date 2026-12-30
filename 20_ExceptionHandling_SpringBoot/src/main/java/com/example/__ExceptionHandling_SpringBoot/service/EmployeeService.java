package com.example.__ExceptionHandling_SpringBoot.service;




import com.example.__ExceptionHandling_SpringBoot.dto.*;
import com.example.__ExceptionHandling_SpringBoot.entity.Employee;
import com.example.__ExceptionHandling_SpringBoot.exception.DuplicateResourceException;
import com.example.__ExceptionHandling_SpringBoot.exception.ResourceNotFoundException;
import com.example.__ExceptionHandling_SpringBoot.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE EMPLOYEE
    public CreateEmployeeResponseDTO createEmployee(
            CreateEmployeeRequestDTO dto) {

        if(employeeRepository.existsByEmail(dto.getEmail())){

            throw new DuplicateResourceException(
                    "Employee already Exists : "+dto.getEmail()
            );
        }

        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setAge(dto.getAge());

        Employee savedEmployee = employeeRepository.save(employee);

        return new CreateEmployeeResponseDTO(
                savedEmployee.getId(),
                savedEmployee.getName(),
                savedEmployee.getEmail(),
                savedEmployee.getAge()
        );
    }

    // GET ALL EMPLOYEES
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(employee -> new EmployeeResponseDTO(
                        employee.getId(),
                        employee.getName(),
                        employee.getEmail(),
                        employee.getAge()
                ))
                .toList();
    }

    // GET EMPLOYEE BY ID
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Employee Not Found with ID : " +id)
                );
        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getAge()
        );

     }


    // UPDATE EMPLOYEE
    public UpdateEmployeeResponseDTO updateEmployee(
            Long id, UpdateEmployeeRequestDTO dto) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Employee Not Found with ID: "+id)
                        );
        if (employeeRepository.existsByEmailAndIdNot(
                dto.getEmail(), id)) {

            throw new DuplicateResourceException(
                    "Email already exists: " + dto.getEmail()
            );
        }


        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setAge(dto.getAge());

        Employee updatedEmployee = employeeRepository.save(employee);

        return new UpdateEmployeeResponseDTO(
                updatedEmployee.getId(),
                updatedEmployee.getName(),
                updatedEmployee.getEmail(),
                updatedEmployee.getAge()
        );
    }

    // DELETE EMPLOYEE
    public String deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Employee Not found with ID : "+id));


        employeeRepository.delete(employee);

        return "Employee deleted successfully";
    }
}