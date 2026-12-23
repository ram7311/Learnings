package com.jpa.jpa_practice;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class Practice {

    @Autowired
    private EmployeeRepository employeesRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @PostConstruct
    public void execute(){

        Employee muzeeb = employeesRepository.findById(101L).orElseThrow();
        Department muzeebDepartmentObj = muzeeb.getDepartment();

        System.out.println("muzeebDepartmentObj --->"+muzeebDepartmentObj.getDept_name());


    }
}
