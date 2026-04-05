package com.nit.runners;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.vo.ActorVO;

//@Component
public class ActorAPIFindAllTestRunner implements CommandLineRunner{

	@Autowired
	private RestTemplate template;
	@Autowired
	private ObjectMapper mapper;
	
	@Override
	public void run(String... args) throws Exception {
		//get the API url
		String url = "http://localhost:4041/BootRestProj10-MiniProject-ActorAPI-ControllerAdvice/actor-api/all";
	
		//consume/invoke the API endpoint
		ResponseEntity<List<ActorVO>> response = template.exchange(url, 
															HttpMethod.GET,
															null,
															new ParameterizedTypeReference<List<ActorVO>>() {});
				
		List<ActorVO> list = response.getBody();
		
		list.forEach(System.out::println);
		
		
	}

}
