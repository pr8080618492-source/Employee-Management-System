package com.LearningSpringBood11.EmployeeManagementSystem.model;

public class EmployeeaddResponse {
    private Long EmployeeId;
    private String name;


    public EmployeeaddResponse(){

    }

    public EmployeeaddResponse(Long EmployeeId, String name  ) {
        this.EmployeeId = EmployeeId;
        this.name = name;
    }

    public Long getEmployeeId() {
        return EmployeeId;
    }
    public void setEmployeeId(Long EmployeeId) {
        this.EmployeeId = EmployeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
