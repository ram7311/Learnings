package com.jpa.jpa_practice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeesRepository extends JpaRepository<Employees, Long> {

    Employees findBySalary(Long salary);
    Employees findBySalaryAndEmployeeName(Long salary, String name);

    List<Employees> findByEmployeeNameContaining(String e);

    boolean existsByEmployeeName(String name);

    int countByEmployeeName(String name);


    // native sql query type
    @Query(value = "select * from employees where salary > :sal ", nativeQuery = true)
    List<Employees> getEmpsBasedOnSalary(@Param("sal") int sal);

    // JPQL --> Java Persistence Query language.

    @Query(value = "select e from Employees e where e.salary > :sal")
    List<Employees> getEmpsBasedOnSalaryJPQL(@Param("sal") int sal);


}
