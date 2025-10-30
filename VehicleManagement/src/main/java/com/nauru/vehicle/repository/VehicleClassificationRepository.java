package com.nauru.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nauru.vehicle.model.VehicleClassification;

public interface VehicleClassificationRepository extends JpaRepository<VehicleClassification, Long> {
	
	@Query("SELECT u  FROM VehicleClassification u where vehicleType =?1 AND type =?2 and isActive=1")
	List<VehicleClassification> findByVehicleType(String type , String appType );
	
	@Query("SELECT DISTINCT vehicleType FROM VehicleClassification where type ='registration' and isActive=1")
	List<String> getDistinctType();
	
	@Query("SELECT u FROM VehicleClassification u where type ='registration' and vehicleType=?1")
	List<VehicleClassification> getDistinctTypeClassification(String type);
	
	@Query("SELECT u  FROM VehicleClassification u where vehicleType =?1")
	List<VehicleClassification> findByVehType(String type );
	
	@Query("SELECT DISTINCT vehicleType FROM VehicleClassification where type ='insurance' and isActive=1")
	List<String> getInsDistinctType();
	
	@Query("SELECT u FROM VehicleClassification u where type ='insurance' and vehicleType=?1")
	List<VehicleClassification> getInsDistinctTypeClassification(String type);
	
	@Query("SELECT DISTINCT classification FROM VehicleClassification u where Id =?1")
	String  findbyId(Long id);
	
	// VehicleClassification findByTypeAndClassification(String type,String classification);
}
 