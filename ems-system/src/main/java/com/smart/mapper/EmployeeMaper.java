package com.smart.mapper;

import com.smart.dto.EmployeeDto;
import com.smart.entity.Employ;

public class EmployeeMaper {

    public static EmployeeDto maptoEmployeeDto(Employ employ) {
        return new EmployeeDto(
                employ.getId(),
                employ.getFirstName(),
                employ.getLastName(),
                employ.getEmail(),
                employ.getUsername(),
                employ.getPassword()
        );
    }

    public static Employ maptoEmploy(EmployeeDto employeeDto) {
        return new Employ(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail(),
                employeeDto.getUsername(), // getusername() -> getUsername()
                employeeDto.getPassword()  // getpassword() -> getPassword()
        );
    }
}