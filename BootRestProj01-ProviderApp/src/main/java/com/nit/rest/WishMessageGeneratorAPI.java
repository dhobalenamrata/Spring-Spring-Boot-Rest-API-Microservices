package com.nit.rest;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wish-api") //Globel path(Optional)
public class WishMessageGeneratorAPI {
	
	@GetMapping("/wish")
	public ResponseEntity<String> showWishMessage(){
		//Generate the wish message
		LocalDateTime ldt = LocalDateTime.now();
		
		//get current hours
		int hour = ldt.getHour();
		String msg = hour<12?"Good morning":hour<16?"Good afternoon":hour<20?"Good evening":"Good night";
		
		//return ResponseEntity<String> obj
		
		ResponseEntity<String> resp = new ResponseEntity<String>(msg, HttpStatus.OK);
		
		return resp;
	}
}
