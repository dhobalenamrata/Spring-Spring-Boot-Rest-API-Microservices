package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.entity.Doctor;
import com.nit.service.DoctorMgmtServiceImpl;
import com.nit.service.IDoctorService;

@SpringBootApplication
public class SpringBootJpaProj01Application {

	public static void main(String[] args) {
		System.out.println("SpringBootJpaProj01Application.main(start)");
		ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootJpaProj01Application.class, args);
		
		IDoctorService docSer = ctx.getBean("doctorService", DoctorMgmtServiceImpl.class);
		
		try {
			// create doctor obj
			Doctor doc = new Doctor();
			doc.setDocName("anjali");
			doc.setIncome(56000D);
			doc.setSpecification("mind");
			
			String res = docSer.registerDoctor(doc);
			System.out.println(res);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		System.err.println("SpringBootJpaProj01Application.main(end)");
	}

}
