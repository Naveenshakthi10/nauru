package com.nauru.vehicle.repository;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.RentalInfo;
@Repository
public interface RentalInfoRepository extends JpaRepository<RentalInfo, Integer>{
	@Query("select a from RentalInfo a where type=?1 and status=?2 and isInActive=0")
	Page<RentalInfo> typebyAndFilter(String typeby, int filterby,Pageable pageable);
	
	@Query("select a from RentalInfo a where type=?1 and isExpired=?2 and isInActive=0")
	Page<RentalInfo> typebyAndFilterExpired(String typeby, int filterby,Pageable pageable);
	
	@Query("select a from RentalInfo a where isInActive=1 and type=?1")
	Page<RentalInfo> cancelledTypeby(String typeby,Pageable pageable);
	
	@Query("select a from RentalInfo a where status=?1 and isInActive=0")
	Page<RentalInfo> filterby(int filterby,Pageable pageable);
	
	@Query("select a from RentalInfo a where isExpired=?1 and isInActive=0")
	Page<RentalInfo> filterbyExpired(int filterby,Pageable pageable);
	
	@Query("select a from RentalInfo a where isInActive=1")
	Page<RentalInfo> cancelled(Pageable pageable);
	
	
	@Query("select a from RentalInfo a where type=?1")
	Page<RentalInfo> typeby(String typeby,Pageable pageable);
	
	@Query("SELECT a FROM RentalInfo a WHERE a.invoice = ?1")
	List<RentalInfo> findByInvoiceId(InvoiceInfo invoice);
	
//	@Query("SELECT a FROM InvoiceInfo a  WHERE a.invoiceNum = ?1")
//	public InvoiceInfo SearchInvoiceName(String searchvalue);

	@Query("SELECT a FROM RentalInfo a WHERE a.renewIds=?1")
	public RentalInfo SearchRentalName(String renewId);
	
//	@Query("UPDATE RentalInfo SET mapproval = 1 WHERE id=?1")
//	public String updateManager(int id);
//	
//	@Query("UPDATE RentalInfo SET sverification = 1 WHERE id=?1")
//	public String updateSupervisor(int id);

	
}
