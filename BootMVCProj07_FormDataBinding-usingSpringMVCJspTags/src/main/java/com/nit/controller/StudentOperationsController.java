package com.nit.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.model.Student;

@Controller
public class StudentOperationsController {
	@GetMapping("/")
	public String showHomePage() {
		//return LVN
		return "welcome";
	}
	
	@GetMapping("/register")
	public String showFormPage(@ModelAttribute("stud") Student st){
		//return LVN
		return "stud_register_form";
	}
	
	@PostMapping("/register")
	public String registerStudent(Map<String, Object> map, 
			@ModelAttribute("stud") Student st) { //for processing form page submission
		
		System.out.println("Model class object data :: "+st);
		//B. logic
		String result = null;
		if(st.getAvg()<35) 
			result="Fail";
		else
			result="Pass";
		
		//Keep result in model Attribute(SHared memory)
		map.put("resMsg", result);
		
		//return LVN
		return "show_result";
		
	}
	
	
}
