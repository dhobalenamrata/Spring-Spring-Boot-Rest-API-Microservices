package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.nit.model.Hospital;

@Repository("dao")
public class HospitalDAO implements IHospitalDAO {
	private static final String INSERT ="INSERT INTO HOSPITAL VALUES(?,?,?,?,?,?)";
	
	@Autowired
	private DataSource ds;
	
	@Override
	public int insertData(Hospital hs) throws Exception {
		int res = 0;
		System.out.println("ds : "+ds.getClass());
		try(Connection con = ds.getConnection();
				
			PreparedStatement ps = con.prepareStatement(INSERT)){

				ps.setLong(1, hs.getCode());
				ps.setString(2, hs.getName());
				ps.setString(3, hs.getAddress());
				ps.setLong(4, hs.getPhNo());
				ps.setString(5, hs.getMail());
				ps.setString(6, hs.getSpecialization());
				res = ps.executeUpdate();	
				
		} catch(SQLException se) {
			throw se;
		} catch(Exception e) {
			throw e;
		}
		return res;
	}

}
