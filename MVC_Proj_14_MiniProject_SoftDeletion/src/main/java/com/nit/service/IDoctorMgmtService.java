package com.nit.service;

import java.util.List;

import com.nit.entity.Doctor;

public interface IDoctorMgmtService {
	public List<Doctor> showAllDoctors();
	public String registerDoctor(Doctor doc);
	public Doctor fetchDoctorById(int id);
	public String editDoctor(Doctor doc);	
	public String deleteDoctorById(int id);
	
}
