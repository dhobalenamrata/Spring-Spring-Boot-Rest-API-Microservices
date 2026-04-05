package com.nit.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.nit.dao.IEmployeeDAO;
import com.nit.model.Employee;

@Service("empService")
public class EmployeeServiceImpl implements IEmployeeService {
	@Autowired
	@Qualifier("sqlConf")
	private IEmployeeDAO empDAO;
	
	
//	public EmployeeServiceImpl() {
//		super();
//		System.out.println("EmployeeServiceImpl.EmployeeServiceImpl()");
//	}
	public int insertRecord(Employee e) throws SQLException, Exception{
		return empDAO.insertData(e);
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
