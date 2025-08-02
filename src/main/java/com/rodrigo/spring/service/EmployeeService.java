package com.rodrigo.spring.service;

import java.util.List;

import com.rodrigo.spring.dto.EmployeeDto;

public interface EmployeeService {

	List<EmployeeDto> getAllEmployees();
	EmployeeDto addEmployee(EmployeeDto employee);
	
	EmployeeDto getEmployeeById(Integer employeeId);
	
    void saveEmployee(EmployeeDto employeeDto);

	
	void deletEmployee(Integer employeeId);
	
	
	
	
}
