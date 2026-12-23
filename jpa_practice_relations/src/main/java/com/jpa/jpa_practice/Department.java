package com.jpa.jpa_practice;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @Column(name = "dept_id")
    private int dept_id;

    @Column(name = "dept_name")
    private String dept_name;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Employee> employeeList;

    public Department(){

    }

    public Department(int dept_id, String dept_name, List<Employee> employeeList) {
        this.dept_id = dept_id;
        this.dept_name = dept_name;
        this.employeeList = employeeList;
    }

    public int getDept_id() {
        return dept_id;
    }

    public void setDept_id(int dept_id) {
        this.dept_id = dept_id;
    }

    public String getDept_name() {
        return dept_name;
    }

    public void setDept_name(String dept_name) {
        this.dept_name = dept_name;
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }
}
