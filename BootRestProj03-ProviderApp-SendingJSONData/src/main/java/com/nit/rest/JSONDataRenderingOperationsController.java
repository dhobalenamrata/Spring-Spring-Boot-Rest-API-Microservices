package com.nit.rest;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Actor;
import com.nit.model.Customer;

@RestController
@RequestMapping("/json-api")
public class JSONDataRenderingOperationsController {
	
	@GetMapping("/customer")
	public ResponseEntity<Customer> showCustomerData(){
		Customer cust = new Customer(101, "Raja", "Hyd", 5000.0);
		return new ResponseEntity<Customer>(cust, HttpStatus.OK);
	}
	
	@GetMapping("/actor")
	public ResponseEntity<Actor> showActorData(){
		Actor actor = new Actor(101, "Shahrukh", "mumbai", 90000000.0, 
				new String[]{"red", "green"}, 
				List.of("salman", "ranbir"),
				Set.of(444444444L, 999999999L),
				Map.of("Aadhar",757575, "voterId", 1212121),
				new Customer(122, "raja", "hyd", 666666.0)				
				);
		
		return new ResponseEntity<Actor>(actor, HttpStatus.OK);
	}
	
	@GetMapping("/allCustomers")
	public ResponseEntity<List<Customer>> showCustomersData(){
		Customer cust1 = new Customer(101, "Jagannath", "Nepal", 8999.0);
		Customer cust2 = new Customer(102, "raja", "hyd", 8999.0);
		Customer cust3 = new Customer(103, "xyz", "hyd", 8999.0);
		Customer cust4 = new Customer(104, "asd", "hyd", 8999.0);
		List<Customer> list = List.of(cust1, cust2, cust3, cust4);
		
		return new ResponseEntity<List<Customer>>(list, HttpStatus.OK);
	} 
}
