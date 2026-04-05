package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.dao.IEmployeeDAO;
import com.nit.model.Employee;

@Service("empService")
public class EmployeeServiceImpl implements IEmployeeService {
	@Autowired
	private IEmployeeDAO empDAO;
	
	
	
	
	public EmployeeServiceImpl() {
		super();
		System.out.println("EmployeeServiceImpl.EmployeeServiceImpl()");
	}




	@Override
	public List<Employee> fetchAllEmployeesByDesgs(String des1, 
					String des2, String des3) throws Exception {
		
		List<Employee> list = empDAO.getEmployeesByDesgs(des1, des2, des3);
		// here we can write logics for netSalary & grossSalary for Employees objects 
		// by using for loop
		return list;
	}

}
