package com.nit.service;

import org.springframework.stereotype.Service;

import com.nit.entity.Doctor;
import com.nit.repository.IDoctorRepository;

@Service
public class DoctorMgmtServiceImp implements IDoctorMgmtService {
	private IDoctorRepository docRepo;
	
	@Override
	public String registerDoctor(Doctor doc) {
		return null;
	}

}
