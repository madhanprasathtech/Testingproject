package com;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.entity.EmployeEntity;
import com.repository.EmployeRepository;
import com.service.EmployeeService;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
	@Mock
	EmployeRepository er;
	
	@InjectMocks
	EmployeeService es;
	
	@Test
	void testSaveEmployee() {
	EmployeEntity e=new EmployeEntity(1, "Madhan", 20000.0);
	when(er.save(e)).thenReturn(e);  // fake behavior
	
	
	EmployeEntity s=es.saveEmployee(e);  // call service
	
	assertEquals("Madhan", s.getName());
	assertEquals(20000.0, s.getSalary());
	verify(er,times(1)).save(e); // confirm repo.save() was called once
	
	
	}
}
