package com.nauru.vehicle.service;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.Dao.ReportDao;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.repository.InvoiceInfoRepository;
import com.nauru.vehicle.repository.VehicleClassificationRepository;


@Service("reportService")
public class ReportServiceImpl implements ReportService {



@Autowired
ReportDao reportDao;

@Autowired
private VehicleClassificationRepository classificationRepository;

@Autowired
private InvoiceInfoRepository invoiceRep;


@Override
public List<Object[]> getDailyReportWithInvoice(String toDayDate) {
	// TODO Auto-generated method stub
	return reportDao.getInsuranceReportWithInvoice(toDayDate);
}

@Override
public List<Object[]> getMonthlyReportWithInvoice(String fromDate, String todate) {
	// TODO Auto-generated method stub
	return reportDao.getMonthlyExcelReportWithInvoice(fromDate, todate);
}

@Override
public  List<Object[]> getDailyReport(String todayDate) {
	// TODO Auto-generated method stub
	
	
	return reportDao.getInsuranceReport(todayDate);
}


@Override
public List<Object[]> getMonthlyReport(String fromDate, String todate) {
	// TODO Auto-generated method stub
	return reportDao.getMonthlyExcelReport(fromDate, todate);
}

@Override
public VehicleClassification getFindById(Long id) {
	// TODO Auto-generated method stub
	return classificationRepository.getOne(id);
}

public List<Object[]> getExpiredReport(String fromdate,String todate){
	return reportDao.getExpiredReport(fromdate, todate);
	
}

@Override
public List<Object[]> getExpiredReportALL() {
	// TODO Auto-generated method stub
	return reportDao.getExpiredReportALL();
}

@Override
public List<AppMeta> getCustomerReport(int[] ids) {
	// TODO Auto-generated method stub
	return reportDao.getCustomerReport(ids);
}

@Override
public List<RentalInfo> getRentalReport(Map<String,String> param) {
	// TODO Auto-generated method stub
	return reportDao.getRentalReport(param);
}

@Override
public List<Object[]> getinvoicePaidUnpaid(String fromDate, String toDate, String status) {
	// TODO Auto-generated method stub
	return reportDao.getInvoiceReport(fromDate, toDate, status);
}

@Override
public InvoiceInfo getFindByIds(Long id) {
	// TODO Auto-generated method stub
	return invoiceRep.findOne(id);
}

	


}
