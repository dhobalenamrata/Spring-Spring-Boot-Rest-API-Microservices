package com.nit.repository;

import org.springframework.data.repository.CrudRepository;

import com.nit.entity.Doctor;
												// entity(C) @Id property type 
public interface IDoctorRepo extends CrudRepository<Doctor, Integer> {

}
