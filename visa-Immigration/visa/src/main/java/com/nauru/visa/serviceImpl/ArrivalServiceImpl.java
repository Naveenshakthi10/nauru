package com.nauru.visa.serviceImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.visa.dao.ArrivalDao;
import com.nauru.visa.models.ArrivalHelper;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.ScanInfo;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.inOut;
import com.nauru.visa.service.ArrivalService;

@Service("ArrivalService")
public class ArrivalServiceImpl implements ArrivalService {
	
	@Autowired
	public ArrivalDao arrivaldao;

	@Override
	public boolean visa_required(String country_code) {
		// TODO Auto-generated method stub
		return arrivaldao.visa_required(country_code);
	}

	@Override
	public boolean isVisa_available(String passport_num) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isBlacklisted(String passport_num) {
		// TODO Auto-generated method stub
		return arrivaldao.isBlacklisted(passport_num);
	}

	@Override
	public List<Map<String, Object>> getVisaDetails(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		return arrivaldao.getVisaDetails(passport_num, nationality);
	}

	@Override
	public boolean eligibleOnArrival(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		return arrivaldao.eligibleOnArrival(passport_num, nationality);
	}

	@Override
	public PassportInfo getpassportDetails(String passport_num) {
		// TODO Auto-generated method stub
		return arrivaldao.getpassportDetails(passport_num);
	}

	@Override
	public Long SavePassportInfo(PassportInfo passport) {
		// TODO Auto-generated method stub
		
		return arrivaldao.SavePassportInfo(passport);
		
	}

	@Override
	public Long SavePassengerInfo(PassengerInfo passenger) {
		// TODO Auto-generated method stub
		return arrivaldao.SavePassengerInfo(passenger);
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivals() {
		// TODO Auto-generated method stub
		return arrivaldao.getAllArrivals();
	}

	@Override
	public Long saveScanInfo(ScanInfo scan) {
		// TODO Auto-generated method stub
		return arrivaldao.saveScanInfo(scan);
	}

	@Override
	public ScanInfo getLastInserted() {
		// TODO Auto-generated method stub
		return arrivaldao.getLastInserted();
	}

	@Override
	public PassengerInfo getPassenger(Long id) {
		// TODO Auto-generated method stub
		return arrivaldao.getPassenger(id);
	}

	@Override
	public Long updatePassenger(PassengerInfo passenger) {
		// TODO Auto-generated method stub
		return arrivaldao.updatePassenger(passenger);
	}

	@Override
	public boolean pollDB() {
		// TODO Auto-generated method stub
		return arrivaldao.pollDB();
	}
	
	
    
	@Override
	public List<ArrivalHelper> getbyStatus(List<ArrivalHelper>arrival,String Status) {
		// TODO Auto-generated method stub
		System.out.println("Dao status:"+Status);
		List<ArrivalHelper> arr= new ArrayList<ArrivalHelper>();
		for(ArrivalHelper arrivalhelper : arrival)
		{
			if(Status.trim().equals("approved"))
			{
				System.out.println("inside arrival if"+Status);
				if(Arrays.asList(Status).contains(arrivalhelper.getStatus())){
					arr.add(arrivalhelper);
				
				}
			}
			if(Status.trim().equals("inprogress"))
			{
				System.out.println("inside arrival if"+Status);
				if(Arrays.asList(Status).contains(arrivalhelper.getStatus())){
					arr.add(arrivalhelper);
				
				}
			}
			if(Status.trim().equals("onhold"))
			{
				System.out.println("inside arrival if"+Status);
				if(Arrays.asList(Status).contains(arrivalhelper.getStatus())){
					arr.add(arrivalhelper);
				
				}
			}
			if(Status.trim().equals("rejected"))
			{
				System.out.println("inside arrival if"+Status);
				if(Arrays.asList(Status).contains(arrivalhelper.getStatus())){
					arr.add(arrivalhelper);
				
				}
			}
			if(Status.trim().equals("overstayed"))
			{
				System.out.println("inside arrival if"+Status);
				if(Arrays.asList(Status).contains(arrivalhelper.getStatus())){
					arr.add(arrivalhelper);
				
				}
			}
			
			if(Status.trim().equals("override"))
			{
				System.out.println("inside arrival if"+Status);
				if(Arrays.asList(Status).contains(arrivalhelper.getStatus())){
					arr.add(arrivalhelper);
				
				}
			}
				
		}
		
		return arr;
	}

	@Override
	public PassportInfo getPassportrow(Long id) {
		// TODO Auto-generated method stub
		return arrivaldao.getPassportrow(id);
	}

	@Override
	public VisaInfo getVisaByID(Long id) {
		// TODO Auto-generated method stub
		return arrivaldao.getVisaByID(id);
	}

	@Override
	public Long getLastVisaNumber() {
		// TODO Auto-generated method stub
		return arrivaldao.getLastVisaNumber();
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivalsbydate(Date d1, Date d2,String fn) {
		// TODO Auto-generated method stub
		return arrivaldao.getAllArrivalsbydate(d1, d2,fn);
	}

	@Override
	public Long getCategoryID(String visatype, String category) {
		// TODO Auto-generated method stub
		return arrivaldao.getCategoryID(visatype, category);
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivalsbydate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return arrivaldao.getAllArrivalsbydate(d1, d2);
	}
	
	@Override
	public List<Flight_info> getallFlights() {
		// TODO Auto-generated method stub
		return arrivaldao.getallFlights();
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivalsbydateFlight(String flightno) {
		// TODO Auto-generated method stub
		return arrivaldao.getAllArrivalsbydateFlight(flightno);
	}

	@Override
	public Flight_info getFlightType(String flight_num) {
		// TODO Auto-generated method stub
		return arrivaldao.getFlightType(flight_num);
	}

	@Override
	public boolean isDeported(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		return arrivaldao.isDeported(passport_num, nationality);
	}

	@Override
	public boolean isTravelban(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		return arrivaldao.isTravelban(passport_num, nationality);
	}

	@Override
	public Long SaveinOutPassengers(inOut inout) {
		// TODO Auto-generated method stub
		return arrivaldao.SaveinOutPassengers(inout);
	}

	@Override
	public Long updateinOutPassengers(inOut inout) {
		// TODO Auto-generated method stub
		return arrivaldao.updateinOutPassengers(inout);
	}

	@Override
	public inOut getinOutByID(Long id) {
		// TODO Auto-generated method stub
		return arrivaldao.getinOutByID(id);
	}

	@Override
	public inOut getinOutBypassportID(Long id) {
		// TODO Auto-generated method stub
		return arrivaldao.getinOutBypassportID(id);
	}

	@Override
	public inOut getAllinOut() {
		// TODO Auto-generated method stub
		return arrivaldao.getAllinOut();
	}

	@Override
	public VisaInfo getVisaByNumber(String visa_number) {
		// TODO Auto-generated method stub
		return arrivaldao.getVisaByNumber(visa_number);
	}

	@Override
	public int getOverstayedStatus(Long pass_id, Long visa_id) {
		// TODO Auto-generated method stub
		return arrivaldao.getOverstayedStatus(pass_id, visa_id);
	}

	@Override
	public boolean blacklistedConditions(String surName, String lastName,
			String dob) {
		// TODO Auto-generated method stub
		return arrivaldao.blacklistedConditions(surName, lastName, dob);
	}

	@Override
	public List<ArrivalHelper> getArrivalSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return arrivaldao.getArrivalSearchResult(searchValue, filterBy);
	}

	@Override
	public Long updateVisaInfo(VisaInfo visa) {
		// TODO Auto-generated method stub
		return arrivaldao.updateVisaInfo(visa);
	}

	@Override
	public Long RemovePassenger(Long id) {
		// TODO Auto-generated method stub
		return arrivaldao.RemovePassenger(id);
	}

	@Override
	public CountryInfo getCountyByCode(String code) {
		// TODO Auto-generated method stub
		return arrivaldao.getCountyByCode(code);
	}


	
}
