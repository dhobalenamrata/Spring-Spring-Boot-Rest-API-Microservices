package com.nit.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.entity.Doctor;
import com.nit.service.IDoctorService;
@Component
public class CrudRepositoryTestRunner implements CommandLineRunner {
	@Autowired
	private IDoctorService docService;

	@Override
	public void run(String... args) throws Exception {
		try {
			Doctor doc1 = new Doctor("RamChandra", "Cardio", 19000D);
			Doctor doc2 = new Doctor("ghuge", "Physio", 19000D);
			Doctor doc3 = new Doctor("daksh", "nuero", 19000D);
			Doctor doc4 = new Doctor("chandan", "EyeSpecilist", 19000D);
			// Java 9 feature giving Immutable List object
			List<Doctor> list	= List.of(doc1, doc2, doc3, doc4);
			
			String msg = docService.registerDoctorsAsGroup(list);
			System.err.println("Result : "+msg);
			
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}

}
