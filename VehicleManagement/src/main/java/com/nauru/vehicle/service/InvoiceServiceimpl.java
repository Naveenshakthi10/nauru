package com.nauru.vehicle.service;

import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.Dao.ReportDao;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.PaymentInfo;
import com.nauru.vehicle.model.ownerDetails;
import com.nauru.vehicle.repository.InvoiceInfoRepository;
import com.nauru.vehicle.repository.PaymentInfoRepository;

@Service("invoiceservice")
public class InvoiceServiceimpl implements InvoiceService {

	@Autowired
	private PaymentInfoRepository paymentRepository;

	@Autowired
	private InvoiceInfoRepository invoiceInfoRepository;

	@Autowired
	private InsuranceService insuranceservice;

	@Autowired
	private ApplicationService applicationservice;

	@Autowired
	private ReportDao reportDao;

	@Override
	public void save(PaymentInfo payment) {
		// TODO Auto-generated method stub
		paymentRepository.save(payment);

	}

	@Override
	public PaymentInfo getPayment(Long id) {
		// TODO Auto-generated method stub
		return paymentRepository.findOne(id);
	}

	@Override
	public List<PaymentInfo> getAllPayments() {
		// TODO Auto-generated method stub
		return paymentRepository.findAll();
	}

	@Override
	public Long save(InvoiceInfo invoiceInfo) {
		// TODO Auto-generated method stub
		invoiceInfoRepository.save(invoiceInfo);
		return (long) invoiceInfo.getId();
	}

	@Override
	public List<InvoiceInfo> getAllInvoices() {
		// TODO Auto-generated method stub
		return invoiceInfoRepository.findAll();
	}

	@Override
	public InvoiceInfo getInvoiceInfo(Long id) {
		// TODO Auto-generated method stub
		return invoiceInfoRepository.findOne(id);
	}

	@Override
	public List<InvoiceInfo> getInvoiceInfoForWordReport(String ownerName) {
		// TODO Auto-generated method stub
		return invoiceInfoRepository.SearchInvoiceByOwner(ownerName);
	}

	@Override
	public Map<String, Object> prepareInvoiceContent(int[] ids) {
		// TODO Auto-generated method stub
		double total_amount = 0.0;
		String tableContent = "";
		int i = 1;
		List<Object[]> regularFees = applicationservice.getSortedClassfication(ids);
		List<Object[]> insuranceFees = applicationservice.getSortedInsClassification(ids);
		List<Object[]> otherFees = applicationservice.getSortedOtherFees(ids);

		if (regularFees.size() > 0) {
			for (Object[] objects : regularFees) {
				// Long String = ((Integer) objects[0]).longValue();
				String ClassificationName = ((String) objects[1]);
//				===================================================================
//				jeen
//				server------------
 //              Long count = ((BigInteger) objects[2]).longValue();
//				local Machine
                int count = (int) objects[2];
//				======================================================================
				double fees = (double) objects[3];
				double sum = (double) objects[4];
				String plateno = objects[5].toString();
				tableContent = tableContent + "<tr><td>" + i + "</td><td>" + ClassificationName + "<b>(" + plateno
						+ " - Registration)</b></td><td>" + count + "</td><td>" + fees + "</td><td>" + sum
						+ "</td></tr>";
				i++;
				total_amount = total_amount + sum;
			}
		}
		if (insuranceFees.size() > 0) {
			for (Object[] objects : insuranceFees) {
				// Long String = ((Integer) objects[0]).longValue();
				String ClassificationName = ((String) objects[1]);
//				===================================================================
//				jeen
//				server------------
//		        Long count = ((BigInteger) objects[2]).longValue();
//				local machine
				int count = (int) objects[2];
//				=====================================================================

				double fees = (double) objects[3];
				double sum = (double) objects[4];
				String plateno = objects[5].toString();
				tableContent = tableContent + "<tr><td>" + i + "</td><td>" + ClassificationName + "<b>(" + plateno
						+ " - Insurance)</b></td><td>" + count + "</td><td>" + fees + "</td><td>" + sum + "</td></tr>";
				i++;
				total_amount = total_amount + sum;
			}
		}
		if (otherFees.size() > 0) {
			for (Object[] object : otherFees) {
				String oid = (String) object[0];
//				======================================================================
//				jeen
//				 Server--------------
//				Long count = ((BigInteger) object[1]).longValue();
//				localmachine
				int count = (int) object[1];
//				==========================================================================
				String description = (String) object[2];
				double fee = (double) object[3];
				double sum = (double) object[3];
				tableContent = tableContent + "<tr><td>" + i + "</td><td>" + description + "</td><td>" + count
						+ "</td><td>" + fee + "</td><td>" + sum + "</td></tr>";
				i++;
				total_amount = total_amount + sum;
			}
		}
		Map<String, Object> map = new HashMap<>();
		map.put("invoiceContent", tableContent);
		map.put("TotalAmount", total_amount);
		return map;
	}

	@Override
	public Map<String, Object> prepareInsInvoiceContent(int[] ids) {
		// TODO Auto-generated method stub
		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
		double total_amount = 0.0;
		String tableContent = "";
		int i = 1;
		List<Object[]> regularFees = insuranceservice.getSortedClassfication(ids);
		List<Object[]> otherFees = insuranceservice.getSortedOtherFees(ids);
		if (regularFees.size() > 0) {
			for (Object[] objects : regularFees) {
				// Long String = ((Integer) objects[0]).longValue();
				String ClassificationName = ((String) objects[1]);
				Long count = ((BigInteger) objects[2]).longValue();
				double fees = (double) objects[3];
				double sum = (double) objects[4];
				tableContent = tableContent + "<tr><td>" + i + "</td><td>" + ClassificationName + "</td><td>" + count
						+ "</td><td>" + fees + "</td><td>" + sum + "</td></tr>";
				i++;
				total_amount = total_amount + sum;
			}
		}
		if (otherFees.size() > 0) {
			for (Object[] object : otherFees) {
				String oid = (String) object[0];
				Long count = ((BigInteger) object[1]).longValue();
				String description = (String) object[2];
				double fee = (double) object[3];
				double sum = (double) object[4];
				tableContent = tableContent + "<tr><td>" + i + "</td><td>" + description + "</td><td>" + count
						+ "</td><td>" + fee + "</td><td>" + sum + "</td></tr>";
				i++;
				total_amount = total_amount + sum;
			}
		}
		Map<String, Object> map = new HashMap<>();
		map.put("invoiceContent", tableContent);
		map.put("TotalAmount", total_amount);
		return map;
	}

	public List<InvoiceInfo> checkInvoiceDuplicates(String invoicenum) {
		return invoiceInfoRepository.checkInvoiceNumber(invoicenum);

	}

	public List<InvoiceInfo> SearchInvoice(String searchvalue) {
		return invoiceInfoRepository.SearchInvoice(searchvalue);
	}

	public List<InvoiceInfo> SearchbyOwner(String searchvalue) {
		return invoiceInfoRepository.SearchInvoiceByOwner(searchvalue);
	}

	@Override
	public InvoiceInfo update(InvoiceInfo invoiceInfo) {
		// TODO Auto-generated method stub
		invoiceInfoRepository.save(invoiceInfo);
		return invoiceInfo;
	}

	@Override
	public Long getInvoiceCount() {
		// TODO Auto-generated method stub
		return invoiceInfoRepository.getInvoiceCount();
	}

	@Override
	public List<ownerDetails> getUserName(String ownersName) {
		// TODO Auto-generated method stub
		return reportDao.getOwner(ownersName);
	}

	@Override
	public List<ownerDetails> getUserNameInvoice(String ownerName) {
		// TODO Auto-generated method stub
		return reportDao.getOwnerInvoice(ownerName);
	}

}
