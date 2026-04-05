package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.dao.HospitalDAO;
import com.nit.model.Hospital;

@Service("hService")
public class HospitalService implements IHospitalService {
	
	@Autowired
	HospitalDAO dao;
	
	@Override
	public int insertHospitalData(Hospital hs) throws Exception {
		return dao.insertData(hs);
	}

}
