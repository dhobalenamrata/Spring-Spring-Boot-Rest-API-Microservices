package com.nit.runners;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.vo.ActorVO;

//@Component
public class ActorAPIRegisterTestRunner implements CommandLineRunner{

	@Autowired
	private RestTemplate template;
	@Autowired
	private ObjectMapper mapper;
	
	@Override
	public void run(String... args) throws Exception {
		//get the API url
		String url = "http://localhost:4041/BootRestProj10-MiniProject-ActorAPI-ControllerAdvice/actor-api/register";
	
		//json body
		String data = "{ \"aname\": \"Amitabh Bachchan\",\r\n"
				+ "  \"category\": \"Senior Actor\",\r\n"
				+ "  \"fee\": 25000000.00,\r\n"
				+ "  \"industry\": \"Bollywood\",\r\n"
				+ "  \"dob\": \"1942-10-11T10:20:30.852\"\r\n"
				+ "}";
		
		//Http request header
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		//prepare HttpEntity<String> object having body & headers
		HttpEntity<String> request = new HttpEntity<String>(data,headers);
		
		//consume the service
		ResponseEntity<String> response = template.exchange(url, 
														HttpMethod.POST, 
														request, 
														String.class);
		
		System.out.println("Result :: "+response.getBody());		
		System.out.println("Response status code :: "+response.getStatusCode());
				
	}

}
