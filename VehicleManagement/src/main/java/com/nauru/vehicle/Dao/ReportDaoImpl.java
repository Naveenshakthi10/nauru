package com.nauru.vehicle.Dao;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.ownerDetails;

@Repository
@Transactional
public class ReportDaoImpl implements ReportDao{
	
	@PersistenceContext
	private EntityManager entitymanager;
	
	
	@Override
	public List<Object[]> getInsuranceReportWithInvoice(String todayDate) {
		// TODO Auto-generated method stub
		String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.frame_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,ttl.sm,am.start_date,am.end_date,am.is_in_active,invo.invoice_num from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id inner join invoice_info invo on invo.id=am.invoice_id INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification left outer join (select pft.payment_info_id,sum(ft.other_fee) as sm from payment_info_fee_types pft inner join fee_type ft on ft.id=pft.fee_types_id group by pft.payment_info_id) as ttl on ttl.payment_info_id=py.id where am.last_updated LIKE ('"+todayDate+"%') and am.status=6 order by ap.create_date desc";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Object[]> getMonthlyExcelReportWithInvoice(String fromDate, String toDate) {
		//String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification where ap.create_date between '"+fromDate+"' and '"+toDate+"' order by ap.create_date desc";
	//	String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.frame_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,ttl.sm,am.start_date,am.end_date ,am.is_in_active  from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification left outer join (select pft.payment_info_id,sum(ft.other_fee) as sm from payment_info_fee_types pft inner join fee_type ft on ft.id=pft.fee_types_id group by pft.payment_info_id) as ttl on ttl.payment_info_id=py.id where am.start_date between '"+fromDate+"' and '"+toDate+"'  order by ap.create_date desc";
	//  jeen----> add receipt
		String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.frame_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,ttl.sm,am.start_date,am.end_date ,am.is_in_active,invo.receipt_num,invo.invoice_num  from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id INNER JOIN invoice_info invo on am.invoice_id=invo.id INNER JOIN app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification left outer join (select pft.payment_info_id,sum(ft.other_fee) as sm from payment_info_fee_types pft inner join fee_type ft on ft.id=pft.fee_types_id group by pft.payment_info_id) as ttl on ttl.payment_info_id=py.id where am.start_date between '"+fromDate+"' and '"+toDate+"'  order by ap.create_date desc";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Object[]> getInsuranceReport(String todayDate) {
		// TODO Auto-generated method stub
		//System.out.println(todayDate.toString()+"HHHHHHHHHHHHHHHHHHHHHHHhhhhh");
		String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.frame_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,am.start_date,am.end_date,is_in_active  from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification where am.last_updated LIKE '"+todayDate+"%' and am.status=6 order by ap.create_date desc";
		//String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,ttl.sm  from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification left outer join (select pft.payment_info_id,sum(ft.other_fee) as sm from payment_info_fee_types pft inner join fee_type ft on ft.id=pft.fee_types_id group by pft.payment_info_id) as ttl on ttl.payment_info_id=py.id where ap.create_date LIKE '"+todayDate+"%'  order by ap.create_date desc";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Object[]> getMonthlyExcelReport(String fromDate, String toDate) {
		// TODO Auto-generated method stub
		
		String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.frame_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,am.start_date,am.end_date,am.is_in_active  from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification where am.start_date between '"+fromDate+"' and '"+toDate+"' order by ap.create_date desc";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Object[]> getExpiredReport(String fromdate, String todate) {
		// TODO Auto-generated method stub
		String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.frame_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,ttl.sm,am.start_date,am.end_date,am.is_in_active , invo.receipt_num,invo.invoice_num from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id  inner join invoice_info invo on invo.id=am.invoice_id INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification left outer join (select pft.payment_info_id,sum(ft.other_fee) as sm from payment_info_fee_types pft inner join fee_type ft on ft.id=pft.fee_types_id group by pft.payment_info_id) as ttl on ttl.payment_info_id=py.id where am.end_date between '"+fromdate+"' and '"+todate+"' and is_expired=1 and isrenewable=1 and is_in_active=0 order by am.end_date desc";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList; 
	}
	
	@Override
	public List<Object[]> getInvoiceReport(String fromDate, String toDate, String status) {
		String query="select info.invoice_num,ow.name, info.receipt_num,info.total_amount,info.type,info.status from invoice_info info inner join ownerdetails ow on info.owner_id=ow.id  where info.write_date between '"+fromDate+"' and '"+toDate+"'  order by info.write_date desc";
		// TODO Auto-generated method stub
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(query).getResultList();
		return resultList; 
	}
	

	@Override
	public List<Object[]> getExpiredReportALL() {
		String SQL_QUERY ="select ap.create_date,vd.vehicle_make,vd.vehicle_model,vd.body_type,vd.year_of_manufacture,vd.vehicle_type,vd.reg_classification,vd.classification,vd.color,vd.fuel_type,vd.vin_number,vd.chasis_number,vd.engine_number,vd.frame_number,vd.engine_size,vd.plate_number,vd.vehicle_purpose,ow.is_organisation,ow.name,ow.address,ow.phone_number,py.fees,py.ins_premium,py.total_amount,am.status,am.type,am.policy_number,ttl.sm,am.start_date,am.end_date,am.is_in_active,invo.receipt_num,invo.invoice_num  from app_meta am inner join ownerdetails ow on am.owner_id=ow.id inner join payment_info py on py.id=am.payment_id inner join invoice_info invo on invo.id=am.invoice_id  INNER JOIN  app_master ap ON am.appmaster_id=ap.id inner join vehicle_details vd on vd.id=ap.vehicle_id inner join vehicle_classification vc on vc.id=vd.classification left outer join (select pft.payment_info_id,sum(ft.other_fee) as sm from payment_info_fee_types pft inner join fee_type ft on ft.id=pft.fee_types_id group by pft.payment_info_id) as ttl on ttl.payment_info_id=py.id where is_expired=1 and isrenewable=1 and is_in_active=0 order by am.end_date desc";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList; 
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AppMeta> getCustomerReport(int[] ids) {
		// TODO Auto-generated method stub
		String query="Select * from app_meta am join invoice_info invo on am.invoice_id=invo.id join app_master ap on am.appmaster_id=ap.id join vehicle_details v on ap.vehicle_id=v.id join" + 
				 " ownerdetails ow on am.owner_id=ow.id where am.id in("+Arrays.toString(ids).replace("[", "").replace("]","")+")";
		List<AppMeta> appps=entitymanager.createNativeQuery(query,AppMeta.class).getResultList();
		
		return appps;
	}
	
	@SuppressWarnings("unchecked")
	 public List<RentalInfo> getRentalReport(Map<String,String> params){
		String query="";
		DateFormat dtf = new SimpleDateFormat("yyyy-MM-dd");

		if(params.get("type").equals("all")) {
			if(params.get("datetype").equals("monthly")) {
	       query="select * from rental_info where start_date between '"+params.get("fromdate")+"' and '"+params.get("todate")+"' order by id desc";
			}
			else if(params.get("datetype").equals("today")) {
			       query="select * from rental_info where start_date like '"+dtf.format(new Date())+"%' order by id desc";
			}
			else {
			       query="select * from rental_info order by id desc";
			}
		}
	   else {
	    	if(params.get("datetype").equals("monthly")) {
		   query="select * from rental_info where end_date between '"+params.get("fromdate")+"' and '"+params.get("todate")+"' and is_expired=1 and isrenewable=1 order by id desc";
	    	}
	    	else if(params.get("datetype").equals("today")) {
			       query="select * from rental_info where end_date = '"+dtf.format(new Date())+"' and is_expired=1 and isrenewable=1 order by id desc";
			}
			else {
			       query="select * from rental_info where is_expired=1 and isrenewable=1 order by id desc";
			}
	    	}
		 return entitymanager.createNativeQuery(query,RentalInfo.class).getResultList();
		 
	 }

	@Override
	public List<ownerDetails> getOwner(String ownersName) {
		String SQL_QUERY ="";
		 SQL_QUERY ="select a.name from ownerdetails a where a.name LIKE '"+ownersName+"%'  ";
		@SuppressWarnings("unchecked")
		List<ownerDetails> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		
//		for(Object[] obj:resultList)
//		{
//			System.out.println("REPORT DAO::"+Arrays.toString(obj));
//		}
		return resultList;
	}

	
	@Override
	public List<ownerDetails> getOwnerInvoice(String ownersName) {
		String SQL_QUERY ="";
		SQL_QUERY="SELECT ow.name from ownerdetails ow INNER JOIN app_meta app ON ow.id=app.owner_id WHERE app.is_in_active=0 and app.status=3 AND ow.name LIKE '"+ownersName+"%' ";
//		 SQL_QUERY ="select a.name from ownerdetails a where a.name LIKE '"+ownersName+"%'  ";
		@SuppressWarnings("unchecked")
		List<ownerDetails> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}
	

}
