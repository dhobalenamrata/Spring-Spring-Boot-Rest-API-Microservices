package com.nit.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


import com.fasterxml.jackson.core.type.TypeReference; // ✅
//import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.vo.ActorVO;

@Component
public class ActorAPIFindAllTestRunner implements CommandLineRunner{
// Telegram session date : 2may2025
	@Autowired
	private RestTemplate template;
	@Autowired
	private ObjectMapper mapper;
	
	@Override
	public void run(String... args) throws Exception {
		//get the API url
		String url = "http://localhost:4041/BootRestProj10-MiniProject-ActorAPI-ControllerAdvice/actor-api/all";
	
		//consume/invoke the API endpoint
		/*
		ResponseEntity<String> response = template.getForEntity(url, String.class);
		System.out.println("response content :: "+response.getBody());
		System.out.println("response status code :: "+response.getStatusCode());
		System.out.println("=============================================================");
		*/
		
		String response = template.getForObject(url,  String.class);
		
		System.err.println("Response content :: "+response);
//		System.exit(0);
		
//		ObjectMapper mapper = new ObjectMapper();
//		List<ActorVO> list = mapper.convertValue(response, new TypeReference<List<ActorVO>>() {});
		List<ActorVO> list =
		        mapper.readValue(response, new TypeReference<List<ActorVO>>() {});
		
		list.forEach(vo->{
			System.out.println(vo);
		});
		
	}

}
