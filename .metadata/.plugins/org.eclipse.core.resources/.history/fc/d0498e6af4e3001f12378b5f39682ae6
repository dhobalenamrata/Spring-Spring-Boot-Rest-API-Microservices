package com.nit;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nit.sbeans.SeasonFinder;

@SpringBootApplication
public class SpringBootProj01DependencyInjectionApplication {
	
	@Bean(name="ld")
	public LocalDate createDate(){
		return LocalDate.now();		
	}
	
	
	public static void main(String[] args) {
		System.out.println("SpringBootProj01DependencyInjectionApplication.main(start)");
		// get IOC container
		ApplicationContext ctx = 
		SpringApplication.run(SpringBootProj01DependencyInjectionApplication.class, args);
		
		// get Target spring bean class obj
		SeasonFinder sFinder = ctx.getBean("sf", SeasonFinder.class);
		
		// invoke the business method
		String seasonName = sFinder.findSeason();
		System.out.println("Current season name : "+seasonName);
		
		// close IOC container
		((ConfigurableApplicationContext)ctx).close();
		
		System.out.println("SpringBootProj01DependencyInjectionApplication.main(end)");
		
	}

}
