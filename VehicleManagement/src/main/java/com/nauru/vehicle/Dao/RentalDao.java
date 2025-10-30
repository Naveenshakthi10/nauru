package com.nauru.vehicle.Dao;

import java.util.List;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.RentIdVehicleldInfo;

public interface RentalDao {

	
	public RentIdVehicleldInfo ViewRental(int id);

	public List<AppMeta> getAppByVehicleId(int[] id);
}
