package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component
public class Dummy {
	public Dummy() {
		System.out.println("Dummy.Dummy()");
	}
	public void m1() {
		System.out.println("hello");
	}
}
