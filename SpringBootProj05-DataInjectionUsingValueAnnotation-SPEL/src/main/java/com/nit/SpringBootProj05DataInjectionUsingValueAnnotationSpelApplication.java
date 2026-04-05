package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.PatientInfo;

@SpringBootApplication
public class SpringBootProj05DataInjectionUsingValueAnnotationSpelApplication {

	public static void main(String[] args) {
		System.out.println("SpringBootProj05DataInjectionUsingValueAnnotationSpelApplication.main(start)");
		ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootProj05DataInjectionUsingValueAnnotationSpelApplication.class, args);
		System.err.println("*****************************************************");
		// Get patient info
		PatientInfo p = ctx.getBean("pInfo", PatientInfo.class);
		System.out.println(p);
		ctx.close();
		System.out.println("SpringBootProj05DataInjectionUsingValueAnnotationSpelApplication.main(end)");
	}

}
