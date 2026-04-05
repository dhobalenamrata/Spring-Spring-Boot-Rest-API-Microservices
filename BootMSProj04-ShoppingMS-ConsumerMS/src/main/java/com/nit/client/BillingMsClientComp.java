package com.nit.client;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BillingMsClientComp {
	@Autowired
	private LoadBalancerClient client;
	
	public ResponseEntity<String> invokeDoBilling(){
		System.out.println("Client comp class name :: "+client.getClass());
		
		//get target MS of Less Load Factor instance service instance from Eureka server
		ServiceInstance si = client.choose("BillingMs");
		
		//get end point details
		//Here we are manually picking up the instances
		URI url = si.getUri(); //it gives http://localhost:7071
		
		//complate the url
		String urlInfo = url+"/billing-api/bill";
		
		//Create RestTemplate class object
		RestTemplate template = new RestTemplate();
		
		//invoke the Target MS EndPoint
		ResponseEntity<String> resp = template.exchange(urlInfo, //Target Url
														HttpMethod.GET, // HttpMethod
														null, //Headers if needed
														String.class);//Response Entity Type
		
		return resp;		
	}
	
	
}
