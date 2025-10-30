package com.nauru.vehicle.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.model.ApprovalSettingUpdateDetails;
import com.nauru.vehicle.model.MiscellaneousFee;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.repository.MiscellaneousFeeRepository;
import com.nauru.vehicle.repository.SettingsRepository;
import com.nauru.vehicle.repository.SettingsUpdateRepository;
import com.nauru.vehicle.repository.VehicleClassificationRepository;

@Service("adminservice")
public class AdminServiceImpl implements Adminservice {
	
	@Autowired
	private VehicleClassificationRepository classificationRepository;
	
	@Autowired
	private MiscellaneousFeeRepository miscrepository;
	
	@Autowired
	private SettingsRepository settingsrepository;
	
	@Autowired
	private SettingsUpdateRepository settingUpdateRep;

	@Override
	public void saveClassification(VehicleClassification classification) {
		// TODO Auto-generated method stub
		classificationRepository.save(classification);
		//return id;
	}

	@Override
	public List<VehicleClassification> getAllClassifications() {
		// TODO Auto-generated method stub
		return classificationRepository.findAll();
	}

	@Override
	public VehicleClassification getClassification(Long id) {
		// TODO Auto-generated method stub
		return classificationRepository.findOne(id);
	}

	@Override
	public void saveMiscellaneousfee(MiscellaneousFee misc) {
		// TODO Auto-generated method stub
		miscrepository.save(misc);
		
	}

	@Override
	public List<MiscellaneousFee> listMiscellaneousFee() {
		// TODO Auto-generated method stub
		return miscrepository.findAll();
	}

	@Override
	public MiscellaneousFee getMiscellaneousFee(Long id) {
		// TODO Auto-generated method stub
		return miscrepository.findOne(id);
	}

	@Override
	public Settings saveSettings(Settings settings) {
		// TODO Auto-generated method stub
		return settingsrepository.save(settings);
	}

	@Override
	public Settings getsettings() {
		// TODO Auto-generated method stub
		int id =1;
		return settingsrepository.findOne(id);
	}

	@Override
	public ApprovalSettingUpdateDetails saveupdateSettings(ApprovalSettingUpdateDetails settings) {
		// TODO Auto-generated method stub
		return settingUpdateRep.save(settings);
	}
	
	

}
