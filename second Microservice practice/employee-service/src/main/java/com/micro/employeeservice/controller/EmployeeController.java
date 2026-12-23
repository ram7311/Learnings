package com.micro.employeeservice.controller;

import com.micro.employeeservice.DTO.EmployeeResponse;
import com.micro.employeeservice.entity.Employee;
import com.micro.employeeservice.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private Logger logger = LoggerFactory.getLogger(EmployeeController.class);


    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private WebClient webClient;

    @Autowired
    private ModelMapper mapper;

    private final String GET_DEPARTMENT = "/find/";

    @GetMapping("/find/{id}")
    public EmployeeResponse find(@PathVariable Long id){

        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Given Employee id doesn't exists :"+id));
        //calling department service internally by passing employee id, created a webclient bean with base url in EmployeeConfig class
        //“It makes a synchronous HTTP GET call using WebClient, fetches the response body, converts it into an Object, and blocks the current thread until the response is received.”
        Object obj = webClient.get().uri(GET_DEPARTMENT+employee.getId()).retrieve().bodyToMono(Object.class).block();

        EmployeeResponse employeeResponse = mapper.map(employee, EmployeeResponse.class);
        employeeResponse.setDepartment(obj);
        return employeeResponse;

    }

    @GetMapping("/findall")
    public Object findall(){
        logger.info("Find ALL execution begins");
        List<Employee> employees = employeeRepository.findAll();
        if (!employees.isEmpty()) {
            logger.info("Employees found :" + employees);
            return ResponseEntity.ok(employees);
        }
        return ResponseEntity.notFound();
    }

    @PostMapping("/create")
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeRepository.save(employee);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee){

        Employee emp = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Given Employee id doesn't exists :"+id));
        emp.setName(employee.getName());
        emp.setRole(employee.getRole());
        emp.setSalary(emp.getSalary());
        Employee updatedEmployee = employeeRepository.save(emp);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String,Boolean>> deleteEmployee(@PathVariable Long id){

        Employee employee= employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Given Employee id doesn't exists :"+id));
        employeeRepository.delete(employee);
        Map<String, Boolean> map= new HashMap<>();
        map.put("Deleted",true);
        return ResponseEntity.ok(map);

    }
}
