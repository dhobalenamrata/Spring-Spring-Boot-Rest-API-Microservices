package com.nit.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("ssBat")
public class SSBat implements ICricketBat {

	
	public SSBat() {
		super();
		System.out.println("SSBat.SSBat()");
	}

	@Override
	public int scoreRun() {
		System.out.println("SSBat.scoreRun()");
		return new Random().nextInt(200);
	}

}
