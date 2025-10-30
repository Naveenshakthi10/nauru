package com.nauru.vehicle.service;

import java.util.List;
import java.util.Map;

import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.PaymentInfo;
import com.nauru.vehicle.model.ownerDetails;

public interface InvoiceService {
	
	public void save(PaymentInfo payment);
	public InvoiceInfo update(InvoiceInfo payment);
	public PaymentInfo getPayment(Long id);
	public List<PaymentInfo> getAllPayments();
	public Long save(InvoiceInfo invoiceInfo);
	public List<InvoiceInfo> getAllInvoices();
	public InvoiceInfo getInvoiceInfo(Long id);
//	******************************************jeen**************
	public List<InvoiceInfo> getInvoiceInfoForWordReport(String ownerName);
	public Map<String, Object> prepareInvoiceContent(int[] app_id);
	public Map<String, Object> prepareInsInvoiceContent(int[] app_id);
	public List<InvoiceInfo> checkInvoiceDuplicates(String invoicenum);
	public List<InvoiceInfo> SearchInvoice(String searchvalue);
	public Long getInvoiceCount();
	// Page<InvoiceInfo> filterby(int filterby,Pageable pageable);
	public List<InvoiceInfo>  SearchbyOwner(String searchvalue);
//	pdf report keyup function
	public List<ownerDetails> getUserName(String ownerName);
	public List<ownerDetails> getUserNameInvoice(String ownerName);


}

