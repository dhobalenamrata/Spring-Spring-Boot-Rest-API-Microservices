package com.nit.model;

import lombok.Data;

@Data
public class Employee {
	private Integer id;
	private String name;
	private String designation;
	private Double salary;
	private Integer deptNo;
	
	private Double grossSalary;
	private Double netSalary;
	
	
	
	
}
