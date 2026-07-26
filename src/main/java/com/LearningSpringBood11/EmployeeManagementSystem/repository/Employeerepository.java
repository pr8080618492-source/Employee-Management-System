package com.LearningSpringBood11.EmployeeManagementSystem.repository;

import com.LearningSpringBood11.EmployeeManagementSystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Employeerepository extends JpaRepository<Employee,Long> {

    List<Employee> findByDepartment(String department);
}
