package com.smart.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smart.dto.EmployeeDto;
import com.smart.service.EmployeeService;

import jakarta.validation.Valid;
@CrossOrigin("*")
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
	public ResponseEntity<EmployeeDto> createEmploy(@Valid @RequestBody EmployeeDto employeeDto){
		// Ab yahan employeeService null nahi hoga
		EmployeeDto savedEmployeeDto = employeeService.createEmploy(employeeDto);
		return new ResponseEntity<>(savedEmployeeDto, HttpStatus.CREATED);
	}
	
	//build get emloy rest api
	@GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployById( @PathVariable("id") Long employId){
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
	       @Valid @RequestBody EmployeeDto updatedEmploy){

	    EmployeeDto employeeDto = employeeService.updateEmploy(employId, updatedEmploy);

	    return ResponseEntity.ok(employeeDto);
	}
	@DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmploy(@PathVariable("id") Long employId){
        employeeService.deleteEmploy(employId);
        return ResponseEntity.ok("Employ deleted successfully!");
    }
	
	// Naya Paginated Get Mapping
	@GetMapping("/pages")
	public ResponseEntity<Page<EmployeeDto>> getEmployeesPaginated(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size) {
	    
	    // PageRequest se page aur size define hota hai
	    Pageable pageable = PageRequest.of(page, size);
	    Page<EmployeeDto> employeePage = employeeService.getAllEmployees(pageable);
	    
	    return ResponseEntity.ok(employeePage);
	}
	
	
	
}


