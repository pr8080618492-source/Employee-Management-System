package com.LearningSpringBood11.EmployeeManagementSystem.service;

import com.LearningSpringBood11.EmployeeManagementSystem.entity.Employee;
import com.LearningSpringBood11.EmployeeManagementSystem.model.EmployeeaddRequest;
import com.LearningSpringBood11.EmployeeManagementSystem.model.EmployeeaddResponse;
import com.LearningSpringBood11.EmployeeManagementSystem.repository.Employeerepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.yaml.snakeyaml.events.Event;

import java.util.ArrayList;
import java.util.List;

@Service
public class Employeeservice {

    @Autowired
    private Employeerepository repository;

    public EmployeeaddResponse addEmployee(EmployeeaddRequest request){
        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setDepartment(request.getDepartment());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());


         Employee storeEmployee = repository.save(employee);
         return new EmployeeaddResponse(storeEmployee.getEmployeeId() , storeEmployee.getName());

    }

    public List<EmployeeaddResponse> getAllEmployees() {
      List<Employee> dbEmployee= repository.findAll();
      List<EmployeeaddResponse> Employee = new ArrayList<>();

      for (Employee e : dbEmployee){
          EmployeeaddResponse ear = new EmployeeaddResponse();
          ear.setEmployeeId(e.getEmployeeId());
          ear.setName(e.getName());
          Employee.add(ear);
      }

      return Employee;
    }

    // search Id
    public EmployeeaddResponse getEmployee( Long employeeId){
        if (employeeId==null) return  null;

        Employee dbEmployee = repository.findById(employeeId).orElseThrow(()-> new RuntimeException("Employee not found"));
        return  new EmployeeaddResponse(dbEmployee.getEmployeeId(),dbEmployee.getName()) ;

    }

    // search department
    public List<Employee> getAllEmployeesofDepartment(String department){
        return repository.findByDepartment(department);
    }

    // update data
    public Employee updateEmployee(EmployeeaddRequest request , Long employee_Id){
        if(employee_Id == null || request ==null) return null;

        Employee dbEmployee = repository.findById(employee_Id).orElseThrow(() -> new IllegalArgumentException("No Employee Found"));

        if (request.getName() != null) dbEmployee.setName(request.getName());
        if (request.getDepartment() !=null) dbEmployee.setDepartment(request.getDepartment());
        if (request.getEmail() !=null) dbEmployee.setEmail(request.getEmail());
        if (request.getSalary() !=null) dbEmployee.setSalary(request.getSalary());

         return repository .save(dbEmployee);
    }

    // Delete Id or Data
    public  void removeEmployee(Long employee_Id){
        repository.deleteById(employee_Id);
    }

    public void removeAllEmployee(){
        repository.deleteAll();

    }

}
