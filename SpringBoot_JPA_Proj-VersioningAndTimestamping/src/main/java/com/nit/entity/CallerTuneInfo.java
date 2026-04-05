package com.nit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="callertuneInfo")
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class CallerTuneInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer tId;
	
	@Column(length = 20)
	@NonNull
	private String tName;
	
	@Column(length = 20)
	@NonNull
	private String moviename;
	
	@Version
	@Column(name="updateCount")
	private Integer updateCount;
	
	@CreationTimestamp
	@Column(name="createOn")
	private LocalDateTime serviceOptOn;
	
	@UpdateTimestamp
	@Column(name="updatedOn")
	private LocalDateTime lastlyUpdatedOn;
}
