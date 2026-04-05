package com.nit.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Hospital {
	private long code;
	private String name;
	private String address;
	private long phNo;
	private String mail;
	private String specialization;
}
