package com.rodrigo.spring.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rodrigo.spring.converter.TempConverter;
import com.rodrigo.spring.dto.EmployeeDto;
import com.rodrigo.spring.entity.EmployeeEntity;
import com.rodrigo.spring.repository.EmployeeRepository;
import com.rodrigo.spring.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	// private EmployeeRepository repository;
	@Autowired
	private TempConverter tempConverter;

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	@Transactional(readOnly = true)
	public List<EmployeeDto> getAllEmployees() {
		List<EmployeeEntity> employees = employeeRepository.findAll();
		List<EmployeeDto> returnValue = new ArrayList<>();

		for (EmployeeEntity tempEmployee : employees) {
			EmployeeDto employeeDto = tempConverter.entityToDto(tempEmployee);

			returnValue.add(employeeDto);
		}

		return returnValue;
	}

	@Override
	@Transactional
	public EmployeeDto addEmployee(EmployeeDto employee) {
		EmployeeEntity employeeEntity = tempConverter.dtoToEntity(employee);
		EmployeeEntity storedEmployee = employeeRepository.save(employeeEntity);
		return tempConverter.entityToDto(storedEmployee);
	}

	@Override
	@Transactional(readOnly = true)
	public EmployeeDto getEmployeeById(Integer employeeId) {
		EmployeeDto returnValue = null;
		Optional<EmployeeEntity> employeeOptional = employeeRepository.findById(employeeId);
		if (employeeOptional.isPresent()) {
			EmployeeEntity employeeEntity = employeeOptional.get();
			returnValue = tempConverter.entityToDto(employeeEntity);
		}

		return returnValue;
	}

	@Override
	@Transactional
	public void deletEmployee(Integer employeeId) {
		employeeRepository.deleteById(employeeId);
		employeeRepository.flush();

	}

	@Override
	public void saveEmployee(EmployeeDto employeeDto) {

		EmployeeEntity employeeEntity = tempConverter.dtoToEntity(employeeDto);
		employeeRepository.save(employeeEntity);

		/*
		 * // Conversão de DTO para Entity, se necessário EmployeeEntity employee = new
		 * EmployeeEntity(); employee.setFirstName(employeeDto.getFirstName());
		 * employee.setLastName(employeeDto.getLastName());
		 * employee.setPosition(employeeDto.getPosition());
		 * employee.setSalary(employeeDto.getSalary());
		 * employee.setLocation(employeeDto.getLocation()); // Salva o empregado
		 * employeeRepository.save(employee);
		 * 
		 */
	}

}
