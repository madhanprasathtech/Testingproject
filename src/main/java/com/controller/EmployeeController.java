package com.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.entity.EmployeEntity;
import com.service.EmployeeService;

@RestController	
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public EmployeEntity addEmployee(@RequestBody EmployeEntity e) {
        return service.saveEmployee(e);
    }
    @GetMapping
    public List<EmployeEntity> getEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public EmployeEntity getEmployee(@PathVariable Integer id) {
        return service.getEmployeeById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        service.deleteEmployee(id);
        return "Employee deleted";
    }
 
}
