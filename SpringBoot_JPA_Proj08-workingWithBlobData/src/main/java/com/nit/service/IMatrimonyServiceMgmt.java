package com.nit.service;

import java.util.Optional;

import com.nit.entity.MarriageSeeker;

public interface IMatrimonyServiceMgmt {
	public String registerMarriageSeekier(MarriageSeeker ms);	
	public Optional<MarriageSeeker> searchMarriageSeekerById(Long id);
}		
