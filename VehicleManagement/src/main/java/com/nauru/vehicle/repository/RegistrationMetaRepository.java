package com.nauru.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.RegistrationMeta;

@Repository("registrationMetaRepository")
public interface RegistrationMetaRepository extends JpaRepository<RegistrationMeta, Long> {
	
	@Query("SELECT r FROM RegistrationMeta r WHERE r.invoiceId = ?1")
	List<RegistrationMeta> findByInvoiceId(int invoiceId);

}
