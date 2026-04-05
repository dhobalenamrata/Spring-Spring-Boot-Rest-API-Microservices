package com.nit.sbeans;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.NoArgsConstructor;
import lombok.ToString;

@Component("wmg")
@NoArgsConstructor
@ToString
public class WishMessageGenerator {
	@Autowired
	private LocalTime lt;
	
	public String generateWishMessage() {
		System.out.println("WishMessageGenerator.generateWishMessage()");
		int hour = lt.getHour();
		
		if(hour>=0 && hour<=12) {
			return "Good Morning...";
		} else if(hour<17) {
			return "Good Afternoon...";
		} else if(hour<20) {
			return "Good Evening...";
		} else {
			return "Good Night...";
		}
	}
}
