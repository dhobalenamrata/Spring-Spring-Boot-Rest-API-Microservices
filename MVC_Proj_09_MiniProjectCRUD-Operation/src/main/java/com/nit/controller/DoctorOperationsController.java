package com.nit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nit.entity.Doctor;
import com.nit.service.IDoctorMgmtService;

@Controller
public class DoctorOperationsController {
	@Autowired
	private IDoctorMgmtService docService;
	public DoctorOperationsController(){
		System.out.println("DoctorOperationsController.DoctorOperationsController()");
	}
//	@GetMapping("/")
	@RequestMapping("/")
	public String showHomePage() {
		System.out.println("DoctorOperationsController.showHomePage()");
		return "welcome";
	}
	@RequestMapping("")
	public String showReport(Map<String, Object> map) {
		// use Service
		List<Doctor> listOfAllDoctors = docService.showAllDoctors();
		
		// keeping result in modelAttribute
		map.put("allDoctors", listOfAllDoctors);
		
		// returning LVN
		return "show_report";
	}
}
