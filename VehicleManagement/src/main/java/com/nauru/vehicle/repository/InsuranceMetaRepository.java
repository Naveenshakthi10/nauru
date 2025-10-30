package com.nauru.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.InsuranceMeta;

@Repository("insuranceMetaRepository")
public interface InsuranceMetaRepository extends JpaRepository<InsuranceMeta, Long>{

	//Long save(Long id);
	 List<InsuranceMeta> findBystatus(int id);
	 
	 @Query("SELECT i FROM InsuranceMeta i WHERE i.invoiceId = ?1")
	 List<InsuranceMeta> findByInvoiceId(int invoiceId);
}
