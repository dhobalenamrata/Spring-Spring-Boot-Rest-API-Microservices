package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.nit.sbeans.Vehicle;

@SpringBootApplication
@ImportResource("com/nit/cfgn/applicationContext.xml")
public class SpringBootProj02ExampleOnLooselyCoupledAppApplication {
	
	public static void main(String[] args) {
		System.out.println("SpringBootProj02ExampleOnLooselyCoupledAppApplication.main(start)");
		
		ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootProj02ExampleOnLooselyCoupledAppApplication.class, args);
		
		Vehicle bean = ctx.getBean("vehicle", Vehicle.class);
		bean.getEngine().startEngine();
		System.out.println("SpringBootProj02ExampleOnLooselyCoupledAppApplication.main(end)");
	}

}
