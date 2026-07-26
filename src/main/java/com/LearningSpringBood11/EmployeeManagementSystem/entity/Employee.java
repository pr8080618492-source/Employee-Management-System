package com.LearningSpringBood11.EmployeeManagementSystem.entity;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long EmployeeId;
   private String name;
    private String department;
   private String email;
   private Double salary;



   public Employee() {

   }

   public Employee(Long EmployeeId ,String name ,  String department ,String email , Double salary ) {
      this.EmployeeId = EmployeeId;
      this.name = name;
       this.department = department;
      this.email=email;
      this.salary = salary;

   }

 public Long getEmployeeId(){
      return EmployeeId;
 }
 public void setEmployeeId(Long EmployeeId){
      this.EmployeeId = EmployeeId;
 }

 public String getName(){
      return name;
 }
 public void setName(String name){
      this.name=name;
 }

 public String getEmail(){
       return email;
 }
 public void setEmail(String email){
       this.email=email;
 }

 public String getDepartment(){
      return department;
 }
 public void setDepartment(String department){
      this.department=department;
 }

 public Double getSalary(){
      return salary;
 }
 public void setSalary(Double salary){
      this.salary=salary;
 }

 public String toString(){
      return "Employee{" +
              "id=" + EmployeeId +
              "name=" + name +
              "email" + email +
              "depatment=" + department +
              "salary=" + salary +
              '}';
 }

}
