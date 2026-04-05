package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("cktr")
public class Cricketer {
	@Autowired
	@Qualifier("bat")
	private ICricketBat bat;

	public Cricketer() {
		super();
		System.out.println("Cricketer.Cricketer()");
	}
	
	public String batting() {
		System.out.println("Cricketer.batting()");
		
		// use the dependent class object
		int runs = bat.scoreRun();
		return "Cricketer has scored "+runs+" runs...";
		
	}
	
}
