package com.practice.creationalpatterns.builder;

public class BuilderTest {

    public static void main(String[] args) {
        Emp emp = new Emp.EmpBuilder().setId(101).setName("hari").setSalary(10000).build();
        System.out.println(emp);
    }
}