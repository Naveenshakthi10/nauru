package com.nauru.vehicle.serviceImpl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.Dao.RentalDao;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.RentIdVehicleldInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.repository.RentalInfoRepository;
import com.nauru.vehicle.service.RentalEditService;

@Service("rentalEditService")
@Transactional
public class RentalEditServiceImpl implements RentalEditService {

	@PersistenceContext
	private EntityManager entitymanager;
	@Autowired
	private RentalInfoRepository rentalRep;

	@Autowired
	private RentalDao rentDao;

	@Override
	public RentalInfo updateUser(RentalInfo rent, int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void saveRental(RentIdVehicleldInfo rentVehicleId) {
		// TODO Auto-generated method stub
		entitymanager.merge(rentVehicleId);

	}

	@Override
	public List<AppMeta> getAppByVehicleId(int[] id) {
		return null;
	}

	@Override
	public RentIdVehicleldInfo ViewRental(int id) {
		// TODO Auto-generated method stub
		System.out.println("RentalServiceImpl");

//		return (RentIdVehicleldInfo) rentalVehicleRep.ViewRental(id);
		return rentDao.ViewRental(id);
	}

	@Override
	public void removeVehicle(int vehicleid, int rentalid) {
		System.out.println("ServiceImpl::" + vehicleid + ":::::" + rentalid);
		// TODO Auto-generated method stub
		String sql_query = "DELETE rental_info_vehicle_id a WHERE a.rental_info_id='" + 13 + "' and a.vehicle_id_id='"
				+ 8938 + "' ";
		entitymanager.createQuery(sql_query).executeUpdate();
//		return null;
	}

	@Override
	public int updateManager(int id) {
		// TODO Auto-generated method stub
		String sql_query = "UPDATE RentalInfo SET mapproval = '" + 1 + "' WHERE id='" + id + "'";
		int returns = entitymanager.createQuery(sql_query).executeUpdate();
		return returns;
	}

	@Override
	public int updateSettings(String invoceYear) {
		// TODO Auto-generated method stub
		String sql_query = "UPDATE Settings SET invoiceYear = '" + invoceYear + "' WHERE id='" + 1 + "'";
		int returns = entitymanager.createQuery(sql_query).executeUpdate();
		return returns;
	}

	@Override
	public int updateSettingsPolicyYear(String policyYear) {
		// TODO Auto-generated method stub
		String sql_query = "UPDATE Settings SET policyYear = '" + policyYear + "' WHERE id='" + 1 + "'";
		int returns = entitymanager.createQuery(sql_query).executeUpdate();
		return returns;
	}

	@Override
	public int updateSupervisor(int id, String manager, String supervisor, String decision_remarks) {
		// TODO Auto-generated method stub
		String sql_query = "UPDATE RentalInfo SET decision_remarks='" + decision_remarks + "', status= '" + 7
				+ "', mapproval = '" + manager + "', sverification = '" + supervisor + "' WHERE id='" + id + "'";
		int returns = entitymanager.createQuery(sql_query).executeUpdate();
		return returns;
	}

	@Override
	public int updateSupervisorApprove(int id, String decision_remarks, String date) {
		// TODO Auto-generated method stub
		String Query = "UPDATE RentalInfo SET decision_remarks='" + decision_remarks + "',regDate='" + date
				+ "',decision=1 where id='" + id + "'";
		int returns = entitymanager.createQuery(Query).executeUpdate();
		return returns;
	}

	@Override
	public RentalInfo transferId(String renewId) {
		System.out.println("RenewId--" + renewId);
		// TODO Auto-generated method stub
		return rentalRep.SearchRentalName(renewId);
	}

//	rental_info_vehicle_id riv where riv.rental_info_id= ri.id

}
