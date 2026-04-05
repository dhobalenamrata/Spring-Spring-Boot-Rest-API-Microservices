package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.model.Hospital;
import com.nit.service.HospitalService;

@Controller("control")
public class HospitalController {
	
	@Autowired
	HospitalService service;
	
	public int addHospitalData(Hospital hs) throws Exception {
		return service.insertHospitalData(hs);
	}
}
