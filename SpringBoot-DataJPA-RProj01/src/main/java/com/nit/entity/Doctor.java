// Entity Class
package com.nit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="doctorManagementPractice")
public class Doctor {
	@Id
	@Column(name="DID")
	private Integer did;
	
	@Column(name="docName", length=30)
	private String dname;
	
	@Column(name="docQLFY", length=30)
	private String qlfy;
	

	@Column(name="income")
	private Long income;

	@Column(name="mobileNo")
	private Long mobNo;
	
	@Column(name="specialization", length=30)
	private String specialization;
}
