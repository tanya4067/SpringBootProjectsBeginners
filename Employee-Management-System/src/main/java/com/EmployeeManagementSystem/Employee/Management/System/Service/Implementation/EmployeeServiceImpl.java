package com.EmployeeManagementSystem.Employee.Management.System.Service.Implementation;

import com.EmployeeManagementSystem.Employee.Management.System.DTO.EmployeeDTO;
import com.EmployeeManagementSystem.Employee.Management.System.Repoistories.EmployeeInterface;
import com.EmployeeManagementSystem.Employee.Management.System.Service.EmployeeService;
import com.EmployeeManagementSystem.Employee.Management.System.Entity.employeeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeInterface employeeInterface;

    // ✅ Constructor-based injection
    @Autowired
    public EmployeeServiceImpl(EmployeeInterface employeeInterface) {
        this.employeeInterface = employeeInterface;
    }

    @Override
    public void createEmployeeDTO(EmployeeDTO employeeDTO) {
        employeeEntity employee = new employeeEntity();
        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());

        employeeEntity saved = employeeInterface.save(employee);

    }
    @Override
    public Iterable<employeeEntity> getAllEmployees()
    {
        List<employeeEntity> employeeList = employeeInterface.findAll();
        return(employeeList);
    }

    @Override
    public Optional<employeeEntity> getEmployeeById(Long id)
    {
        Optional<employeeEntity> employeeListById = employeeInterface.findById(id);
        return(employeeListById);
    }

    @Override
    public void updateEmployeeDetails(Long id, EmployeeDTO updatedEmployeeDTO)
    {
        employeeEntity employee= employeeInterface.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Not Found")
        );
        employee.setFirstName(updatedEmployeeDTO.getFirstName());
        employee.setLastName(updatedEmployeeDTO.getLastName());
        employee.setEmail(updatedEmployeeDTO.getEmail());

        employeeInterface.save(employee);
    }

    @Override
    public void deleteEMployee(Long id)
    {
        employeeInterface.deleteById(id);
    }

}
