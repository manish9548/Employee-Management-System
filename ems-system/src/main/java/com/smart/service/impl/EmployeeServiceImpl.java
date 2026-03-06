package com.smart.service.impl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smart.dto.EmployeeDto;
import com.smart.entity.Employ;
import com.smart.mapper.EmployeeMaper;
import com.smart.repository.EmployeeRepository;
import com.smart.service.EmployeeService;


@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	private final EmployeeRepository employeeRepository;

    // Constructor Injection (Best Practice)
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

	@Override
	public EmployeeDto createEmploy(EmployeeDto employeeDto) {
		Employ employ = EmployeeMaper.maptoEmploy(employeeDto);
		// Ab ye line error nahi degi kyunki repository ka object mil chuka hai
		Employ savedEmploy = employeeRepository.save(employ);
		return EmployeeMaper.maptoEmployeeDto(savedEmploy);
	}
	@Override
	public EmployeeDto getEmployById(Long employId) {
		Employ employ =employeeRepository.findById(employId)
				.orElseThrow(()-> new RuntimeException("Employ Not Found with id : + employId"));
				return EmployeeMaper.maptoEmployeeDto(employ);
	}
	@Override
	public List<EmployeeDto> getAllEmploys(){
		List<Employ> employs= employeeRepository.findAll();
		return employs.stream().map((employ) -> EmployeeMaper.maptoEmployeeDto(employ))
				.collect(Collectors.toList());
		
	}
	@Override
	public EmployeeDto updateEmploy(Long employId ,EmployeeDto updatedEmploy) {
		Employ employ = employeeRepository.findById(employId).orElseThrow(
				()-> new RuntimeException("Employ is not exist with give id "+ employId)
				);
		
		employ.setFirstName(updatedEmploy.getFirstName());
		employ.setLastName(updatedEmploy.getLastName());
		employ.setEmail(updatedEmploy.getEmail());
		
		Employ updatedEmployObj=    employeeRepository.save(employ);
		
		
		
		return EmployeeMaper.maptoEmployeeDto(updatedEmployObj);
	}
	@Override
	public void deleteEmploy(Long employId) {
		
		Employ employ =employeeRepository.findById(employId)
				.orElseThrow(()-> new RuntimeException("Employ Not Found with id : + employId"));
	
	employeeRepository.deleteById(employId);
	}
	
}
