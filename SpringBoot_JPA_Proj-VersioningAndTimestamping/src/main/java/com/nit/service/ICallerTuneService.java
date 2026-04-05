package com.nit.service;

import com.nit.entity.CallerTuneInfo;

public interface ICallerTuneService {
	public String saveCallerTune(CallerTuneInfo cti);
	public String updateTuneInfoById(Integer id);
	public CallerTuneInfo showTuneInfoById(Integer id);
}
