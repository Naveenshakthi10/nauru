package com.nauru.vehicle.Dao;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.transform.AliasToEntityMapResultTransformer;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.model.AppMeta;

@Repository
@Transactional
public class SearchDaoImpl implements searchDao {

	@PersistenceContext
	private EntityManager entitymanager;

	@Override
	public List<Object[]> getSearchDetails(String searchkey, String selecttype) {
		// TODO Auto-generated method stub

		/*
		 * String
		 * SQL_QUERY="select v.vehicleModel from vehicleDetails v join insuranceMeta i on "
		 * +
		 * "v.Id=i.vehicleId  join ownerdetails o on o.Id=i.ownerId  where v.plateNumber like '%"
		 * +plateNumber+"%'";
		 */
		/*
		 * String
		 * SQL_QUERY="select * from(select v.vehicle_model,v.vehicle_make,v.platenumber,v.year_of_manufacture,"
		 * + "i.policy_number,i.start_date,i.end_date from vehicle_details v " +
		 * "inner join insurance_meta i on i.vehicle_id=v.id' where v.plate_number like '%"
		 * +plateNumber+"%')";
		 */

		/*
		 * String
		 * SQL_QUERY="select v.vehicle_model as 'Model' ,v.vehicle_make ,v.plate_number,c.classification,v.year_of_manufacture,v.vehicle_type,v.vehicle_purpose,i.policynumber,"
		 * +
		 * "i.start_date,i.end_date,i.id as iid,r.id as rid,r.register_date,r.validupto,o.name, o.address from vehicle_details v INNER JOIN insurance_meta  i ON i.vehicle_id = v.id INNER JOIN registration_meta  r "
		 * + "ON r.vehicle_id = v.id INNER JOIN ownerdetails o ON o.id=i.owner_id " +
		 * "INNER JOIN vehicle_classification c ON v.classification = c.id " +
		 * "where v.plate_number like '%"+plateNumber+"%'";
		 * 
		 * @SuppressWarnings("unchecked")
		 */

		String SQL_QUERY = "";
		if (selecttype.equals("platenumber")) {
			SQL_QUERY = "select  me.id,v.vehicle_model,v.vehicle_make,v.plate_number,v.vehicle_purpose,"
					+ "o.name,me.type,me.status,me.isrenewable,me.end_date ,me.is_in_active,me.is_expired,invo.invoice_num from app_meta me inner join app_master ma on  ma.id=me.appmaster_id "
					+ "inner join vehicle_details v on ma.vehicle_id=v.id inner join invoice_info invo on me.invoice_id=invo.id  inner join ownerdetails o on "
					+ "me.owner_id=o.id inner join vehicle_classification c on v.reg_classification=c.id "
					+ "where v.plate_number='" + searchkey + "'" + "order by me.start_date desc, me.id desc";
		} else if (selecttype.equals("owner")) {
			SQL_QUERY = "select  me.id,v.vehicle_model,v.vehicle_make,v.plate_number,v.vehicle_purpose,"
					+ "o.name,me.type,me.status,me.isrenewable,me.end_date ,me.is_in_active,me.is_expired,invo.invoice_num from app_meta me inner join app_master ma on  ma.id=me.appmaster_id "
					+ "inner join vehicle_details v on ma.vehicle_id=v.id inner join invoice_info invo on me.invoice_id=invo.id  inner join ownerdetails o on "
					+ "me.owner_id=o.id inner join vehicle_classification c on v.reg_classification=c.id "
					+ "where o.name='" + searchkey + "'" + "order by me.start_date desc, me.id desc";
		} else {
			SQL_QUERY = "select  me.id,v.vehicle_model,v.vehicle_make,v.plate_number,v.vehicle_purpose,"
					+ "o.name,me.type,me.status,me.isrenewable,me.end_date ,me.is_in_active,me.is_expired,invo.invoice_num from app_meta me inner join app_master ma on  ma.id=me.appmaster_id "
					+ "inner join vehicle_details v on ma.vehicle_id=v.id inner join invoice_info invo on me.invoice_id=invo.id  inner join ownerdetails o on "
					+ "me.owner_id=o.id inner join vehicle_classification c on v.reg_classification=c.id "
					+ "where v.plate_number='" + searchkey + "'" + "OR o.name='" + searchkey + "'"
					+ "order by me.start_date desc, me.id desc";

		}
		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@SuppressWarnings("unchecked")
	public List<Object> autoComplete(String key, String type) {
		String sql_query = "";
		if (type.equals("platenumber")) {
			sql_query = "select  distinct v.plate_number from  vehicle_details v where v.plate_number LIKE '" + key
					+ "%'";

		} else if (type.equals("owner")) {
			sql_query = "select  distinct o.name from  ownerdetails o where o.`is_rental_owner`= 0 and o.name LIKE '"
					+ key + "%'";
		}

		else if (type.equals("owner_rental")) {
			sql_query = "select  distinct o.name from  ownerdetails o where o.`is_rental_owner`=1 and o.name LIKE '"
					+ key + "%'";

		} else if (type.equals("platenumber_rental")) {
			sql_query = "select  distinct v.plate_number from  vehicle_details v where v.plate_number LIKE '" + key
					+ "%'";

		}
		List<Object> resultList = entitymanager.createNativeQuery(sql_query).getResultList();
		return resultList;
	}

	@Override
	public List<AppMeta> searchbyCustomerName(String customer) {

		String query = "Select * from app_meta am join app_master ap on am.appmaster_id=ap.id join vehicle_details v on ap.vehicle_id=v.id join"
				+ " ownerdetails ow on am.owner_id=ow.id where ow.name like '" + customer + "%'";
		// TODO Auto-generated method stub
		@SuppressWarnings("unchecked")
		List<AppMeta> apps = entitymanager.createNativeQuery(query, AppMeta.class).getResultList();
		return apps;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Object[]> autoCompletePlate(String plateno) {
		// TODO Auto-generated method stub
		String sql_query = "select v.id,ow.name,v.vehicle_make,v.vehicle_model,v.engine_size from app_meta am "
				+ "join app_master ap on am.appmaster_id=ap.id join ownerdetails ow on am.owner_id=ow.id "
				+ "join vehicle_details v on ap.vehicle_id=v.id where v.plate_number='" + plateno
				+ "' and am.isrenewable=1 and am.is_in_active=0 ";
		List<Object[]> resultList = entitymanager.createNativeQuery(sql_query).getResultList();

		return resultList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Object> autoCompletelatest(String key) {
		// TODO Auto-generated method stub
		String query = "select v.plate_number from app_meta am join app_master ap on am.appmaster_id=ap.id "
				+ "join vehicle_details v on ap.vehicle_id=v.id where v.plate_number like '" + key
				+ "%' and am.is_in_active=0 and am.isrenewable=1 ";
		return entitymanager.createNativeQuery(query).getResultList();
	}

	@Override
	public List<Object[]> getSearchDetailsRental(String searchkey, String selecttype) {
		String SQL_QUERY = "";
		if (selecttype.equals("platenumber")) {
			SQL_QUERY = "select ri.id,ri.licence_number,ri.start_date,ri.no_of_vehicles,o.phone_number,"
					+ "o.name,ri.type,ri.status,ri.isrenewable,ri.end_date ,ri.is_in_active,ri.is_expired"
					+ " from rental_info ri " + "inner join ownerdetails o on ri.owner_id=o.id "
					+ "left join rental_info_vehicle_id riv on riv.rental_info_id= ri.id "
					+ "inner join vehicle_details v on v.id= riv.vehicle_id_id " + "where v.plate_number='" + searchkey
					+ "' group by ri.id order by ri.start_date desc, ri.id desc";

		} else if (selecttype.equals("owner")) {
			SQL_QUERY = "select ri.id,ri.licence_number,ri.start_date,ri.no_of_vehicles,o.phone_number,"
					+ "o.name,ri.type,ri.status,ri.isrenewable,ri.end_date ,ri.is_in_active,ri.is_expired"
					+ " from rental_info ri " + "inner join ownerdetails o on ri.owner_id=o.id "
					+ "left join rental_info_vehicle_id riv on riv.rental_info_id= ri.id "
					+ "inner join vehicle_details v on v.id= riv.vehicle_id_id " + "where o.name='" + searchkey
					+ "'  group by ri.id order by ri.start_date desc, ri.id desc";
		} else {
			SQL_QUERY = "select ri.id,ri.licence_number,ri.start_date,ri.no_of_vehicles,o.phone_number,"
					+ "o.name,ri.type,ri.status,ri.isrenewable,ri.end_date ,ri.is_in_active,ri.is_expired"
					+ " from rental_info ri " + "inner join ownerdetails o on ri.owner_id=o.id "
					+ "left join rental_info_vehicle_id riv on riv.rental_info_id= ri.id "
					+ "inner join vehicle_details v on v.id= riv.vehicle_id_id " + "where v.plate_number='" + searchkey
					+ "' OR o.name='" + searchkey + "' group by ri.id order by ri.start_date desc, ri.id desc";
		}
		// System.out.println(SQL_QUERY);
		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Map<String, Object>> getSearchVehilceDetails(String plateNumber) {
		// TODO Auto-generated method stub
//		SessionFactory sessionFactory = entitymanager.unwrap(SessionFactory.class);
//		Session session = sessionFactory.getCurrentSession();
		Session session = entitymanager.unwrap(Session.class);
		SessionFactory sessionFactory = session.getSessionFactory();

		String SQL_QUERY = "select  me.id,v.vehicle_model,v.vehicle_make,v.plate_number,v.vehicle_purpose,v.fuel_type,v.color,\n"
				+ "o.name as ownerName,o.blood_group,o.licence_number,me.type,me.status,me.isrenewable,DATE_FORMAT(me.start_date,'%d-%b-%Y') as start_date, DATE_FORMAT(me.end_date ,'%d-%b-%Y') as end_date ,me.is_in_active,me.is_expired\n"
				+ "from app_meta me \n" + "inner join app_master ma on  ma.id=me.appmaster_id \n"
				+ "inner join vehicle_details v on ma.vehicle_id=v.id\n"
				+ "inner join ownerdetails o on me.owner_id=o.id \n"
				+ "inner join vehicle_classification c on v.reg_classification=c.id \n"
				+ " where me.status=6 and v.plate_number='" + plateNumber
				+ "'order by me.start_date desc, me.id desc limit 1";

		System.out.println(SQL_QUERY);
		// Query query = (Query) session.createQuery(SQL_QUERY);
		SQLQuery query = session.createSQLQuery(SQL_QUERY);
		query.setResultTransformer(AliasToEntityMapResultTransformer.INSTANCE);
		@SuppressWarnings("unchecked")
		List<Map<String, Object>> aliasToValueMapList = query.list();
//		

		/*
		 * if(aliasToValueMapList.size() > 0){ return aliasToValueMapList.get(0); }else{
		 * return null; }
		 */
		return aliasToValueMapList;
	}

	/*
	 * @Override public List<String> getSearchValues(String plateNumber) { // TODO
	 * Auto-generated method stub String
	 * SQL_QUERY="select v.vehicle_model as 'Model' ,v.vehicle_make ,v.plate_number,c.classification,v.year_of_manufacture,v.vehicle_type,v.vehicle_purpose,i.policynumber,"
	 * +
	 * "i.start_date,i.end_date,i.id as iid,r.id as rid,r.register_date,r.validupto,o.name, o.address from vehicle_details v INNER JOIN insurance_meta  i ON i.vehicle_id = v.id INNER JOIN registration_meta  r "
	 * + "ON r.vehicle_id = v.id INNER JOIN ownerdetails o ON o.id=i.owner_id " +
	 * "INNER JOIN vehicle_classification c ON v.classification = c.id " +
	 * "where v.plate_number like '%"+plateNumber+"%'";
	 * 
	 * @SuppressWarnings("unchecked") List<String>
	 * resultList=entitymanager.createNativeQuery(SQL_QUERY).getResultList(); return
	 * resultList; }
	 */

}
