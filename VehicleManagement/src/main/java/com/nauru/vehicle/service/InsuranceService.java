package com.nauru.vehicle.service;

import java.util.List;

import com.nauru.vehicle.model.InsuranceInfo;
import com.nauru.vehicle.model.InsuranceMeta;

public interface InsuranceService {

	//save
	public void saveInsurace(InsuranceInfo insurance);
	//list
	public List<InsuranceInfo> listInsurance();
	public List<InsuranceMeta> listAll();
	//get by id
	public InsuranceInfo getapplicant(Long id);
	public InsuranceMeta getInsuranceMetabyId(Long id);
	//update
	public void updateInsurance(InsuranceMeta insurancemeta);
	
	//by status
	public List<InsuranceMeta> getStatus(int status);
	List<InsuranceMeta> listAllInvoicedbyId(int id);
	
	public List<Object[]> getSortedClassfication(int[] ids);
	public List<Object[]> getSortedOtherFees(int[] ids);
	public void saveInsuranceMeta(InsuranceMeta insuranceMeta);
}
