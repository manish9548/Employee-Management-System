package com.smart.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.smart.dto.EmployeeDto;

public interface EmployeeService {
	
	EmployeeDto  createEmploy(EmployeeDto employeeDto);
	
	
	EmployeeDto getEmployById(Long employId);
	
	List<EmployeeDto> getAllEmploys();
	
	EmployeeDto updateEmploy(Long employId , EmployeeDto updatedEmploy);
	
	void deleteEmploy(Long employId);
	
	Page<EmployeeDto> getAllEmployees(Pageable pageable);
} 
