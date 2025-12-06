package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.EmployeEntity;

public interface EmployeRepository extends JpaRepository<EmployeEntity, Integer> {
}
