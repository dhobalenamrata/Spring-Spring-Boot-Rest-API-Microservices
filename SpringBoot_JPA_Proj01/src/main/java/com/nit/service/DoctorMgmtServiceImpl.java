package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Doctor;
import com.nit.repository.IDoctorRepo;


@Service("doctorService")
public class DoctorMgmtServiceImpl implements IDoctorService {
	
	@Autowired
	private IDoctorRepo doctorRepo; 
	
	@Override
	public String registerDoctor(Doctor doctor) {
			System.out.println("doc Id(before save) :: "+doctor.getDocId());
			
			Doctor doc = doctorRepo.save(doctor);
				
		return "Doctor Object is saved with id :: " +doc.getDocId();
	}

}
