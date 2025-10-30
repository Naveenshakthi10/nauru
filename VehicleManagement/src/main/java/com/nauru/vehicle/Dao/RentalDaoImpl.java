package com.nauru.vehicle.Dao;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.RentIdVehicleldInfo;


@Repository
@Transactional
public class RentalDaoImpl implements RentalDao {
	
	@PersistenceContext
	private EntityManager entitymanager;

	@Override
	public RentIdVehicleldInfo ViewRental(int id) {
		// TODO Auto-generated method stub
		return entitymanager.find(RentIdVehicleldInfo.class, id);
	}

	@Override
	public List<AppMeta> getAppByVehicleId(int[] id) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				String query="select * from app_meta am join app_master ap on am.appmaster_id=ap.id join vehicle_details v on"
						+ " ap.vehicle_id=v.id join ownerdetails ow on am.owner_id=ow.id where v.id in("+Arrays.toString(id).replace("[", "").replace("]", "") +")";
				//System.out.println(query);
				return entitymanager.createNativeQuery(query,AppMeta.class).getResultList();
			
	}

}
