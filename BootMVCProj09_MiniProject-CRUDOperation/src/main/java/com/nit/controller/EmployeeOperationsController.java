package com.nit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import com.nit.entity.Employee;
import com.nit.service.IEmployeeMgmtService;

public class EmployeeOperationsController {
	@Autowired
	private IEmployeeMgmtService empService;
	
	
	
	
	public EmployeeOperationsController() {
		super();
		System.err.println("EmployeeOperationsController.EmployeeOperationsController()");
	}

	@GetMapping("/")	
	public String showHomePage() {
		System.err.println("EmployeeOperationsController.showHomePage()");
		return "welcome";	
	}
	
	@GetMapping("/report")
	public String showReport(Map<String, Object> map) {
		
		//Use Service
		List<Employee> li = empService.showAllEmployees();
		
		//keep the result in model attribute
		map.put("allEmployees", li);
		return "show_result";
	}
}
