package com.nauru.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.Settings;

@Repository("settingsRepository")
public interface SettingsRepository extends JpaRepository<Settings, Integer> {

}
