package com.LearningSpringBood11.EmployeeManagementSystem.model;

import java.security.PublicKey;

public class EmployeeaddRequest {
    private String name;
    private String email;
    private String department;
    private Double salary;


    public EmployeeaddRequest(){

    }
    public EmployeeaddRequest(String name , String email, String department , Double salary){
        this.name = name;
        this.email = email;
        this.department =department;
        this.salary = salary;


    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }


}
