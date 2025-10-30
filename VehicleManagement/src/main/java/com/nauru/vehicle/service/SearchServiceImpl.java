package com.nauru.vehicle.service;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.Dao.searchDao;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.model.RegistrationMeta;
import com.nauru.vehicle.repository.RegistrationMetaRepository;

@Service("searchService")
public class SearchServiceImpl implements SearchService {
	
	@Autowired
	private RegistrationMetaRepository registrationMetaRepository;
	
	@Autowired
	private searchDao searchdao;
	
	@PersistenceContext
	private EntityManager entityManager;
	

	@SuppressWarnings("unchecked")
	@Override
	public List<RegistrationMeta> getOwnernameLike(String ownerName) {
		// TODO Auto-generated method stub
		return (List<RegistrationMeta>) this.entityManager.createQuery("SELECT r FROM RegistrationMeta r INNER JOIN r.ownerId o on o.id = r.ownerId WHERE r.status=3 AND o.name like '%"+ownerName+"%'").getResultList();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<InsuranceMeta> getOwnername(String ownerName) {
		// TODO Auto-generated method stub
		return (List<InsuranceMeta>) this.entityManager.createQuery("SELECT i FROM InsuranceMeta i INNER JOIN i.ownerId o on o.id = i.ownerId WHERE i.status=3 AND o.name like '%"+ownerName+"%'").getResultList();
	}

	@Override
	public List<Object[]> getDetails(String plateNumber,String selecttype) {
		// TODO Auto-generated method stub
		return searchdao.getSearchDetails(plateNumber,selecttype);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AppMeta> searchbyOwnerName(String ownerName) {
		System.out.println("Generate Invoice OwnerName");
		// TODO Auto-generated method stub
		//return (List<AppMeta>) this.entityManager.createQuery("SELECT a FROM AppMeta a JOIN AppMaster m  ON a.appmaster = m.id JOIN ownerDetails o ON m.ownerId=o.id WHERE o.name like '%John%'").getResultList();
		//return (List<AppMeta>) this.entityManager.createQuery("SELECT a FROM AppMeta a INNER JOIN a.appmaster m on m.id = a.appmaster INNER JOIN m.ownerId o on m.ownerId=o.id where o.name like '%John%'").getResultList();
		//return (List<AppMeta>) this.entityManager.createQuery("SELECT a FROM AppMeta a INNER JOIN a.appmaster m on m.id = a.appmaster INNER JOIN m.ownerId o where a.status=3 AND o.name like '%"+ownerName+"%'").getResultList();
		return (List<AppMeta>) this.entityManager.createQuery("SELECT a FROM AppMeta a INNER JOIN a.ownerId o on o.id = a.ownerId WHERE a.status=3 AND a.isInActive=0 AND o.name like '%"+ownerName+"%'").getResultList();
	
//		return (List<AppMeta>) this.entityManager.createQuery("SELECT a FROM AppMeta a INNER JOIN a.ownerId o on o.id = a.ownerId WHERE a.status=3 AND a.isInActive=0 AND o.name like '%"+ownerName+"%'").getResultList();
		
	
	
	}

	@Override
	public List<Object> autoComplete(String key,String type) {
		// TODO Auto-generated method stub
		return searchdao.autoComplete(key,type);
	}

	@Override
	public List<AppMeta> searchbyCustomerName(String customer) {
		// TODO Auto-generated method stub
		return searchdao.searchbyCustomerName(customer);
	}

	@Override
	public List<Object[]> autoCompletePlate(String plateno) {
		// TODO Auto-generated method stub
		return searchdao.autoCompletePlate(plateno);
	}

	@Override
	public List<Object> autoCompletelatest(String key) {
		// TODO Auto-generated method stub
		return searchdao.autoCompletelatest(key);
	}

	@Override
	public List<Object[]> getDetailsRenal(String searchKey,String selecttype) {
		// TODO Auto-generated method stub
		return searchdao.getSearchDetailsRental(searchKey,selecttype);
	}

	@Override
	public List<Map<String, Object>> getVehicleDetails(String plateNumber) {
		// TODO Auto-generated method stub
		return searchdao.getSearchVehilceDetails(plateNumber);
	
	}

	//@SuppressWarnings("unchecked")
	//@Override
	//public List<InsuranceMeta> getDetails(String plateNumber) {
		// TODO Auto-generated method stub
	/*	return (List<InsuranceMeta>) this.entityManager.createQuery(" select v.vehicleModel from vehicleDetails v join insuranceMeta i on "
				+ "v.Id=i.vehicleId  join ownerdetails o on o.Id=i.ownerId  where v.plateNumber like '%"+plateNumber+"%'").getResultList();
*/
	/*	return (List<InsuranceMeta>) this.entityManager.createQuery(" select v.vehicleModel from vehicleDetails v join insuranceMeta i on "
				+ "v.Id=i.vehicleId  join ownerdetails o on o.Id=i.ownerId  where v.plateNumber like '%"+plateNumber+"%'").getResultList();
	
	
	select * from vehicle_details v join insurance_meta i on v.id=i.vehicle_id  join ownerdetails o on o.id=i.owner_id join registration_meta r on r.owner_id=i.owner_id  where v.plate_number='Kl-02-1990'

	
*/	//}

}
