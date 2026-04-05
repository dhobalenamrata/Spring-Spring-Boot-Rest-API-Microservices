package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.nit.sbeans.Hotel;

@SpringBootApplication
public class SpringBootProj04ValueAnnotationSpelApplication {
	
	public static void main(String[] args) 
	{
		
		ApplicationContext ctx = SpringApplication.run(SpringBootProj04ValueAnnotationSpelApplication.class, args);
		
		System.out.println("*****************************");
		
		Hotel h = ctx.getBean("hotel", Hotel.class);
		System.out.println(h);
		
//		h.print2();
		System.out.println("SpringBootProj04ValueAnnotationSpelApplication.main(end)");
	}

}
