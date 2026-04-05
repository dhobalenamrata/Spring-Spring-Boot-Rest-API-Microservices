package com.nit;

import java.time.LocalTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nit.sbeans.WishMessageGenerator;

@SpringBootApplication
public class SpringBootAssignment01DependencyInjectionWishMessageGeneratorApplication {
	@Bean
	public LocalTime setLocalTime() {
		return LocalTime.now();
	}
	public static void main(String[] args) {
		System.out.println("SpringBootAssignment01DependencyInjectionWishMessageGeneratorApplication.main(Start)");
		ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootAssignment01DependencyInjectionWishMessageGeneratorApplication.class, args);
	
		WishMessageGenerator wmg = ctx.getBean("wmg", WishMessageGenerator.class);
		System.out.println(wmg.generateWishMessage());
		ctx.close();
		
		System.out.println("SpringBootAssignment01DependencyInjectionWishMessageGeneratorApplication.main(End)");
	}

}
