package com.nit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.MarriageSeeker;
import com.nit.repository.IMatrimonyRepoMgmt;

@Service
public class MatrimonyServiceMgmt implements IMatrimonyServiceMgmt{
	@Autowired
	private IMatrimonyRepoMgmt mr;
	@Override
	public String registerMarriageSeekier(MarriageSeeker ms) {
		return "Marriage Seeker Info with id value "+mr.save(ms).getId();
	}

	@Override
	public Optional<MarriageSeeker> searchMarriageSeekerById(Long id) {
		// TODO Auto-generated method stub
		return mr.findById(id);
	}

}
