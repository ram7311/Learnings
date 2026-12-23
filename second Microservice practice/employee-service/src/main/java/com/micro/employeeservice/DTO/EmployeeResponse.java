package com.micro.employeeservice.DTO;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {

    private int id;

    private String name;

    private String role;

    private int salary;

    private Object department;


}
