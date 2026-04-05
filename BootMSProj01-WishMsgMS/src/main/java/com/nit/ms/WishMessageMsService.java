package com.nit.ms;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//RestFull WebService
@RestController
@RequestMapping("/wish-api")
public class WishMessageMsService {
	@Value("${spring.application.instance-id}")
	private String instanceId;
	
	
	@GetMapping("/message")
	public ResponseEntity<String> showWishMsg(){
		//generate wish msg
		LocalTime dt = LocalTime.now();
		
		//get current hour
		int hour = dt.getHour();
		String msg = null;
		if(hour<12) {
			msg = "Good Morning";
		}else if(hour<16) {
			msg = "Good Afternoon";
		}else if(hour<20) {
			msg = "Good Evening";
		}else {
			msg = "Good Night";
		}
		System.err.println("Instance id :: "+instanceId);
		return new ResponseEntity<String>(msg+"! Instance id : "+instanceId, HttpStatus.OK);		
		
	}
	
}