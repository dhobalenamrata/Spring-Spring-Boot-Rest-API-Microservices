//Controller class
package com.nit.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.nit.service.ISeasonFinderMgmtService;

@Controller
public class SeasonFinderOperationsController {
	@Autowired
	private ISeasonFinderMgmtService service;
	
//	@RequestMapping("/")
	@RequestMapping
	public String showHomePage() {
		System.out.println("SeasonFinderOperationsController.showHomePage()");
		return "welcome"; //LVN
	}

	@RequestMapping("/season")
	public String showSeason(Map<String, Object> map) {
		//use service
		String msg = service.findSeason();
		
		
		//keep the result in model attribute
		map.put("resultMsg", msg);
		
		//return LVN
		return "show_result";
	}
	
//	@RequestMapping({"/report","report1", "report3"})
//	public String showReport1() {
//		System.out.println("SeasonFinderOperationsController.showReport1()");
//		return "show_report1";
//	}
//	@RequestMapping("/REPORT")
//	public String showReport2() {
//		System.out.println("SeasonFinderOperationsController.showReport2()");
//		return "show_report2";
//	}
	
	
	@RequestMapping(value="/report", method=RequestMethod.GET)
	public String showReport1() {
		System.out.println("SeasonFinderOperationsController.showReport1(), (GET mode)");
		return "show_report1";
	}
	@RequestMapping(value="/report", method=RequestMethod.POST)
	public String showReport2() {
		System.out.println("SeasonFinderOperationsController.showReport2(), (POST mode)");
		return "show_report2";
	}
	
}
