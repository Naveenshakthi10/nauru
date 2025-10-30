package com.nauru.vehicle.service;

import java.util.List;

import com.nauru.vehicle.model.ApprovalSettingUpdateDetails;
import com.nauru.vehicle.model.MiscellaneousFee;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.VehicleClassification;

public interface Adminservice {
	
	public void saveClassification(VehicleClassification classification);
	public List<VehicleClassification> getAllClassifications();
	public VehicleClassification getClassification(Long id);
	public void saveMiscellaneousfee(MiscellaneousFee misc);
	public List<MiscellaneousFee> listMiscellaneousFee();
	public MiscellaneousFee getMiscellaneousFee(Long id);
	public Settings saveSettings(Settings settings);
	public ApprovalSettingUpdateDetails saveupdateSettings(ApprovalSettingUpdateDetails settings);
	public Settings getsettings();

}
