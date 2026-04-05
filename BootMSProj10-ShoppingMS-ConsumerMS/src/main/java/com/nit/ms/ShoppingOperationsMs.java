package com.nit.ms;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.client.IBillingMsClientComp;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/shopping-api")
public class ShoppingOperationsMs {
	
	@Autowired
	private IBillingMsClientComp client;
	
	@GetMapping("/purchase")
	@CircuitBreaker(name="ConsumerMs", fallbackMethod = "doBillingFallback")
	public ResponseEntity<String> doShopping(){	

		System.out.println("ShoppingOperationsMs.doShopping()");
		String msg = "Shirt, Trouser items are purchased...";
		
		//invoke Target MS end point through client component
		ResponseEntity<String> resp = client.invokeDoBilling();
		
		//generate the final result
		String result = msg+" ... "+resp.getBody();
		
		//retrun ResponseEntity Object
		return new ResponseEntity<String>(result, HttpStatus.OK);		
	}
	
	public ResponseEntity<String> doBillingFallback(Exception e){
		System.out.println("ShoppingOperationsMs.doBillingFallback()");


		return new ResponseEntity<String>("Problem in Billing service...", HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
