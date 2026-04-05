package com.nit.model;

import lombok.Data;

@Data	
public class Student {
	private Integer sno;
	private String sname;
	private String sadd;
	private Double avg;
	
	public Student() {
		System.out.println("Student.Student() 0 Param constructor");
	}
}
