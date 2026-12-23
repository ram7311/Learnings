package com.jpa.jpa_practice;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @Column(name = "emp_id")
    private int id;

    @Column(name = "emp_name")
    private String employeeName;

    @Column(name = "salary")
    private int salary;

    @ManyToOne
    @JoinColumn(name="dept_id")
    private Department department;

    public Employee(){

    }

    public Employee(int id, String employeeName, int salary, Department department) {
        this.id = id;
        this.employeeName = employeeName;
        this.salary = salary;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", employeeName='" + employeeName + '\'' +
                ", salary=" + salary +
                ", department=" + department +
                '}';
    }
}
