package com.nit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer-api")
public class CustomerOperationsAPI {
	
	@GetMapping("/show")
	public ResponseEntity<String> showCustomers(){
		System.out.println("CustomerOperationsAPI.showCustomers()");
		return new ResponseEntity<String>("Showing single customer data...", HttpStatus.OK);
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> registerCustomer(){
		System.out.println("CustomerOperationsAPI.registerCustomer()");		
		return new ResponseEntity<String>("Registering the Customer...", HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateCustomer(){
		System.out.println("CustomerOperationsAPI.updateCustomer()");
		return new ResponseEntity<String>("Updating the Customer data...", HttpStatus.OK);
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteCustomer(){
		System.out.println("CustomerOperationsAPI.deleteCustomer()");
		return new ResponseEntity<String>("deleting the customer details...", HttpStatus.OK);
	}
	
	@PatchMapping("/emailUpdate")
	public ResponseEntity<String> emailUpdate(){
		System.out.println("CustomerOperationsAPI.emailUpdate()");
		return new ResponseEntity<String>("Customer's Email udpating....", HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<String> showAllCustomers(){
		System.out.println("CustomerOperationsAPI.showAllCustomers()");
		return new ResponseEntity<String>("Showing all the Customers...", HttpStatus.OK);
	}	
	
}
