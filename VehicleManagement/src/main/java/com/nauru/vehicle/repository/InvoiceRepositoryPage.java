package com.nauru.vehicle.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nauru.vehicle.model.InvoiceInfo;

public interface InvoiceRepositoryPage extends JpaRepository<InvoiceInfo, Long>{
	
	@Query("select a from InvoiceInfo a where status=?1")
	Page<InvoiceInfo> filterby(int filterby,Pageable pageable);
	
	@Query("select a from InvoiceInfo a where status=2 or status=9 ")
	Page<InvoiceInfo> filterbyCancel(Pageable pageable);

}
