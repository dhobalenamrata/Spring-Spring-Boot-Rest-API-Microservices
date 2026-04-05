package com.nit.sbeans;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wmg")
public class WishMessageGenerator {
	@Autowired
	private LocalDate ld;
	
	public void generateWishMessage() {
		System.out.println("WishMessageGenerator.generateWishMessage()");
		DayOfWeek dayOfWeek = ld.getDayOfWeek();
		String day = String.valueOf(dayOfWeek);
		System.out.println("Today is day : "+day);
		if(day.equalsIgnoreCase("Sunday") || day.equalsIgnoreCase("Satureday")) {
			System.out.println("Happy Working Hours...");
		} else {
			System.out.println("Enjoy your weekend...");
		}
	}
	
	@Override
	public String toString() {
		return "WishMessageGenerator [ld=" + ld + "]";
	}
	
}
