package com.example.EmployeeApplication.service;

import com.example.EmployeeApplication.entity.Employee;
import com.example.EmployeeApplication.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    //1. Create

    public Employee saveEmployee(Employee employee){
        employee.setDeleted(false);
        return employeeRepository.save(employee);
    }

    // 2. Read ALL

    public List<Employee> getAllEmployee(){
        return employeeRepository.findByIsDeletedFalse();

    }

    // 3.Read by ID

    public Employee getEmployeeById(int id){
        return employeeRepository.findByIdAndIsDeletedFalse(id).orElse(null);
    }


    // 4. Update

    public Employee updateEmployee(int id, Employee employee){
        Employee oldEmployee = employeeRepository.findByIdAndIsDeletedFalse(id).orElse(null);
        if(oldEmployee!=null){
            oldEmployee.setName(employee.getName());
            oldEmployee.setEmail(employee.getEmail());
            oldEmployee.setDepartment(employee.getDepartment());
            oldEmployee.setSalary(employee.getSalary());
            return employeeRepository.save(oldEmployee);
        }
        return null;
    }

    // 5.Soft Delete

    public void deleteEmployee(int id){
        Employee employee = employeeRepository.findByIdAndIsDeletedFalse(id).orElse(null);
        if(employee!=null){
            employee.setDeleted(true);
            employeeRepository.save(employee);
        }
    }
}
