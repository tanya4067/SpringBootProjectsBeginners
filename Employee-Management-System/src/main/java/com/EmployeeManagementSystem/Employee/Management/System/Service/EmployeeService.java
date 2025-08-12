package com.EmployeeManagementSystem.Employee.Management.System.Service;

import com.EmployeeManagementSystem.Employee.Management.System.DTO.EmployeeDTO;
import com.EmployeeManagementSystem.Employee.Management.System.Entity.employeeEntity;

import java.util.Optional;

public interface EmployeeService {
    void createEmployeeDTO(EmployeeDTO EmployeeDTO);
    Iterable<employeeEntity> getAllEmployees();
    Optional<employeeEntity> getEmployeeById(Long id);
    void updateEmployeeDetails(Long id,EmployeeDTO updatedEmployeeDTO);
    void deleteEMployee(Long id);

}
