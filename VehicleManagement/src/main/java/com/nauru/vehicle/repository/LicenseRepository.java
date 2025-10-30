package com.nauru.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nauru.vehicle.model.LicenseInfo;

public interface LicenseRepository extends JpaRepository<LicenseInfo, Integer> {

	public  LicenseInfo findByEmail(String email);
	
	@Query(value = "SELECT count(id) FROM LicenseInfo")
	public long count();
}
