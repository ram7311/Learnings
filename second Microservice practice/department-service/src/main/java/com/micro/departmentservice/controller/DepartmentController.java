package com.micro.departmentservice.controller;

import com.micro.departmentservice.entity.Department;
import com.micro.departmentservice.exception.ResourceNotFoundException;
import com.micro.departmentservice.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    DepartmentRepository departmentRepository;

    @GetMapping("/find/{id}")
    public ResponseEntity<Department> findDepartment(@PathVariable Long id){
        Department department = departmentRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Department not available"));
        return ResponseEntity.ok(department);
    }

    @PostMapping("/create")
    public Department createDepartment(@RequestBody Department department){
        return departmentRepository.save(department);
    }

    @GetMapping("/findall")
    public List<Department> findAllDepartments(){
        return departmentRepository.findAll();
    }

    @GetMapping("/update")
    public ResponseEntity<Department> updateDepartment( @RequestBody Department newDepartmentDetails){
        int id= 1;
        Department department = departmentRepository.findById((long) id).orElseThrow(()->new ResourceNotFoundException("Department doesn't exists "));
        department.setName(newDepartmentDetails.getName());
        department.setLocation(newDepartmentDetails.getLocation());
        departmentRepository.save(department);
        return ResponseEntity.ok(department);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteDepartment(@PathVariable Long id){
        departmentRepository.deleteById(id);
        Map<String, Boolean> map= new HashMap<>();
        map.put("Deleted",true);
        return ResponseEntity.ok(map);
    }


}
