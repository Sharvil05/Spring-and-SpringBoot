package com.example.DTO_and_Validation_Practice.service;

import com.example.DTO_and_Validation_Practice.dto.*;
import com.example.DTO_and_Validation_Practice.entity.Employee;
import com.example.DTO_and_Validation_Practice.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    //1. CREATE

    public Create_EmployeeResponseDTO createEmployee (Create_EmployeeRequestDTO dto){

        //DTO to Entity
        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setAge(dto.getAge());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(dto.getDepartment());

        // Save Entity\\

        Employee savedEmployee = employeeRepository.save(employee);


        // Entity to Response

        Create_EmployeeResponseDTO response = new Create_EmployeeResponseDTO();

        response.setId(savedEmployee.getId());
        response.setName(savedEmployee.getName());
        response.setEmail(savedEmployee.getEmail());
        response.setAge(savedEmployee.getAge());
        response.setSalary(savedEmployee.getSalary());
        response.setDepartment(savedEmployee.getDepartment());
        response.setMessage("Employee Created Successfully");

        return response;
    }


    // 2.READ

    public Get_EmployeeResponseDTO findEmployee(Long id){

        Employee oldEmp = employeeRepository.findByIdAndDeletedFalse(id).orElse(null);


        if(oldEmp!=null){

            Get_EmployeeResponseDTO response = new Get_EmployeeResponseDTO();

            response.setId(oldEmp.getId());
            response.setName(oldEmp.getName());
            response.setEmail(oldEmp.getEmail());
            response.setAge(oldEmp.getAge());
            response.setSalary(oldEmp.getSalary());
            response.setDepartment(oldEmp.getDepartment());

            return  response;

        }
        return null;
    }

    // GET ALL EMPLOYEES

    public List<Get_EmployeeResponseDTO> getAllEmployees() {

        List<Employee> employees = employeeRepository.findByDeletedFalse();

        List<Get_EmployeeResponseDTO> responseList = new ArrayList<>();

        for (Employee emp : employees) {

            Get_EmployeeResponseDTO response = new Get_EmployeeResponseDTO();

            response.setId(emp.getId());
            response.setName(emp.getName());
            response.setEmail(emp.getEmail());
            response.setAge(emp.getAge());
            response.setSalary(emp.getSalary());
            response.setDepartment(emp.getDepartment());

            responseList.add(response);
        }

        return responseList;
    }




    //3.UPDATE

    public Update_EmployeeResponseDTO updateEmployee(Long id, Update_EmployeeRequestDTO dto){

        Employee employee = employeeRepository.findByIdAndDeletedFalse(id).orElse(null);


        if(employee==null){
            return  null;
        }

        employee.setName(dto.getName());
        employee.setAge(dto.getAge());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(dto.getDepartment());


        Employee updatedEmployee = employeeRepository.save(employee);

        Update_EmployeeResponseDTO response = new Update_EmployeeResponseDTO();

        response.setName(updatedEmployee.getName());
        employee.setAge(dto.getAge());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(dto.getDepartment());
        response.setMessage("Employee Updated Successfully");

        return response;
    }




    //4.DELETE

    public  boolean deleteEmployee(Long id){

        Employee employee = employeeRepository.findByIdAndDeletedFalse(id).orElse(null);

        if(employee==null){
            return false;
        }

        employee.setDeleted(true);
        employeeRepository.save(employee);

        return true;
    }


}
