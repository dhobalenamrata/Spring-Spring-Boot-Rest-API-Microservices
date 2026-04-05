package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@SpringBootApplication
public class BootRestProj12ConsumerApp {

	@Bean(name="template")
	public RestTemplate createTemplate() {
		System.out.println("BootRestProj12ConsumerAppRestTemplateApp.createTemplate()");
		
		return new RestTemplate();
	}
	
	@Bean
	public ObjectMapper objectMapper() {
	    ObjectMapper mapper = new ObjectMapper();
	    mapper.registerModule(new JavaTimeModule());
//	    mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
	    return mapper;
	}
	public static void main(String[] args) {
		SpringApplication.run(BootRestProj12ConsumerApp.class, args);
	}

}
