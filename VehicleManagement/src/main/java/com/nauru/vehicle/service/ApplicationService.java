package com.nauru.vehicle.service;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import com.nauru.vehicle.model.AppMaster;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.model.ownerDetails;
import com.nauru.vehicle.model.vehicleInfo;

public interface ApplicationService {

	public void SaveApplication(AppMaster app);

	public AppMaster getAppMasterbyId(int id);

	public List<AppMeta> getAllApplications();

	public List<AppMeta> listByInvoiceId(int invoice_id);

	public List<RentalInfo> listRenalInfoByInvoiceId(InvoiceInfo invoice_id);

	public void SaveApplicationMeta(AppMeta appmeta);

	public void UpdateApplications(AppMeta appmeta);

	public AppMeta getAppMetabyId(int id);

	public List<Object[]> getSortedClassfication(int[] ids);

	public List<Object[]> getSortedOtherFees(int[] ids);

	public List<Object[]> getSortedInsClassification(int[] ids);

	public void SaveOwnerDetails(ownerDetails owner);

	public ownerDetails getownerdetailsbyId(int id);

	public List<ownerDetails> getAllOwners();

	public ownerDetails saveOwner(ownerDetails owner);

	public List<vehicleInfo> checkDuplicates(String vinNumber, String chasisNumber, String engineNumber,
			String frameNumber);

	public List<Object[]> listSearch(String searchValue, String filterBy);

	public List<RentalInfo> listRentalSearch(String searchValue, String filterBy);

	public int checkvehiclecount(String vinNumber, String chasisNumber, String engineNumber);

	public int countofIssued(int status);

	public List<vehicleInfo> checkPlateNumberDuplicates(String plateNumber);

	public List<AppMeta> checkPolicyNumberDuplicates(String policyNumber);

	public void updateExpirity(String date);

	public void updateIsreuableAsZero(int id);

	public void updateRentalExpirityBydate(String date);
//	====================This is written for Rental permit Date Issue. Click rentalpermit list ===============================
	public void updateRentalBydate(String date,int id)throws ParseException;
//	==============================================================================================================

	public List<AppMeta> filterby(int filterby);

	public int CheckAPpStatus(int appid);

	public AppMeta findOne(int appid);

	public List<vehicleInfo> checkDuplicatesRenewal(String vinNumber, String chasisNumber, String engineNumber,
			String frameNumber, String plateno);

	public VehicleClassification getDifferencefees(Long Id) throws ParseException;

	public Date getEnddate() throws ParseException;
//	=============JeeN===================
	public Date getEnddateFromGiven(Date date) throws ParseException;
//======================================
	public int setApplicationInactive(int appid, String user, String cancelRemar);

	public List<AppMeta> checkplateNumberDuplicatesfromApp(String plateNumber);

	List<AppMeta> checkvehicleNumberDuplicatesfromApp(String vin, String chasis, String engine, String frame);

	List<AppMeta> checkDuplicatesRenewalfromApp(String vinNumber, String chasisNumber, String engineNumber,
			String frameNumber, String plateno);

	public List<AppMeta> getAppByPlateNo(String plateNumber);

	public int setTransfferedApps(int[] ids, String plateno);

	public List<vehicleInfo> getVehicles(int[] ids);

	public void saveRental(RentalInfo rental);

//	=======================================================
//	public void updateRental(RentalInfo rental);
//	========================================================
	public RentalInfo ViewRental(int id);

	public RentalInfo transferId(String transferId);

	public List<AppMeta> getAppByVehicleId(int[] id);

	public void SaveApplicationRentalInfo(RentalInfo rental);

	public int setRentalPermitInactive(int appid, String user, String rentalremark);

	public int setRentalPermitInactiveInvoice(int appid, String user);

	public RentalInfo findLatestRentalPermit(String rentalno);

}
