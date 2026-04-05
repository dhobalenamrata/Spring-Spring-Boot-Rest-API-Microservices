package com.nit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="JPA_DOCTOR_INFO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Doctor {
	@Id
	@SequenceGenerator(name = "gen1", sequenceName="DOCTOR_SEQUENCE", initialValue = 1000, allocationSize=1)
	@GeneratedValue(generator="gen1", strategy=GenerationType.SEQUENCE)
	private Integer doc_id;
	
	
	@Column(length = 20)
	@NonNull
	private String doc_name;
	
	@NonNull
	private Float income;
	
	@Column(length = 20)
	@NonNull
	private String doc_specification;
	
	// METADATA Columns
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createDate; // timeStamp feature
	@UpdateTimestamp
	@Column(updatable = false)
	private LocalDateTime updateDate; // timeStamp feature
	@Version
	private Integer updateCount; // Verssioning Feature
	
	@Column(length = 20, updatable = false)
	private String createdBy;
	@Column(length = 20, insertable = false)
	private String updatedBy;
}	
