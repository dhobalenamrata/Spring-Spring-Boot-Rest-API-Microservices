package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ShowHomeController {
	
	public ShowHomeController() {
		super();
		System.out.println("ShowHomeController.ShowHomeController()");
	}

	@RequestMapping("/")
	public String showHomePage() {
		System.out.println("ShowHomeController.showHomePage()");
		
		// returning Logical View Name
		return "welcome";
	}
}
