package com.nit.controller;

import java.util.Date;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.nit.model.Customer;

@Controller
public class CustomerOperationsController {
	
	@GetMapping("/")
	public String showHomePage(Map<String, Object> map){
		//add model 
		map.put("sysDate", new Date());
		map.put("price", new Random(200000000).nextInt());
		map.put("percentage", 0.8f);
		map.put("distance", 525050505252522L);
		return "welcome";
	}
	@GetMapping("register")
	public String registerCustomer(@ModelAttribute("cust") Customer customer ){
		return "customer_registration_form";
	}
	
}
