package com.EmployeeManagementSystem.Employee.Management.System.Repoistories;

import org.springframework.data.jpa.repository.JpaRepository; //generic repoistory

import com.EmployeeManagementSystem.Employee.Management.System.Entity.employeeEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeInterface extends JpaRepository<employeeEntity,Long> {



}
