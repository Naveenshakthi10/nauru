package com.nauru.vehicle.Dao;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
//import java.sql.Date;
//import java.util.Date;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.vehicleInfo;

@Repository
@Transactional
public class ApplicationDaoImpl implements ApplicationDao {

	@PersistenceContext
	private EntityManager entitymanager;

	@Override
	public List<Object[]> getSortedRegClassfication(int[] ids) {

		System.out.println("ist<Object[]> getSortedRegClassfication");
		for (int s : ids) {

			System.out.println("ss--------" + s);
		}

		// TODO Auto-generated method stub
		// String SQL_QUERY ="SELECT DISTINCT (v.reg_classification) as id,
		// c.classification as classification, count(*) as count , c.fees, SUM(c.fees)
		// as sum FROM app_meta r INNER JOIN app_master m ON r.appmaster_id = m.id INNER
		// JOIN vehicle_details v ON m.vehicle_id = v.id JOIN vehicle_classification c
		// ON v.reg_classification = c.id WHERE r.id IN("+
		// Arrays.toString(ids).replace("[","").replace("]","")+") GROUP BY
		// v.reg_classification";
		// String SQL_QUERY ="SELECT DISTINCT (v.reg_classification) as id,
		// c.classification as classification, count(*) as count ,pi.fees, SUM(pi.fees)
		// as sum FROM app_meta r INNER JOIN app_master m ON r.appmaster_id = m.id INNER
		// JOIN vehicle_details v ON m.vehicle_id = v.id INNER JOIN payment_info pi ON
		// r.payment_id = pi.id JOIN vehicle_classification c ON v.reg_classification =
		// c.id WHERE r.id IN("+ Arrays.toString(ids).replace("[","").replace("]","")+")
		// GROUP BY v.reg_classification";
		String SQL_QUERY = "SELECT DISTINCT (c.id) as id, c.classification as classification,1 as count, pi.fees, pi.fees as sum,v.plate_number FROM app_meta r INNER JOIN app_master m ON r.appmaster_id = m.id INNER JOIN vehicle_details v ON m.vehicle_id = v.id INNER JOIN payment_info pi ON r.payment_id = pi.id JOIN vehicle_classification c ON v.reg_classification = c.id WHERE r.id IN("
				+ Arrays.toString(ids).replace("[", "").replace("]", "") + ")";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Object[]> getSortedOtherFees(int[] ids) {

		System.out.println("ist<Object[]> getSortedOtherFe");
		for (int s : ids) {

			System.out.println("ss--------" + s);
		}
		// TODO Auto-generated method stub
		String SQL_QUERY = "SELECT f.other_fee_type,1 as count ,m.name,f.other_fee FROM payment_info_fee_types pf JOIN fee_type f ON f.id = pf.fee_types_id join payment_info p on  p.id=pf.payment_info_id JOIN miscellaneous_fee m ON m.id = f.other_fee_type WHERE m.status is null and  pf.payment_info_id IN(SELECT payment_id FROM app_meta WHERE id IN("
				+ Arrays.toString(ids).replace("[", "").replace("]", "") + ")) ";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<FeeTypes> getFeeTypesbyPaymentId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Object[]> getSortedInsClassification(int[] ids) {
		// TODO Auto-generated method stub
		// String SQL_QUERY ="SELECT DISTINCT (v.classification) as id, c.classification
		// as classification, count(*) as count , c.fees, SUM(c.fees) as sum FROM
		// app_meta r INNER JOIN app_master m ON r.appmaster_id = m.id INNER JOIN
		// vehicle_details v ON m.vehicle_id = v.id JOIN vehicle_classification c ON
		// v.classification = c.id WHERE r.id IN("+
		// Arrays.toString(ids).replace("[","").replace("]","")+") GROUP BY
		// v.classification";
		String SQL_QUERY = "SELECT DISTINCT (c.id) as id, c.classification as classification,1 as count, pi.ins_premium, pi.ins_premium as sum,v.plate_number  FROM app_meta r INNER JOIN app_master m ON r.appmaster_id = m.id INNER JOIN vehicle_details v ON m.vehicle_id = v.id INNER JOIN payment_info pi ON r.payment_id = pi.id JOIN vehicle_classification c ON v.classification = c.id WHERE r.id IN("
				+ Arrays.toString(ids).replace("[", "").replace("]", "") + ") ";

		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	public BigDecimal getPercentage(int year) {
		String SQL_Query = "select ((select count(id) from app_meta where status=6 and year(start_date)=" + year
				+ ")/count(id)) * 100 as percentage from app_meta";
		BigDecimal percentage = (BigDecimal) entitymanager.createNativeQuery(SQL_Query).getSingleResult();
		return percentage;
	}

	@Override
	public List<Object[]> listSearch(String searchvalue, String filterBy) {
		// TODO Auto-generated method stub
		System.out.println("search value in dao::" + searchvalue);
		System.out.println("filter value in dao::" + filterBy);
		String SQL_QUERY = "";
		if (filterBy.equals("plateNumber")) {
			System.out.println("plateNumber");
			SQL_QUERY = " select distinct app.policy_number,pay.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
					+ "o.name,app.start_date,app.status,app.type ,app.id ,app.is_expired,app.is_in_active from app_meta app,app_master am,ownerdetails o, "
					+ "vehicle_details v,payment_info pay where app.payment_id=pay.id AND app.appmaster_id =am.id AND am.vehicle_id=v.id AND app.owner_id=o.id AND v.plate_number ='"
					+ searchvalue + "'" + "order by app.start_date desc";
		} else if (filterBy.equals("vinNumber")) {
			System.out.println("vinNumber");
			SQL_QUERY = "select distinct app.policy_number,pay.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
					+ "o.name,app.start_date,app.status,app.type ,app.id,app.is_expired ,app.is_in_active from app_meta app,app_master am,ownerdetails o, "
					+ "vehicle_details v,payment_info pay where app.payment_id=pay.id AND app.appmaster_id =am.id AND am.vehicle_id=v.id AND app.owner_id=o.id AND v.vin_number ='"
					+ searchvalue + "'" + "order by app.start_date desc";
		} else if (filterBy.equals("engineNumber")) {
			System.out.println("engineNumber");
			SQL_QUERY = " select distinct app.policy_number,pay.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
					+ "o.name,app.start_date,app.status,app.type ,app.id,app.is_expired,app.is_in_active from app_meta app,app_master am,ownerdetails o, "
					+ "vehicle_details v,payment_info pay where app.payment_id=pay.id AND app.appmaster_id =am.id AND am.vehicle_id=v.id AND app.owner_id=o.id AND v.engine_number='"
					+ searchvalue + "'" + "order by app.start_date desc";
		} else if (filterBy.equals("frameNumber")) {
			System.out.println("frameNumber");
			SQL_QUERY = "select distinct app.policy_number,pay.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
					+ "o.name,app.start_date,app.status,app.type ,app.id,app.is_expired ,app.is_in_active from app_meta app,app_master am,ownerdetails o, "
					+ "vehicle_details v,payment_info pay where app.payment_id=pay.id AND app.appmaster_id =am.id AND am.vehicle_id=v.id AND app.owner_id=o.id AND v.frame_number ='"
					+ searchvalue + "'" + "order by app.start_date desc";
		} else if (filterBy.equals("chasisNumber")) {
			System.out.println("chasisNumber");
			SQL_QUERY = "select distinct app.policy_number,pay.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
					+ "o.name,app.start_date,app.status,app.type ,app.id,app.is_expired ,app.is_in_active from app_meta app,app_master am,ownerdetails o, "
					+ "vehicle_details v,payment_info pay where app.payment_id=pay.id AND app.appmaster_id =am.id AND am.vehicle_id=v.id AND app.owner_id=o.id AND v.chasis_number ='"
					+ searchvalue + "'" + "order by app.start_date desc";
		} else if (filterBy.equals("name")) {

			SQL_QUERY = " select distinct app.policy_number,pay.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
					+ "o.name,app.start_date,app.status,app.type ,app.id,app.is_expired,app.is_in_active from app_meta app,app_master am,ownerdetails o, "
					+ "vehicle_details v, payment_info pay where app.payment_id=pay.id AND app.appmaster_id =am.id AND am.vehicle_id=v.id AND app.owner_id=o.id AND o.name ='"
					+ searchvalue + "'" + "order by app.start_date desc";
		}

		else {

//			SQL_QUERY=" select distinct app.policy_number,invoice.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
//					   + "o.name,app.start_date,app.status,app.type ,app.id ,app.is_expired,app.is_in_active from app_meta app,app_master am,ownerdetails o, "
//					   + "vehicle_details v,invoice_info invoice where app.invoice_id=invoice.id AND app.appmaster_id =am.id AND am.vehicle_id=v.id AND app.owner_id=o.id AND app.policy_number ='"+searchvalue+"'"+"order by app.start_date desc" ;

			SQL_QUERY = " select distinct app.policy_number,pay.invoice_num,v.vehicle_make,v.vin_number,v.engine_number,v.plate_number, "
					+ "o.name,app.start_date,app.status,app.type ,app.id ,app.is_expired,app.is_in_active from "
					+ "app_meta app Inner join  app_master am on app.appmaster_id =am.id	"
					+ "inner join vehicle_details v on am.vehicle_id=v.id "
					+ "inner join  ownerdetails o on app.owner_id=o.id  "
					+ "Inner join payment_info pay on app.payment_id=pay.id" + " where app.policy_number ='"
					+ searchvalue + "'" + "order by app.start_date desc";

		}
		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	public int checkDuplicates(String vinNumber, String chasisNumber, String engineNumber) {
		// TODO Auto-generated method stub
		String SQL_QUERY = "SELECT count(*) FROM vehicle_details WHERE vin_number='" + vinNumber
				+ "' AND chasis_number='" + chasisNumber + "' AND engine_number='" + engineNumber + "'";
		int result = entitymanager.createNamedQuery(SQL_QUERY).getMaxResults();
		System.out.println(result);
		return result;

	}

	@Override
	public AppMeta MergeAppMeta(AppMeta appmeta) {
		// TODO Auto-generated method stub
		AppMeta mergedApp = entitymanager.merge(appmeta);
		return mergedApp;

	}

	@Override
	public int IssuedCount(int status) {
		// TODO Auto-generated method stub
		String SQL_QUERY = "SELECT count(status) FROM app_meta  WHERE status='" + status + "'";
		int result = entitymanager.createNamedQuery(SQL_QUERY).getMaxResults();
		System.out.println(result);
		return result;
	}

	@Override
	public void updateExpirityBydate(String date) {
		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
		formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		String strDate = formatter.format(d);
		System.out.println("Date Format with dd-M-yyyy hh:mm:ss : " + strDate);

//		date = date+""+"01:00:00";
//		String dates="2022-04-21 01:00:00";
//		String SQL_QUERY="update AppMeta am set am.isExpired=1 and lastUpdated=lastUpdated WHERE DATE_FORMAT(am.enddate, '%Y-%m-%d %H:%i:%s') < '"+date+"' AND am.id > 0";		
		String SQL_QUERY = "update AppMeta am set am.isExpired=1, lastUpdated=lastUpdated WHERE am.enddate <'" + strDate
				+ "'";
//						  update AppMeta am set am.isExpired=1 and lastUpdated=lastUpdated WHERE am.end_date<='"+date+"'>0 ;
		entitymanager.createQuery(SQL_QUERY).executeUpdate();
	}

	@Override
	public int setApplicationInactive(int appid, String user, String cancelRemark) {
		// TODO Auto-generated method stub
		Date d1 = new Date();
		String cnclddate = d1.toString();
		String Sql_Qusery = "update app_meta set is_cancel_remark='" + cancelRemark
				+ "', is_in_active=1,isrenewable=0,remarks=CONCAT(ifnull(remarks,''), '--Cancelled by " + user + " on "
				+ cnclddate + " --')where id=" + appid;
		// String invoice_cancel="update invoice_info ifo set ifo.status=9 where
		// ifo.id=(select py.invoice_id from payment_info py join app_meta am on
		// am.id=py.id where am.id="+appid+")";
		int app = entitymanager.createNativeQuery(Sql_Qusery).executeUpdate();
		// int invoice=entitymanager.createNativeQuery(invoice_cancel).executeUpdate();
		// System.out.println(invoice);
		return app;

	}

	@Override
	public void updateRentalExpirityBydate(String date) {
		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
		formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		String strDate = formatter.format(d);
//		String SQL_QUERY="update RentalInfo am set am.isExpired=1 WHERE DATE_FORMAT(am.enddate, '%Y-%m-%d %H:%i:%s') < '"+date+"' AND am.id > 0";		
		String SQL_QUERY = "update RentalInfo am set am.isExpired=1 WHERE am.enddate <'" + strDate + "' AND am.id > 0";
//	    String SQL_QUERY="update RentalInfo am set am.isExpired=1 WHERE am.enddate <'"+strDate+"'";		
		entitymanager.createQuery(SQL_QUERY).executeUpdate();
	}

	@Override
	public void updateRentalBydate(String date, int id) throws ParseException {

		String SQL_QUERY = "update RentalInfo am set am.enddate='" + date + "' WHERE am.id =" + id;
		entitymanager.createQuery(SQL_QUERY).executeUpdate();
	}

	@SuppressWarnings("unchecked")
	public int CheckAPpStatus(int appid) {
		String Sql_Qusery = "select status from app_meta where id=" + appid;
		List<Integer> status = entitymanager.createQuery(Sql_Qusery).getResultList();
		System.out.println("Status of application is" + appid);
		int stausvalue = status.get(0);
		return stausvalue;

	}

	@Override
	public int setTransfferedApps(int[] ids, String plateno) {
		// TODO Auto-generated method stub

		String query = "update app_meta set is_transferred=1,isrenewable=0,remarks=CONCAT(ifnull(remarks,''),'\n--Transferred to Plate Number "
				+ plateno + "--') where id in(" + Arrays.toString(ids).replace("[", "").replace("]", "")
				+ ") and is_in_active=0";
		System.out.println(query);
		int apps = entitymanager.createNativeQuery(query).executeUpdate();
		return apps;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<vehicleInfo> getVehicles(int[] ids) {
		// TODO Auto-generated method stub

		String sql_query = "select * from vehicle_details where id in("
				+ Arrays.toString(ids).replace("[", "").replace("]", "") + ")";
		List<vehicleInfo> vehicles = entitymanager.createNativeQuery(sql_query, vehicleInfo.class).getResultList();
		return vehicles;
	}

	@Override
	public void saveRental(RentalInfo rental) {
		// TODO Auto-generated method stub
//		entitymanager.persist(rental);
		entitymanager.merge(rental);

	}

	@Override
	public RentalInfo ViewRental(int id) {
		// TODO Auto-generated method stub
		return entitymanager.find(RentalInfo.class, id);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AppMeta> getAppByVehicleId(int[] id) {
		// TODO Auto-generated method stub
		String query = "select * from app_meta am join app_master ap on am.appmaster_id=ap.id join vehicle_details v on"
				+ " ap.vehicle_id=v.id join ownerdetails ow on am.owner_id=ow.id where v.id in("
				+ Arrays.toString(id).replace("[", "").replace("]", "") + ")";
		// System.out.println(query);
		return entitymanager.createNativeQuery(query, AppMeta.class).getResultList();
	}

	@SuppressWarnings("unchecked")
	public List<RentalInfo> listRentalSearch(String searchvalue, String filterBy) {
		System.out.println("search value in dao::" + searchvalue);
		System.out.println("filter value in dao::" + filterBy);
		String SQL_QUERY = "";
		if (filterBy.equals("name")) {

			SQL_QUERY = "select * from rental_info ri join ownerdetails ow on ri.owner_id=ow.id where ow.name like '"
					+ searchvalue + "%'";
		} else if (filterBy.equals("business")) {
			SQL_QUERY = "select * from rental_info where business_name like '" + searchvalue + "%'";
		} else if (filterBy.equals("license")) {
			SQL_QUERY = "select * from rental_info where licence_number like '" + searchvalue + "%'";
		}

		List<RentalInfo> objects = entitymanager.createNativeQuery(SQL_QUERY, RentalInfo.class).getResultList();
		return objects;
	}

	@Override
	public int setRentalPermitInactive(int appid, String user, String rentalRemoveRemark) {
		// TODO Auto-generated method stub

		Date d1 = new Date();
		String cnclddate = d1.toString();
		String Sql_Query = "update rental_info set cancel_remark='" + rentalRemoveRemark
				+ "', is_in_active=1,isrenewable=0,remarks=CONCAT(ifnull(remarks,''), '--Cancelled by " + user + " on "
				+ cnclddate + " --')where id=" + appid;
		int app = entitymanager.createNativeQuery(Sql_Query).executeUpdate();

		return app;

	}

	@Override
	public int setRentalPermitInactiveInvoice(int appid, String user) {
		// TODO Auto-generated method stub

		Date d1 = new Date();
		String cnclddate = d1.toString();
		String Sql_Query = "update rental_info set is_in_active=1,isrenewable=0,remarks=CONCAT(ifnull(remarks,''), '--Cancelled by "
				+ user + " on " + cnclddate + " --')where id=" + appid;
		int app = entitymanager.createNativeQuery(Sql_Query).executeUpdate();

		return app;

	}

	@Override
	public RentalInfo findLatestRentalPermit(String rentalno) {
		// TODO Auto-generated method stub
		RentalInfo rental = null;
		String Sql_Query = "select * from rental_info  where rental_number='" + rentalno
				+ "' and is_in_active=0 order by start_date desc,id desc limit 1";
		try {
			rental = (RentalInfo) entitymanager.createNativeQuery(Sql_Query, RentalInfo.class).getSingleResult();
		} catch (Exception e) {

		}
		return rental;
	}

	@Override
	public void updateIsreuableAsZero(int id) {
		// TODO Auto-generated method stub

		String SQL_QUERY = "update AppMeta set isrenewable=0 where id=" + id;
		entitymanager.createQuery(SQL_QUERY).executeUpdate();
	}

	@Override
	public RentalInfo findTransferId(String id) {
		System.out.println("String ID ---" + id);
		// TODO Auto-generated method stub
//		String SQL_QUERY="select * from rental_info where renew_ids='"+id+"'";
		RentalInfo rental = null;

		String Sql_Query = "select * from rental_info where renew_ids='" + id + "'";
		try {
			rental = (RentalInfo) entitymanager.createNativeQuery(Sql_Query, RentalInfo.class).getSingleResult();
		} catch (Exception e) {

		}
		return rental;
	}

}
