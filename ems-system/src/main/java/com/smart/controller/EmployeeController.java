package com.smart.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smart.dto.EmployeeDto;
import com.smart.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    
	private EmployeeService employeeService;

    // --- Ye Constructor add karo ---
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

	// Build Add Employee Rest Api
	@PostMapping
	public ResponseEntity<EmployeeDto> createEmploy(@RequestBody EmployeeDto employeeDto){
		// Ab yahan employeeService null nahi hoga
		EmployeeDto savedEmployeeDto = employeeService.createEmploy(employeeDto);
		return new ResponseEntity<>(savedEmployeeDto, HttpStatus.CREATED);
	}
	
	//build get emloy rest api
	@GetMapping("{id}")
	public ResponseEntity<EmployeeDto> getEmployById(Long employId){
		EmployeeDto employeeDto = employeeService.getEmployById(employId);
		
		return ResponseEntity.ok(employeeDto);

	
	}
	
	@GetMapping
	public ResponseEntity<List<EmployeeDto>> getAllEmploys(){
	    List<EmployeeDto> employs = employeeService.getAllEmploys();
	    
	    return ResponseEntity.ok(employs);
	}
	@PutMapping("{id}")
	public ResponseEntity<EmployeeDto> updateEmploy(
	        @PathVariable("id") Long employId,
	        @RequestBody EmployeeDto updatedEmploy){

	    EmployeeDto employeeDto = employeeService.updateEmploy(employId, updatedEmploy);

	    return ResponseEntity.ok(employeeDto);
	}
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteEmploy(@PathVariable Long employId){
		employeeService.deleteEmploy(employId);
		return ResponseEntity.ok("Employ deleted succesfully !:");
		
	}
	
	
	
}


