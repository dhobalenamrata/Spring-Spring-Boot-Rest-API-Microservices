package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.CallerTuneInfo;

public interface ICallerTuneRepository extends JpaRepository<CallerTuneInfo, Integer> {

}
