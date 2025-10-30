package com.nauru.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nauru.vehicle.model.vehicleInfo;

public interface VehicleInfoRepository extends JpaRepository<vehicleInfo, Integer> {
	
	@Query("SELECT v FROM vehicleInfo v WHERE v.vinNumber = ?1 and v.vinNumber!='' OR v.chasisNumber =?2 and v.chasisNumber!='' OR v.engineNumber =?3 and v.engineNumber!='' OR v.frameNumber =?4 and v.frameNumber!=''")
	List<vehicleInfo> checkDuplicates(String vinNumber, String chasisNumber, String engineNumber,String frameNumber);

	@Query("SELECT v FROM vehicleInfo v WHERE v.plateNumber = ?1 ")
	List<vehicleInfo> checkplateNumberDuplicates(String plateNumber);

	List<vehicleInfo> findByPlateNumberContainingIgnoreCase(String plateNumer);

	@Query("select v from vehicleInfo v where id=?1")
	vehicleInfo getvehicle(int id);
	
	@Query("SELECT v FROM vehicleInfo v WHERE v.plateNumber!=?5 and(v.vinNumber = ?1 and v.vinNumber!='' OR v.chasisNumber =?2 and v.chasisNumber!='' OR v.engineNumber =?3 and v.engineNumber!='' OR v.frameNumber =?4 and v.frameNumber!='')")
	List<vehicleInfo> checkDuplicatesRenewal(String vinNumber, String chasisNumber, String engineNumber,String frameNumber,String plateno);
}
