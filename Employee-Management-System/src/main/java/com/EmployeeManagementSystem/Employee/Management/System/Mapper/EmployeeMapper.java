package com.EmployeeManagementSystem.Employee.Management.System.Mapper;

import com.EmployeeManagementSystem.Employee.Management.System.DTO.EmployeeDTO;
import com.EmployeeManagementSystem.Employee.Management.System.Entity.employeeEntity;
import com.EmployeeManagementSystem.Employee.Management.System.Repoistories.EmployeeInterface;

//It is used to map EmployeeEntity to EmployeeDTO
//And also to map EmployeeDTO to EmployeeEntity
public class EmployeeMapper {
    public static EmployeeDTO mapToEmployeeDto(employeeEntity employeeEntity)
    {
        return(new EmployeeDTO(employeeEntity.getId(),
                employeeEntity.getFirstName(),
                employeeEntity.getLastName(),
                employeeEntity.getEmail()));
    }
    public static employeeEntity mapToEmployeeEntity(EmployeeDTO EmployeeDTO)
    {
        return(new employeeEntity(EmployeeDTO.getId(),
                EmployeeDTO.getFirstName(),
                EmployeeDTO.getLastName(),
                EmployeeDTO.getEmail()));
    }
}
