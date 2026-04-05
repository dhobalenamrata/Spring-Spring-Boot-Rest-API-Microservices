package com.nit.ms;

import java.util.Random;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/billing-api")
public class BillingOperationsMs {
	
	@Value("${spring.application.instance-id}")
	private String instanceId;
	@Value("${server.port}")
	private Integer port;
		
	
	public BillingOperationsMs() {
		System.out.println("BillingOperationsMs :: 0 param constructor...");		
	}


    @GetMapping("/")
    public String home() {
        return "Billing Service is running 🚀";
    }

	@GetMapping("/bill")
	public ResponseEntity<String> doBilling(){
		//generate billAmt
		long billAmt = new Random().nextLong(1000000);
		
		return new ResponseEntity<String>("Bill amount :"+billAmt+" .. "+instanceId+" .. "+port, HttpStatus.OK);
		
	}
}
