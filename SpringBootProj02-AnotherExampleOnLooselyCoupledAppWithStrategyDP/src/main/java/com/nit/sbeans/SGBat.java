package com.nit.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;
@Component("sgBat")
public class SGBat implements ICricketBat {
	
	public SGBat() {
		super();
		System.out.println("SGBat.SGBat()");
	}

	@Override
	public int scoreRun() {
		System.out.println("SGBat.scoreRun()");
		return new Random().nextInt(200);
	}
	
}
