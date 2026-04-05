package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.nit.sbeans.Cricketer;

@SpringBootApplication
@ImportResource("com/nit/cfgn/applicationContext.xml")
public class SpringBootProj03AnotherExampleOnWithStrategyDpApplication {

	public static void main(String[] args) {
		System.out.println("SpringBootProj03AnotherExampleOnWithStrategyDpApplication.main(start)");
		// get IOC container
		ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootProj03AnotherExampleOnWithStrategyDpApplication.class, args);
	
		Cricketer bean = ctx.getBean("cktr", Cricketer.class);
		System.out.println(bean.batting());
		ctx.close();
		System.out.println("SpringBootProj03AnotherExampleOnWithStrategyDpApplication.main(end)");
	}

}
