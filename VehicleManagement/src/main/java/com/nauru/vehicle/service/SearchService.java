package com.nauru.vehicle.service;

import java.util.List;
import java.util.Map;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.model.RegistrationMeta;

public interface SearchService {
	
	public List<RegistrationMeta> getOwnernameLike(String ownerName);
	//public List<RegistrationMeta> searchbyOwner
	public List<InsuranceMeta> getOwnername(String ownerName);
	
	public List<Object[]> getDetails(String plateNumber,String selecttype);
	public List<Map<String, Object>> getVehicleDetails(String plateNumber);
	
	public List<Object[]> getDetailsRenal(String plateNumber,String selecttype);
	
	
	public List<AppMeta> searchbyOwnerName(String ownerName);
	
	public List<Object> autoComplete(String key,String type);
	
	public List<AppMeta> searchbyCustomerName(String customer);
	
	public List<Object[]> autoCompletePlate(String plateno);
	
	public List<Object> autoCompletelatest(String key);


}
