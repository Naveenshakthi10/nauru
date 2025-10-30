package com.nauru.vehicle.Dao;



import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.vehicleInfo;

public interface ApplicationDao {
	public List<Object[]> getSortedRegClassfication(int[] ids);
	public List<Object[]> getSortedInsClassification(int[] ids);
	public List<Object[]> getSortedOtherFees(int[] ids);
	
	public List<FeeTypes> getFeeTypesbyPaymentId(int id);
	
	public BigDecimal getPercentage(int year);

	public List<Object[]> listSearch(String searchvalue, String filterBy);
	
	public List<RentalInfo> listRentalSearch(String searchvalue, String filterBy);
	
	public AppMeta MergeAppMeta(AppMeta appmeta);
	
	public int checkDuplicates(String vinNumber, String chasisNumber, String engineNumber);

	public int IssuedCount(int status);
	
	public void updateExpirityBydate(String date);
	
	public void updateRentalExpirityBydate(String date);

//	====================This written for Rental permit Date Issue. Click rentalpermit list ===============================
	public void updateRentalBydate(String date,int id) throws ParseException;
	
//	================================================================
	
	public int CheckAPpStatus(int appid);
	
	public int setApplicationInactive(int appid,String user,String cancelRemark);
	
	public int setTransfferedApps(int[] ids,String plateno);
	
	public List<vehicleInfo> getVehicles(int[] ids);
	
	public void saveRental(RentalInfo rental);
	
	public RentalInfo ViewRental(int id);
	
	public List<AppMeta> getAppByVehicleId(int[] id);
	
	public int setRentalPermitInactive(int appid, String user,String rentalRemoveRemark);
	public int setRentalPermitInactiveInvoice(int appid, String user);
	
	public RentalInfo findLatestRentalPermit(String rentalno );
	
	public void updateIsreuableAsZero(int id);
	
	public RentalInfo findTransferId(String id);

	

	
	
}
