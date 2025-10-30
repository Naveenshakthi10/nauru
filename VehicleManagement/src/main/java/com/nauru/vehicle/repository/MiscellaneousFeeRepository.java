package com.nauru.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nauru.vehicle.model.MiscellaneousFee;

public interface MiscellaneousFeeRepository extends JpaRepository<MiscellaneousFee, Long> {
	@Query("SELECT u  FROM MiscellaneousFee u where status IS NULL")
	List<MiscellaneousFee> findByName();
	
	
	

}
