package com.rodrigo.spring.converter;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rodrigo.spring.dto.EmployeeDto;
import com.rodrigo.spring.entity.EmployeeEntity;


@Component
public class TempConverter {

	@Autowired
	private ModelMapper mapper;
	
	public EmployeeDto entityToDto(EmployeeEntity employeeEntity) {
		EmployeeDto employeeDto = mapper.map(employeeEntity, EmployeeDto.class);
		return employeeDto;
	}
	
	
	public EmployeeEntity dtoToEntity(EmployeeDto employeeDto) {
		return mapper.map(employeeDto, EmployeeEntity.class);
	}
	
	
}
