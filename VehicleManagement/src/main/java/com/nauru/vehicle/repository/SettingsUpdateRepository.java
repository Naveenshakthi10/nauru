package com.nauru.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.ApprovalSettingUpdateDetails;

@Repository("settingsUpdateRepository")
public interface SettingsUpdateRepository  extends JpaRepository<ApprovalSettingUpdateDetails,Integer>{

}
