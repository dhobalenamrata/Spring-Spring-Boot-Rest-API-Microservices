package com.nit;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nit.sbeans.WishMessageGenerator;

@SpringBootApplication
public class SpringBootAssignment01DependencyInjectionWishMessageBasedOnWeekDayApplication {
	@Bean
	public LocalDate setLocalDate() {
		System.out.println(
				"SpringBootAssignment01DependencyInjectionWishMessageBasedOnWeekDayApplication.setLocalDate()");
		return LocalDate.now();
	}
	public static void main(String[] args) {
		System.out.println("SpringBootAssignment01DependencyInjectionWishMessageBasedOnWeekDayApplication.main(start)");
		ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootAssignment01DependencyInjectionWishMessageBasedOnWeekDayApplication.class, args);
		
		WishMessageGenerator wmg = ctx.getBean("wmg", WishMessageGenerator.class);
		wmg.generateWishMessage();
		ctx.close();
		System.out.println("SpringBootAssignment01DependencyInjectionWishMessageBasedOnWeekDayApplication.main(end)");
	}

}
