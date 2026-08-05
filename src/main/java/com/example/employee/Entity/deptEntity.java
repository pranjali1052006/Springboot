package com.example.employee.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="department")

public class deptEntity {
    @Id
    @Column(name="deptid")
    private int deptid;
    @Column(name="deptname")
    private int deptname;
    @Column(name="location")
    private int location;
    @Column(name="manager")
    private int manager;
    @Column(name="phone")
    private int phone;
    @Column(name="email")
    private int email;
    @Column(name="budget")
    private int budget;
    @Column(name="established_year")
    private int established_year;

    public deptEntity(int deptid, int deptname, int location, int manager, int phone, int email, int budget,
            int established_year) {
        this.deptid = deptid;
        this.deptname = deptname;
        this.location = location;
        this.manager = manager;
        this.phone = phone;
        this.email = email;
        this.budget = budget;
        this.established_year = established_year;
    }

    public int getDeptid() {
        return deptid;
    }

    public void setDeptid(int deptid) {
        this.deptid = deptid;
    }

    public int getDeptname() {
        return deptname;
    }

    public void setDeptname(int deptname) {
        this.deptname = deptname;
    }

    public int getLocation() {
        return location;
    }

    public void setLocation(int location) {
        this.location = location;
    }

    public int getManager() {
        return manager;
    }

    public void setManager(int manager) {
        this.manager = manager;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public int getEmail() {
        return email;
    }

    public void setEmail(int email) {
        this.email = email;
    }

    public int getBudget() {
        return budget;
    }

    public void setBudget(int budget) {
        this.budget = budget;
    }

    public int getEstablished_year() {
        return established_year;
    }

    public void setEstablished_year(int established_year) {
        this.established_year = established_year;
    }

public deptEntity() {
    }

    




}
