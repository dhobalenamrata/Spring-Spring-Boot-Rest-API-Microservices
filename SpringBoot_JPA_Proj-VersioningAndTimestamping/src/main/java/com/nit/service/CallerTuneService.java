package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.nit.entity.CallerTuneInfo;
import com.nit.repository.ICallerTuneRepository;

public class CallerTuneService implements ICallerTuneService{
	@Autowired
	private ICallerTuneRepository tr;
	@Override
	public String saveCallerTune(CallerTuneInfo cti) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateTuneInfoById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CallerTuneInfo showTuneInfoById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
