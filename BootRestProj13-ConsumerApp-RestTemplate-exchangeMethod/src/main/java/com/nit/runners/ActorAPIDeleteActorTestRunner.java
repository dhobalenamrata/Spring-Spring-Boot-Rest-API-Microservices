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
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.vo.ActorVO;

@Component
public class ActorAPIDeleteActorTestRunner implements CommandLineRunner{

	@Autowired
	private RestTemplate template;
	
	@Override
	public void run(String... args) throws Exception {
		//get the API url
		String url = "http://localhost:4041/BootRestProj10-MiniProject-ActorAPI-ControllerAdvice/actor-api/delete/{start}/{end}";
		
		//Http request factory(required for Patch)
//		template.setRequestFactory(new HttpComponentsClientHttpRequestFactory());
		
		//consume the service
		ResponseEntity<String> response = template.exchange(url, 
														HttpMethod.DELETE,
														null,
														String.class,
														20000000.0, 45000000.0);
		
		System.out.println("Result :: "+response.getBody());		
		System.out.println("Response status code :: "+response.getStatusCode());
				
	}

}
