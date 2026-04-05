package com.nit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="JPA_Doctor_Info")
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class Doctor {
	@Column(name="doc_id")
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer docId;
	
	
	@Column(name="doc_name", length = 25)
	@NonNull
	private String docName;
	
	@Column(name="doc_specification", length = 20)
	@NonNull
	private String specification;
	
	@Column(name="income")
	@NonNull
	private Double income;
}
