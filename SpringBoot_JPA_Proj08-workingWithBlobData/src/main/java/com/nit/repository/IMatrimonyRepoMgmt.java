package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.MarriageSeeker;

public interface IMatrimonyRepoMgmt extends JpaRepository<MarriageSeeker, Long> {

}
