package com.redis.redispractice.controller;


import com.redis.redispractice.entity.Employee;
import com.redis.redispractice.repository.EmployeeRepository;
import com.redis.redispractice.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee")
public class EmployeeController {


    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private RedisService redisService;



    @GetMapping("/find/{id}")
    public ResponseEntity<Object> find(@PathVariable Long id) throws Exception {
        Object e = redisService.get(id);
        if(e!=null){
            System.out.println("Fetched from redis cache");
            return ResponseEntity.ok(e);
        }
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Given Employee id doesn't exists :"+id));
        redisService.set(id,employee,60L);

        return ResponseEntity.ok(employee);

    }
}
