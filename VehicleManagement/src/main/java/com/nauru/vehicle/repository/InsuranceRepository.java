package com.nauru.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.InsuranceInfo;

@Repository("insuranceRepository")
public interface InsuranceRepository  extends JpaRepository<InsuranceInfo, Long>{

	//void save(InsuranceMeta insurancemeta);

	//Long save(InsuranceMeta insurancemeta);
	

}
