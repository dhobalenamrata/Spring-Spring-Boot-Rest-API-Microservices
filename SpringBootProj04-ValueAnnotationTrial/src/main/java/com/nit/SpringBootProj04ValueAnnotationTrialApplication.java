package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.Bean01;

@SpringBootApplication
public class SpringBootProj04ValueAnnotationTrialApplication {

	public static void main(String[] args) {
		System.out.println("SpringBootProj04ValueAnnotationTrialApplication.main(start)"); 
		
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringBootProj04ValueAnnotationTrialApplication.class, args);
		Bean01 bean = ctx.getBean("b1", Bean01.class);
		System.out.println(bean);
		System.out.println("SpringBootProj04ValueAnnotationTrialApplication.main(end)");
	}

}
