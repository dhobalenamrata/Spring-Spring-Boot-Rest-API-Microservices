package com.nit.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Actor;
import com.nit.model.Customer;

@RestController
@RequestMapping("/customer-api")
public class CustomerOperationsController {
	
	@PostMapping("/register")
	public ResponseEntity<String> registerCustomer(@RequestBody Customer cust){
		System.out.println("Customer obj data :: "+cust);
		
		return new ResponseEntity<String>(cust.toString(), HttpStatus.OK);		
	}
	
	@PostMapping("/register-actor")
	public ResponseEntity<String> regsiterActor(@RequestBody Actor actor){
		System.out.println("Actor object data : "+actor);
		
		return new ResponseEntity<String>(actor.toString(), HttpStatus.OK);
	}
	
	@PostMapping("/register-customers")
	public ResponseEntity<String> registerBulkCustomers(@RequestBody List<Customer> list){
		System.out.println("Customers List : "+list);
		
		return new ResponseEntity<String>(list.toString(), HttpStatus.OK);
		
	}
}
