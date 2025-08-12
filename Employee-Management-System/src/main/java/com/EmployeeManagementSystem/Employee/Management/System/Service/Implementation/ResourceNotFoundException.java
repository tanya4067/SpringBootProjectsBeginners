package com.EmployeeManagementSystem.Employee.Management.System.Service.Implementation;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String notFound) {
        super(notFound);
    }
}
