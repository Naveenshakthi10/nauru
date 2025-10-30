package com.nauru.vehicle.service;

import java.util.List;

import com.nauru.vehicle.model.LicenseInfo;

public interface LicenseService {
	
	public LicenseInfo saveLicense(LicenseInfo licenseInfo);
	public List<LicenseInfo>  listLicense();
	public LicenseInfo getMail(String email);
	public LicenseInfo getLicenseInfo(int id);
	public long countLisence();
	
}
