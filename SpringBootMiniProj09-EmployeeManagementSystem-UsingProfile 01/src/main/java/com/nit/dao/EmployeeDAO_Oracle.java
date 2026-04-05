package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.nit.model.Employee;

@Repository("orclDAO")
@Profile({"dev"})
public class EmployeeDAO_Oracle implements IEmployeeDAO {
	// Note : the benefit of PreparedStatment is, it takes the query & makes it as pre compiled query.
	// advantage of the above mentioned benefit is if we execute query multiple times then it will be not compiled multiple times
	// insteade of that the query will be compiled only once. remaining all the times it will just execute query.
	private static final String GET_EMPLOYEES_QUERY = "SELECT * FROM EMPLOYEEDATASOURCE WHERE "
			+ "DESIGNATION IN(?, ?, ?) ORDER BY DESIGNATION";
	
	@Autowired
	private DataSource ds; // Hikari dataSource obj will be injected through AutoConfiguration  
	
	public EmployeeDAO_Oracle() {
		super();
		System.out.println("EmployeeDAO_Oracle.EmployeeDAO_Oracle()");
	}






	@Override
	public List<Employee> getEmployeesByDesgs(String des1, String des2, String des3) throws SQLException, Exception {
		List<Employee> list = null;
		try(Connection con = ds.getConnection();
				PreparedStatement ps = con.prepareStatement(GET_EMPLOYEES_QUERY))
		{
			ps.setString(1, des1);
			ps.setString(2, des2);
			ps.setString(3, des3);
			
			try(ResultSet rs = ps.executeQuery()){
				list = new ArrayList<Employee>(); // initializing the list with ArrayList
				
				while(rs.next()) {
					Employee emp = new Employee();
					emp.setId(rs.getInt(1));
					emp.setName(rs.getString(2));
					emp.setDesignation(rs.getString(3));
					emp.setSalary(rs.getDouble(4));
					emp.setDeptNo(rs.getInt(5));
					list.add(emp);
				}
				
			} 
			
		} catch(SQLException se) {
			se.printStackTrace();
			 throw se; // Exception re throwing
		}
		catch(Exception e) {
			e.printStackTrace();
			throw e; // Exception re throwing
		}
		
		return list;
	}






	@Override
	public int insertData(Employee e) throws SQLException, Exception {
		// TODO Auto-generated method stub
		return 0;
	}

}
