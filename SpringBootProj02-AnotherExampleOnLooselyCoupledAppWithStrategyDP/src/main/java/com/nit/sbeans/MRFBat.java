package com.nit.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("mrfBat")
public class MRFBat implements ICricketBat {

	
	public MRFBat() {
		super();
		System.out.println("MRFBat.MRFBat()");
	}

	@Override
	public int scoreRun() {
		System.out.println("MRFBat.scoreRun()");		
		return  new Random().nextInt(200);
	}

}
