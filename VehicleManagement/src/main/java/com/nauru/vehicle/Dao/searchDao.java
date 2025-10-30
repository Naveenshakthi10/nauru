package com.nauru.vehicle.Dao;

import java.util.List;
import java.util.Map;

import com.nauru.vehicle.model.AppMeta;

public interface searchDao {
	public List<Object[]> getSearchDetails(String plateNumber,String selecttype);
	public List<Map<String, Object>> getSearchVehilceDetails(String plateNumber);
	
	public List<Object[]> getSearchDetailsRental(String plateNumber,String selecttype);
	
	public List<Object> autoComplete(String key,String type);
	
	public List<AppMeta> searchbyCustomerName(String customer);
	
	public List<Object[]> autoCompletePlate(String ownersName);
	
	public List<Object> autoCompletelatest(String key);


	//public List<String> getSearchValues(String plateNumber);
}
