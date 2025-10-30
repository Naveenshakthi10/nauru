package com.nauru.visa.service;

import java.util.ArrayList;

import org.springframework.transaction.annotation.Transactional;


@Transactional
public interface DashboardService {
	
	public ArrayList<Integer> getVisaCount(String year);
	public ArrayList<Integer>  getVisaCountByType(String visa_type,String year);
	public ArrayList<Integer>  getVisaCountbyclass(String visa_type, String classification, String year);
	public Long getaverageCounttype(String visa_type, String year);
	
	public ArrayList<Integer>  getPassengerList(Long type, String year);
	
	public ArrayList<Integer> getTotal(String graph_type, String year);
	
	


}
