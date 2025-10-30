package com.nauru.vehicle.service;

import java.util.List;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.RentIdVehicleldInfo;
import com.nauru.vehicle.model.RentalInfo;

public interface RentalEditService {
	
	public RentalInfo updateUser(RentalInfo rent ,int id);
	public int updateSettings(String invoiceYear);
	public int updateSettingsPolicyYear(String policyYear);
	public void saveRental(RentIdVehicleldInfo rentVehicleId);
	public List<AppMeta> getAppByVehicleId(int[] id);
	
	
	public RentalInfo transferId(String renewId);
	public RentIdVehicleldInfo ViewRental(int id);
	
	public void removeVehicle(int vehicleid,int rentalid);
	
	public int updateManager(int id);
	public int updateSupervisor(int id,String managerApprove,String supervisor,String decision_remarks);
	public int updateSupervisorApprove(int id,String decision_remarks,String Date);
	
//	public int updateDe	cisionRemark(String decisionRemark);
	
}
