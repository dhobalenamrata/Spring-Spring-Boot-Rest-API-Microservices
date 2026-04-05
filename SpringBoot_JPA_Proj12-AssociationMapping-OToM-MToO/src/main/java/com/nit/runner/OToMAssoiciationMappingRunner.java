package com.nit.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.service.IOToMAssoiciationMgmtService;

@Component
public class OToMAssoiciationMappingRunner implements CommandLineRunner {
	
	@Autowired
	private IOToMAssoiciationMgmtService ser;
	
	@Override
	public void run(String... args) throws Exception {
		System.out.println("OToMAssoiciationMappingRunner.run(start)");
//		ser.saveDataUsingParent();
//		ser.saveDataUsingChild();
		
//		ser.loadDataUsingParent();
//		System.out.println("------------------------------------------------------------");
//		System.out.println(ser.deleteByPersonId(953));
//		System.out.println("------------------------------------------------------------");
//		ser.loadDataUsingParent();
		
		
		System.out.println("OToMAssoiciationMappingRunner.run(end)");
	}

}
