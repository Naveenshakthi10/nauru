package com.nauru.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.RegistrationInfo;

@Repository("registrationRepository")
public interface RegistrationRepository extends JpaRepository<RegistrationInfo, Long> {

	//void save(RegistrationInfo register);

}
