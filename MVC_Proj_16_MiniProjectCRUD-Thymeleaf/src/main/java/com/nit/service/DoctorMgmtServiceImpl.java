package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Doctor;
import com.nit.repository.IDoctorRepository;

@Service
public class DoctorMgmtServiceImpl implements IDoctorMgmtService {
	@Autowired
	private IDoctorRepository docRepo;
	
	@Override
	public List<Doctor> showAllDoctors() {
		return docRepo.findAll();
	}

	@Override
	public String registerDoctor(Doctor doc) {
		// set Windows user name as createdBy user name 
		doc.setCreatedBy(System.getProperty("user.name"));
		
		// save the object 		
		Integer id = docRepo.save(doc).getDoc_id();
		
		return "Doctor is saved with the id :: "+id;
	}

	@Override
	public Doctor fetchDoctorById(int id) {
		System.err.println("DoctorMgmtServiceImpl.fetchDoctorById()");
		
		return docRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("Invalid Id..."));
	}

	@Override
	public String editDoctor(Doctor doc) {
		System.err.println("Doctor Id :: "+doc.getDoc_id());
		Optional<Doctor> opt = docRepo.findById(doc.getDoc_id());
		
		if(opt.isPresent()) {
			Doctor doc1 = opt.get();
			doc.setUpdatedBy(System.getProperty("user.name"));
			doc.setUpdateCount(doc1.getUpdateCount());			
			return docRepo.save(doc).getDoc_id()+" data is modified...";
		}
		
		return doc.getDoc_id()+" data not found...";
	}

	@Override
	public String deleteDoctorById(int id) {
		Optional<Doctor> opt = docRepo.findById(id);
		
		if (opt.isPresent()) {
			docRepo.deleteById(id);
			return id+" Id Doctor deleted...";
		}
		return id+" Id Doctor not Found...";
	}
}
