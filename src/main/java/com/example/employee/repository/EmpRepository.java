package com.example.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employee.Entity.EmpEntity;


public interface EmpRepository extends JpaRepository<EmpEntity, Integer>  {

    

}


