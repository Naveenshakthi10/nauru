package com.nauru.vehicle.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.model.LicenseInfo;
import com.nauru.vehicle.repository.LicenseRepository;
import com.nauru.vehicle.service.LicenseService;
@Service
public class LicenseServiceImpl  implements LicenseService{

	@Autowired
	private LicenseRepository licenseRep;
	

	
	@Override
	public LicenseInfo saveLicense(LicenseInfo licenseInfo) {
		// TODO Auto-generated method stub
		return licenseRep.save(licenseInfo);
	}

	@Override
	public List<LicenseInfo> listLicense() {
		// TODO Auto-generated method stub
		return licenseRep.findAll();
	}

	@Override
	public LicenseInfo getMail(String email) {
		// TODO Auto-generated method stub
		
		return licenseRep.findByEmail(email);
	}

	@Override
	public LicenseInfo getLicenseInfo(int id) {
		// TODO Auto-generated method stub
		return licenseRep.getOne(id);
	}

	@Override
	public long countLisence() {
		// TODO Auto-generated method stub
		return licenseRep.count();
	}

	

	

//	@Override
//	public int countLisence(int id) {
//		// TODO Auto-generated method stub
//		return licenseRep.count(id);
//		
//	}

//	@Override
//	public int countLisence(int ids) {
//		// TODO Auto-generated method stub
//		String SQL_QUERY ="select count(id) from LicenseInfo";
//		int resultList =  entitymanager.createNativeQuery(SQL_QUERY).getFirstResult();
//		System.out.println("resultList::::::"+resultList);
//		return resultList;
//	}
}
