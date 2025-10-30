package com.nauru.vehicle.service;

import java.util.List;

import com.nauru.vehicle.model.RegistrationInfo;
import com.nauru.vehicle.model.RegistrationMeta;

public interface RegistrationService {
	public void SaveRegistration(RegistrationInfo register);
	public List<RegistrationInfo> listApplications();
	public List<RegistrationMeta> listAll();
	public RegistrationMeta getRegistrationMetabyId(Long id);
	public RegistrationInfo getRegistrationInfobyId(Long id);
	public void SaveRegistrationMeta(RegistrationMeta rMeta);
	
	List<RegistrationMeta> listAllInvoicedbyId(int id);
	//List<RegistrationMeta> listAllInvoicedbyId();
	
	
	public List<Object[]> getSortedClassfication(int[] ids);
	public List<Object[]> getSortedOtherFees(int[] ids);
}
