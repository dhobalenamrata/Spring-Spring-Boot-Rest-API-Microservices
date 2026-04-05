package com.nit.sbeans;

import org.springframework.context.annotation.Configuration;

@Configuration("cng")
public class CNGEngine implements IEngine {

	@Override
	public void startEngine() {
		System.out.println("CNGEngine.startEngine()");		
	}

	@Override
	public void stopEngine() {
		System.out.println("CNGEngine.stopEngine()");
	}

}
