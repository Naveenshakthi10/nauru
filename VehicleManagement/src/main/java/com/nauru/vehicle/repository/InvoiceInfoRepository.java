package com.nauru.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.InvoiceInfo;

@Repository("invoiceinfoRepository")
public interface InvoiceInfoRepository extends JpaRepository<InvoiceInfo, Long> {
	
	@Query("SELECT a FROM InvoiceInfo a  WHERE a.invoiceNum = ?1")
	List<InvoiceInfo> checkInvoiceNumber(String invoicenumber);
	
	@Query("SELECT a FROM InvoiceInfo a  WHERE a.invoiceNum = ?1")
	List<InvoiceInfo> SearchInvoice(String searchvalue);
	
	@Query("SELECT a FROM InvoiceInfo a  WHERE a.ownerDetails.name = ?1")
	List<InvoiceInfo> SearchInvoiceByOwner(String searchvalue);
	
	@Query("select count(v) from InvoiceInfo v")
	Long getInvoiceCount();
	
	@Query("SELECT a FROM InvoiceInfo a  WHERE a.invoiceNum = ?1")
	 public InvoiceInfo SearchInvoiceName(String searchvalue);
	
//	@Query("select a From InvoiceInfo a WHERE write_date BETWEEN  status=9 ")
//	List<InvoiceInfo> filterbyStatus(String fromDate, String toDate,String Status);

}
