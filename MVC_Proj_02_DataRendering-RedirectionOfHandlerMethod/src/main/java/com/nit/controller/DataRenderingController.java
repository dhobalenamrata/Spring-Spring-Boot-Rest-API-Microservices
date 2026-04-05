package com.nit.controller;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DataRenderingController {
	
	@RequestMapping("/process")
	public String process(Map<String, Object> map) {
		System.out.println("DataRenderingController.process()");
		// adding model attribute to share the memory
		map.put("Attr1", "Val1");
		map.put("date", LocalDate.now());
	//  	   fixed kw: destination request path 	
		return "forward:report";
	}
	
	@RequestMapping("/report")
	public String showReport() {
		System.out.println("DataRenderingController.showReport()");
		return "report";
	}
	
	@RequestMapping("/")
	public String welcomePage() {
		System.out.println("DataRenderingController.welcomePage()");
		return "welcome";
	}
}
