package com.nauru.vehicle.Dao;

import java.util.List;

import com.nauru.vehicle.model.InsuranceMeta;

public interface InsuranceDao {

	public List<Object[]> getSortedClassfication(int[] ids);
	public List<Object[]> getSortedOtherFees(int[] ids);
	/*public void saveInsurancemeta(InsuranceMeta insurance); */
	public void SaveInsuranceMeta(InsuranceMeta insuranceMeta);
	
	
}
