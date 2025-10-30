package com.nauru.vehicle.Dao;

import java.util.List;

import com.nauru.vehicle.model.FeeTypes;

public interface RegistrationDao {
	
	public List<Object[]> getSortedClassfication(int[] ids);
	public List<Object[]> getSortedOtherFees(int[] ids);
	public List<FeeTypes> getFeeTypesbyPaymentId(int id);
	public void updateInvoiceNumber();
	

}
