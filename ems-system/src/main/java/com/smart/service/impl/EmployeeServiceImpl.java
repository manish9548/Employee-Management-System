package com.smart.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable; // Yeh sahi import hai!
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smart.dto.EmployeeDto;
import com.smart.entity.Employ;
import com.smart.mapper.EmployeeMaper;
import com.smart.repository.EmployeeRepository;
import com.smart.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeDto createEmploy(EmployeeDto employeeDto) {
        Employ employ = EmployeeMaper.maptoEmploy(employeeDto);
        Employ savedEmploy = employeeRepository.save(employ);
        return EmployeeMaper.maptoEmployeeDto(savedEmploy);
    }

    @Override
    public EmployeeDto getEmployById(Long employId) {
        Employ employ = employeeRepository.findById(employId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employId));
        return EmployeeMaper.maptoEmployeeDto(employ);
    }

    @Override
    public List<EmployeeDto> getAllEmploys() {
        List<Employ> employs = employeeRepository.findAll();
        return employs.stream()
                .map(EmployeeMaper::maptoEmployeeDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmploy(Long employId, EmployeeDto updatedEmploy) {
        Employ employ = employeeRepository.findById(employId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employId));
        
        employ.setFirstName(updatedEmploy.getFirstName());
        employ.setLastName(updatedEmploy.getLastName());
        employ.setEmail(updatedEmploy.getEmail());
        
        Employ updatedEmployObj = employeeRepository.save(employ);
        return EmployeeMaper.maptoEmployeeDto(updatedEmployObj);
    }

    @Override
    public void deleteEmploy(Long employId) {
        employeeRepository.findById(employId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employId));
        employeeRepository.deleteById(employId);
    }

    // Yeh wala method ab interface se match karega
    @Override
    public Page<EmployeeDto> getAllEmployees(Pageable pageable) {
        Page<Employ> employs = employeeRepository.findAll(pageable);
        return employs.map(EmployeeMaper::maptoEmployeeDto);
    }
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerEmployee(EmployeeDto dto) {
        Employ employ = EmployeeMaper.maptoEmploy(dto);
        // Password encode karna mat bhoolna!
        employ.setPassword(passwordEncoder.encode(dto.getPassword())); 
        employeeRepository.save(employ);
    }
}