package com.nauru.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.RentIdVehicleldInfo;

@Repository
public interface RentalVehicleRepository extends JpaRepository<RentIdVehicleldInfo, Integer> {

	
//	@Query("select a from RentIdVehicleldInfo a where rentids=?1")
//	List<AppMaster> getVehicleDetails(int id);
//	
	
//	@Query("SELECT a FROM RentIdVehicleldInfo a WHERE a.rentId = ?1")
//	List<RentIdVehicleldInfo> ViewRental(int id);
}
