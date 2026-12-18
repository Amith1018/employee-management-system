package com.amith.ems.model;
import java.math.BigDecimal;
public class Employee {
 private int id; private String name,email,department; private BigDecimal salary;
 public Employee(){}
 public Employee(int id,String name,String email,String department,BigDecimal salary){this.id=id;this.name=name;this.email=email;this.department=department;this.salary=salary;}
 public int getId(){return id;} public void setId(int v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public BigDecimal getSalary(){return salary;} public void setSalary(BigDecimal v){salary=v;}
}
