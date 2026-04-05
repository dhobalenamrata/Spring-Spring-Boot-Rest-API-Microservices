package com.nit.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.model.Employee;
import com.nit.service.IEmployeeService;

@Controller("payroll")
public class PayrollOperationsController {
	
	@Autowired
	private IEmployeeService service;
	
	
	public PayrollOperationsController() {
		super();
		System.out.println("PayrollOperationsController.PayrollOperationsController()");
	}


	public List<Employee> showAllEmployeesByDesgs(String des1, String des2,
										         String des3) throws Exception{
		
		List<Employee> list = service.fetchAllEmployeesByDesgs(des1, des2, des3);
		return list;		
	}
	
	public int addData(Employee e) throws SQLException, Exception{
		return service.insertRecord(e);
	}
	
}
