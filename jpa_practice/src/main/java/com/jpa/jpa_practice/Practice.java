package com.jpa.jpa_practice;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class Practice {

    @Autowired
    private EmployeesRepository employeesRepository;

    @PostConstruct
    public void execute(){
        // Read
       Optional<Employees> emp1 =  employeesRepository.findById(101L);
       emp1.ifPresent(System.out::println);

      List<Employees> all = employeesRepository.findAll();
        System.out.println("All employees : --->"+all);

        //Create
       // Employees addNavya = new Employees(107,"Navya",18000,3);
       // employeesRepository.save(addNavya);
       // System.out.println("Navya added as employee ");

        //Update
        Employees updateNavyaSalary = new Employees(107,"Navya",18500,3);
        employeesRepository.save(updateNavyaSalary);
        System.out.println("Navya got massive Hike...");

        // Delete
        employeesRepository.deleteById(106L);
        System.out.println(" We just fired Manohar ");

        employeesRepository.delete(updateNavyaSalary);
        System.out.println(" Just deleted Navya...");

        System.out.println("----------Derived method --------");

        Employees emp2 = employeesRepository.findBySalary(30000L);
        System.out.println("30000 salaried guy details --> "+emp2);

        Employees emp3 = employeesRepository.findBySalaryAndEmployeeName(20000L,"Muzeeb");
        System.out.println("20000 salaried + Muzeeb details --> "+emp3);

        List<Employees> employeesList = employeesRepository.findByEmployeeNameContaining("e");
        System.out.println("employeesList ---> "+employeesList);

        System.out.println("is this employee available in this table : "+employeesRepository.existsByEmployeeName("Gopi"));

        System.out.println("Number of Akhila's --> "+employeesRepository.countByEmployeeName("Akhila"));

        System.out.println("Number of Employees --> "+employeesRepository.count());

        System.out.println("getNamesBasedOnSalary --> "+employeesRepository.getEmpsBasedOnSalary(15000));
        System.out.println("getEmpsBasedOnSalaryJPQL --> "+employeesRepository.getEmpsBasedOnSalaryJPQL(25000));
    }
}
