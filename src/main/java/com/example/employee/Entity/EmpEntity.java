package com.example.employee.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employees")


public class EmpEntity {
    @Id
    @Column(name="empid")
    private int empid;
    @Column(name="name")
    private String name;
    @Column(name="age")
    private int age;
    @Column(name="city")
    private int city;
    @Column(name="email")
    private int email;
    @Column(name="salary")
    private int salary;
    public EmpEntity(int empid, String name, int age, int city, int email, int salary) {
        this.empid = empid;
        this.name = name;
        this.age = age;
        this.city = city;
        this.email = email;
        this.salary = salary;
    }
    public int getEmpid() {
        return empid;
    }
    public void setEmpid(int empid) {
        this.empid = empid;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getCity() {
        return city;
    }
    public void setCity(int city) {
        this.city = city;
    }
    public int getEmail() {
        return email;
    }
    public void setEmail(int email) {
        this.email = email;
    }
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }

public EmpEntity() {
    }
    

    
    

}
