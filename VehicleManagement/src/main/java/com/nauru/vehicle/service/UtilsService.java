package com.nauru.vehicle.service;

import java.util.Date;
import java.util.List;

import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.model.RegistrationMeta;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.model.vehicleInfo;



public interface UtilsService {
	
	public Date getCurrentDate();
	public Long getCurrentUserId();
	
	public List<VehicleClassification> getClassificationbyType(String type,String apptype);
	public List<VehicleClassification> getClassificationList();
	
	public List<String> distinctClassification();
	List<VehicleClassification> getDistinctTypeClassification(String type);
	
	public List<String> distinctIncCalssification();
	List<VehicleClassification> getInsDistinctTypeClassification(String type);
	
	
	public String NumbertoWords(Long Number);
	
	public List<VehicleClassification> getClassificationbyInsType(String type);
	public String classificationNamebyId(Long id);
	
	public VehicleClassification getClassificationbyId(Long id);
	
	public List<FeeTypes> getFeeTypesbyPaymentId(int id);
	
	public InsuranceMeta MapRegisterToInsurance(RegistrationMeta register);
	public RegistrationMeta MapInsuranceToRegister(InsuranceMeta insurance);
	public String getUpdateExpirity(String date);
	public List<vehicleInfo> getpaleteNumberLike(String plateNumber);
	public String getCurrrntFinancialYear();
	public void updateInvoiceNumber();
	
}
