package com.smart.service;

import java.util.List;

import com.smart.dto.EmployeeDto;

public interface EmployeeService {
	
	EmployeeDto  createEmploy(EmployeeDto employeeDto);
	
	
	EmployeeDto getEmployById(Long employId);
	
	List<EmployeeDto> getAllEmploys();
	
	EmployeeDto updateEmploy(Long employId , EmployeeDto updatedEmploy);
	
	void deleteEmploy(Long employId);

} 
