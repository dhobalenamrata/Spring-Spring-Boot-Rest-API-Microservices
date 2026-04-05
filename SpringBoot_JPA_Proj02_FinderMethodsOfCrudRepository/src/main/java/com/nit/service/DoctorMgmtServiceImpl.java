package com.nit.service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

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

	@Override
	public long showDocorsCount() {
		return doctorRepo.count();
	}

//	@Override
//	public String registerDoctorsAsGroup(Iterable<Doctor> list) {
//		// save objects
//		Iterable<Doctor> savedList = doctorRepo.saveAll(list);
//		
//		// get saved object count
//		List<Doctor> savedList01 = (List<Doctor>)savedList;
//		
//		int count = savedList01.size();
//		
//		// get only Id values from the savedList
//		List<Integer> ids = new ArrayList<Integer>();
//		savedList01.forEach(doc->{
//			ids.add(doc.getDocId());
//		});
//		return count+" no. of deoctors are saved with id values :: "+ids;
//	}
	@Override
	public String registerDoctorsAsGroup(Iterable<Doctor> list) {
		// save objects
		Iterable<Doctor> savedList = doctorRepo.saveAll(list);
		List<Integer> idList = StreamSupport.stream(savedList.spliterator(), false)
                .map(Doctor::getDocId)
                .collect(Collectors.toList());

		// collect only id values from the savedList of objects
		
		
		return idList.size()+" no. of deoctors are saved with id values :: "+idList;
	}

}
