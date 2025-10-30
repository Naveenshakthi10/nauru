package com.nauru.vehicle.service;


import java.util.List;
import java.util.Map;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.VehicleClassification;

public interface ReportService {
	
	public  List<Object[]> getDailyReport(String todayDate);
	public  List<Object[]> getMonthlyReport(String fromDate,String todate);
	public  VehicleClassification getFindById(Long id);
	public  InvoiceInfo getFindByIds(Long id);
	public  List<Object[]> getDailyReportWithInvoice(String todayDate);
	public  List<Object[]> getMonthlyReportWithInvoice(String fromDate,String todate);
    public List<Object[]> getExpiredReport(String fromdate,String todate);
    public List<Object[]> getExpiredReportALL();
    public List<AppMeta> getCustomerReport(int[] ids);
    public List<RentalInfo> getRentalReport(Map<String,String> param);

    public List<Object[]> getinvoicePaidUnpaid(String fromDate, String toDate, String status);


}
