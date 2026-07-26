package com.LearningSpringBood11.EmployeeManagementSystem.controller;

import com.LearningSpringBood11.EmployeeManagementSystem.entity.Employee;
import com.LearningSpringBood11.EmployeeManagementSystem.model.EmployeeaddRequest;
import com.LearningSpringBood11.EmployeeManagementSystem.model.EmployeeaddResponse;
import com.LearningSpringBood11.EmployeeManagementSystem.service.Employeeservice;
import org.hibernate.Remove;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private Employeeservice service;

    @GetMapping("/check")
    public String check() {
        return "server is running..."
                ;
    }

    @PostMapping("/add") // create
    public EmployeeaddResponse addEmployee(@RequestBody EmployeeaddRequest data) {
        return service.addEmployee(data);

    }

    @GetMapping("/all") // fatch
    public List<EmployeeaddResponse> getAllEmployee() {

        return service.getAllEmployees();
    }

    @GetMapping("/employeeId/{employeeId}") // search Id
    public EmployeeaddResponse getEmployeeById(@PathVariable Long employeeId) {
        return service.getEmployee(employeeId);
    }

    @GetMapping("/dept/{department}") //search department
    public List<Employee> getAllEmployeesByDepartment( @PathVariable String department) {
        return service.getAllEmployeesofDepartment(department);
    }

    @PutMapping("/update/{employee_Id}") // update data
    public  Employee updateEmployee(@RequestBody EmployeeaddRequest request,@PathVariable("employee_Id") Long employee_Id){
        return service.updateEmployee(request,employee_Id);
    }

    // delete data
    @DeleteMapping("/delete/{employee_Id}")
    public Map<String, String> deleteEmployee(@PathVariable Long employee_Id){
        service.removeEmployee(employee_Id);

        return Map.of("status", "Employee has been deleted");
    }

    @DeleteMapping("/delete/all")
    public Map<String , String> deleteAll(){
        service.removeAllEmployee();

        return Map.of("status" , " All Employee has been deleted");
    }
}