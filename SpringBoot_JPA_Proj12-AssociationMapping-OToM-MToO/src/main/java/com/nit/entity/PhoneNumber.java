package com.nit.entity;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@RequiredArgsConstructor
//       Child class
public class PhoneNumber implements Serializable {
	@Id
	@SequenceGenerator(name="gen1", sequenceName = "REG_NO_SEQ", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	private Integer regNo;
	
	@NonNull
	private Long mob;
	
	@Column(length = 20)
	@NonNull
	private String provider;
	
	@Column(length = 20)
	@NonNull
	private String numberType;
	
	@ManyToOne(targetEntity = Person.class, cascade = CascadeType.ALL, 
			fetch = FetchType.EAGER)
	@JoinColumn(name = "PERSON_ID", referencedColumnName = "PID")
	private Person personInfo;

	@Override
	public String toString() {
		return "PhoneNumber [regNo=" + regNo + ", mob=" + mob + ", provider=" + provider + ", numberType=" + numberType
				+ "]";
	}

	public PhoneNumber() {
		super();
		System.out.println("PhoneNumber.PhoneNumber()");
	}
	
	

}	
