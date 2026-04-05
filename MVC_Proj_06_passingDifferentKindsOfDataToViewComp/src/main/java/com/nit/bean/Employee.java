package com.nit.bean;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Employee {
	private Integer eId;
	private String name;
	private Double salary;
	public Employee(Integer eId, String name, Double salary) {
		super();
		this.eId = eId;
		this.name = name;
		this.salary = salary;
	}
	
	
}
