//Employee.java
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
@Table(name="employee_data_source")
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Employee {
	
//	@Id
//	@SequenceGenerator(name = "gen1", sequenceName="E_SEQUENCE", initialValue = 1000, allocationSize=1)
//	@GeneratedValue(generator="gen1", strategy=GenerationType.SEQUENCE)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NonNull
	@Column(length = 20)
	private String name;
	
	@NonNull
	@Column(length = 20)
	private String designation;
	
	@NonNull
	private Double salary;
	
	@NonNull
	private Integer deptno;
	
//  META Data Columns	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createDate; //timeStamp feature
	
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDateTime updateDate; //timeStamp feature
	
	@Version
	private Integer updateCount; //Versioning feature
	
	@Column(length = 20, updatable = false)
	private String createdBy;
	
	@Column(length = 20, insertable = false)
	private String updatedBy;
}
