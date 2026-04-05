package com.nit.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.nit.model.Customer;

@Controller
public class DataRenderingController {
	@GetMapping("/report")
	public String showReport(Map<String, Object> map) {
		//add model attributes
		map.put("nickNames", new String[] {"king","rani", "pooja", "pinky", "babli" });
		map.put("friends", List.of("Chanchal","Gakoul", "Vikram"));
		map.put("phones", Set.of(9999999l, 2222222222l, 4444444444l, 666666666l));
		map.put("idDetails", Map.of("adhaarNo",151515, "panNo", 424242,"voterId", 6363636));
		
		//adding model attribute(model class object)
//		Customer cust = new Customer(101, "raja", "hyd", 89000D);
//		map.put("custData", cust);
		
		
		//adding model attributes(List of model class object)
		Customer cust = new Customer(101, "raja", "hyd", 89000D);
		Customer cust1 = new Customer(102, "janu", "hyd", 89000D);
		Customer cust2 = new Customer(103, "manu", "hyd", 89000D);
		Customer cust3 = new Customer(104, "namu", "hyd", 89000D);
		Customer cust4 = new Customer(105, "xyz", "hyd", 89000D);
		
		List<Customer> list = List.of(cust, cust1, cust2, cust3, cust4);
		map.put("custList1", list);
		
		
		return "result";
	}
	
	
}
