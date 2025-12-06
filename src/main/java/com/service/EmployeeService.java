package com.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.EmployeEntity;
import com.repository.EmployeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeRepository repo;

    public EmployeEntity saveEmployee(EmployeEntity e) {
        return repo.save(e);
    }
    public List<EmployeEntity> getAllEmployees() {
        return repo.findAll();
    }

    public EmployeEntity getEmployeeById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteEmployee(Integer id) {
        repo.deleteById(id);
    }

   
}
