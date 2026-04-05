package com.nit.dao;

import java.sql.SQLException;
import java.util.List;

import com.nit.model.Employee;

public interface IEmployeeDAO {
	public List<Employee> getEmployeesByDesgs(String des1, String des2, String des3)
			throws SQLException, Exception;
	public int insertData(Employee e) throws SQLException, Exception;
}	
