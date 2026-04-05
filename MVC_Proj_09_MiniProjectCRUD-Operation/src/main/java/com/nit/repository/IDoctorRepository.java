package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.Doctor;

public interface IDoctorRepository extends JpaRepository<Doctor, Integer> {

}
