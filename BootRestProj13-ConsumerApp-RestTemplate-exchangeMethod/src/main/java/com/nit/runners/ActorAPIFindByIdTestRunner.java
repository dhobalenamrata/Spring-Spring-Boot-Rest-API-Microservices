package com.nit.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.nit.vo.ActorVO;

//@Component
public class ActorAPIFindByIdTestRunner implements CommandLineRunner {

	@Autowired
	private RestTemplate template;
	@Override
	public void run(String... args) throws Exception {
		//Provider API url
		String url = "http://localhost:4041/BootRestProj10-MiniProject-ActorAPI-ControllerAdvice/actor-api/find/{id}";
		
		//invoke/consume the API endpoint
		ResponseEntity<ActorVO> response = template.exchange(url, 
														  HttpMethod.GET, 
														  null, //no body in GET, so null passed 
														  ActorVO.class, 41);
		
		//display the output
		ActorVO vo = response.getBody();
		System.out.println("Result :: "+vo);
		System.out.println("Response status code :: "+response.getStatusCode());
				
		
	}

}
