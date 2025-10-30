package com.nauru.visa.dao;

import java.util.List;

import com.nauru.visa.models.Dashboardmapper;

public interface DashboardDao {
	
	public List<Dashboardmapper> IssuedVisaCount(String year);
	public List<String> countByType();
	public List<Dashboardmapper> getVisaCountByType(String visa_type, String year);
	public List<Dashboardmapper> getVisaCountbyclass(String visa_type, String classification, String year);
	public Long getaverageCounttype(String visa_type, String year);
	
	public List<Dashboardmapper> getPassengerList(Long type, String year);
	
	public List<Dashboardmapper> getTotal(String graph_type , String year);
	List<Dashboardmapper> IssuedRenewalVisaCount(String year);
	public List<Dashboardmapper> getVisaCountByTypeRenewal(String visa_type , String year);
	
	public List<Dashboardmapper> getVisaCountbyclassRenewal(String visa_type,String classification, String year);
	public List<Dashboardmapper> getTotalRenewal(String graph_type, String year);
	
	public Long getaverageCounttypeRenewal(String visa_type, String year);
	

}
