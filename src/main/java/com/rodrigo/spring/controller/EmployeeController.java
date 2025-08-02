package com.rodrigo.spring.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import com.rodrigo.spring.dto.EmployeeDto;
import com.rodrigo.spring.service.EmployeeService;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	/*
	 * @GetMapping public String showEmployeesPage() { return "fragments/employees";
	 * }
	 */

	@GetMapping
	public String showEmployeesPage(Model model) {
		model.addAttribute("employees", employeeService.getAllEmployees());
		model.addAttribute("recordsPerPage", 3);
		return "fragments/employees :: fragmentContent";
	}

	// Formulário para adicionar empregado
	@GetMapping("/add")
	public String showAddEmployeeForm(Model model) {
		model.addAttribute("employee", new EmployeeDto());
		List<String> positions = List.of("Marketing", "Admin", "IT", "CEO", "HR", "Control Manager");
		model.addAttribute("positions", positions);
		return "fragments/addEmployees :: fragmentContent";
	}

	// Guardar novo empregado
	@PostMapping
	public String addEmployee(@ModelAttribute("employee") EmployeeDto employeeDto) {
		employeeService.saveEmployee(employeeDto);
		return "redirect:/employees";
	}

	// Apagar empregado
	@GetMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable("id") Integer id) {
		employeeService.deletEmployee(id);
		return "redirect:/employees";
	}

	// update
	@GetMapping("/update/{id}")
	public String showUpdateForm(@PathVariable("id") Integer id, ModelMap map) {
		EmployeeDto currentEmployee = employeeService.getEmployeeById(id);
		map.put("currentEmployee", currentEmployee);
		List<String> positions = List.of("Marketing", "Admin", "IT", "CEO", "HR", "Control Manager");
		map.put("positions", positions);
		return "fragments/updateEmployees :: fragmentContent";
	}

	
	
	
}
