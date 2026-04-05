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
		
		// returning logical view name
		return "show_data";
	}

	@RequestMapping("/")
	public String welcomePage() {
		System.out.println("DataRenderingController.welcomePage()");
		return "welcome";
	}
	// if handler method returns null then request path of the method will be taken as LVN
//	@RequestMapping("/process")
	public String process1(Map<String, Object> map) {
		System.out.println("DataRenderingController.process()");
		// adding model attribute to share the memory
		map.put("Attr1", "Val1");
		map.put("date", LocalDate.now());
		
		return null;
	}
	
	@RequestMapping("/report")
	public String showReport() {
		System.out.println("DataRenderingController.showReport()");
		return "report";
	}
	
	
}
