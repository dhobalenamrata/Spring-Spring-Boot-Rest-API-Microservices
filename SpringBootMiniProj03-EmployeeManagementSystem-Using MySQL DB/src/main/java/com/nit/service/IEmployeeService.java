package com.nit.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Component;

import com.nit.model.Employee;

//@Component
public interface IEmployeeService {
	public List<Employee> fetchAllEmployeesByDesgs(String des1,
												   String des2,
												   String des3)
											  throws Exception;
	
	public int insertRecord(Employee e) throws SQLException, Exception;
}
