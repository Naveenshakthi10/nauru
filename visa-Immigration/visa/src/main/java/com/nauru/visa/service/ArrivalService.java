package com.nauru.visa.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.models.ArrivalHelper;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.ScanInfo;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.inOut;

@Transactional
public interface ArrivalService {
	
	public boolean visa_required(String country_code);
	public boolean isVisa_available(String passport_num);
	public boolean isBlacklisted(String passport_num);
	public boolean isDeported(String passport_num, String nationality);
	public boolean isTravelban(String passport_num, String nationality);
	
	public boolean eligibleOnArrival(String passport_num, String nationality);
	public PassportInfo getpassportDetails(String passport_num);
	public Long SavePassportInfo(PassportInfo passport);
	public List<Map<String, Object>> getVisaDetails(String passport_num, String nationality);
	
	
	public PassengerInfo getPassenger(Long id);
	
	public Long updatePassenger(PassengerInfo passenger);
	
	public Long SavePassengerInfo(PassengerInfo passenger);
	
	public ArrayList<ArrivalHelper> getAllArrivals();
	
	public Long saveScanInfo(ScanInfo scan);
	public ScanInfo getLastInserted();
	
	public boolean pollDB();
	public List<ArrivalHelper> getbyStatus(List<ArrivalHelper>arrival, String Status);
	
	public PassportInfo getPassportrow(Long id);
	public VisaInfo getVisaByID(Long id);
	
	public Long getLastVisaNumber();
	
	
	//report
	public ArrayList<ArrivalHelper> getAllArrivalsbydate( Date d1, Date d2,String fn) ;

	public ArrayList<ArrivalHelper> getAllArrivalsbydate( Date d1, Date d2) ;
	
	public ArrayList<ArrivalHelper> getAllArrivalsbydateFlight( String flightno) ;

	

	public List<Flight_info> getallFlights();
	//arrival
	public Long getCategoryID(String visatype, String category);
	public Flight_info getFlightType(String flight_num);
	
	
	//inout passengers
	public Long SaveinOutPassengers(inOut inout);
	
    public Long updateinOutPassengers(inOut inout);
	
	public inOut getinOutByID(Long id);
	
	public inOut getinOutBypassportID(Long id);
	
	public inOut getAllinOut();
	
	public VisaInfo getVisaByNumber(String  visa_number);
	public int getOverstayedStatus(Long pass_id, Long visa_id);
	
	public boolean blacklistedConditions(String surName, String lastName, String dob);
	
	public List<ArrivalHelper> getArrivalSearchResult(String searchValue, String filterBy);
	public Long updateVisaInfo(VisaInfo visa);
	
	public Long RemovePassenger(Long id);
	
	public CountryInfo getCountyByCode(String code);
	



	
		
}