package com.nit.entity;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
public class MarriageSeeker implements Serializable {
	@Id
	@GeneratedValue
	private Long id;
	
	@NonNull
	@Column(length = 20)
	private String name;
	
	@NonNull
	@Column(length = 25)
	private String addr;
	
	@NonNull
	@Lob
	private byte[] photo;
	
	@NonNull
	private LocalDate dob;
	
	@NonNull
	@Lob
	private char[] biodata;
	@NonNull
	private Boolean isIndian;
	
}
