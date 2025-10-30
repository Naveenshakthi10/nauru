package com.nauru.vehicle.Dao;

import java.util.List;
import java.util.Map;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.ownerDetails;

public interface ReportDao {
	public List<Object[]> getInsuranceReportWithInvoice(String todayDate);
	public List<Object[]> getMonthlyExcelReportWithInvoice(String fromDate,String toDate);
	public List<Object[]> getInsuranceReport(String todayDate);
	public List<Object[]> getMonthlyExcelReport(String fromDate,String toDate);
    public List<Object[]> getExpiredReport(String fromdate,String todate);
    public List<Object[]> getExpiredReportALL();
    public List<AppMeta> getCustomerReport(int[] ids);
    public List<RentalInfo> getRentalReport(Map<String,String> param);
    
    public List<ownerDetails> getOwner(String ownersName);
    public List<ownerDetails> getOwnerInvoice(String ownersName);
    
    
    public List<Object[]> getInvoiceReport(String fromDate,String toDate,String status);
}
