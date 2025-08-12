package com.EmployeeManagementSystem.Employee.Management.System.Controller;

import com.EmployeeManagementSystem.Employee.Management.System.DTO.EmployeeDTO;
import com.EmployeeManagementSystem.Employee.Management.System.Entity.employeeEntity;
import com.EmployeeManagementSystem.Employee.Management.System.Service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@AllArgsConstructor
@RestController //This class is capable of handling REST API requests
@RequestMapping("/api/employee")
public class EmployeeController {
    private EmployeeService employeeService;
    @PostMapping
    public void createEmployee (@RequestBody EmployeeDTO employeeDTO)
    {
        employeeService.createEmployeeDTO(employeeDTO);
    }

    @GetMapping
    public Iterable<employeeEntity> getEmployeeDetails()
    {
        Iterable<employeeEntity> employeeList=employeeService.getAllEmployees();
        return(employeeList);
    }

    @GetMapping("/{id}")
    public Optional<employeeEntity> getEmployeeById(@PathVariable("id") Long employeeId)
    {
        Optional<employeeEntity> employeeListById=employeeService.getEmployeeById(employeeId);
        return(employeeListById);
    }

    @PutMapping("/{id}")
    public void updateEmployeeDetails(@PathVariable("id") Long employeeId,@RequestBody EmployeeDTO employeeDTO)
    {
        employeeService.updateEmployeeDetails(employeeId,employeeDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployeeById(@PathVariable("id") Long employeeId)
    {
        employeeService.deleteEMployee(employeeId);
    }


}
