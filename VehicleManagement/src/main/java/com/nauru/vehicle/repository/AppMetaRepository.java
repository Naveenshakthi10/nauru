package com.nauru.vehicle.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.Dashboard;

public interface AppMetaRepository extends JpaRepository<AppMeta, Integer>  {
	
	
	@Query("SELECT a FROM AppMeta a WHERE a.invoiceId = ?1")
	List<AppMeta> findByInvoiceId(int invoiceId);
	
	@Query(value="select month(start_date) as month,count(id) as count from app_meta where year(start_date)=?1 and status=6 and is_in_active=0 group by month",nativeQuery = true)
	ArrayList<Dashboard> getYearwiseCount(int year);
	
	@Query("SELECT a FROM AppMeta a  WHERE a.policyNumber = ?1 and a.isOldRecord=0")
	List<AppMeta> checkPolicyNumber(String policyNumber);
	
	@Query("select a from AppMeta a where status=?1")
	List<AppMeta> filterby(int filterby);
	
	@Query(value="select * from app_meta am inner join app_master ama on am.appmaster_id=ama.id inner join vehicle_details v on "
			+ "ama.vehicle_id=v.id where v.plate_number=?1 and am.is_in_active=0 "
			+ "order by am.start_date desc,am.id desc limit 1",nativeQuery=true)
    AppMeta findLatestApplication(String platenumber);
	
	@Query(value="SELECT * FROM app_meta am inner join app_master ama on am.appmaster_id=ama.id inner join vehicle_details v on "
			+ "ama.vehicle_id=v.id where v.plate_number=?1 and am.is_in_active=0 and is_transferred=0",nativeQuery=true)
	List<AppMeta> checkplateNumberDuplicatesfromApp(String plateNumber);
	
	@Query(value="SELECT * FROM app_meta am inner join app_master ama on am.appmaster_id=ama.id inner join vehicle_details v on "
			+ "ama.vehicle_id=v.id where "
			+ "(v.vin_number = ?1 and v.vin_number!='' OR v.chasis_number =?2 and v.chasis_number!='' OR "
			+ "v.engine_number =?3 and v.engine_number!='' OR v.frame_number =?4 and v.frame_number!='') and am.is_in_active=0",nativeQuery=true)
	List<AppMeta> checkvehicleNumberDuplicatesfromApp(String vin,String chasis,String engine,String frame);
	
	

	
	@Query(value="SELECT * FROM app_meta am inner join app_master ama on am.appmaster_id=ama.id inner join vehicle_details v on "
			+ "ama.vehicle_id=v.id where (v.vin_number = ?1 and v.vin_number!='' OR v.chasis_number =?2 and v.chasis_number!='' OR " 
			+"v.engine_number =?3 and v.engine_number!='' OR v.frame_number =?4 and v.frame_number!='') and v.plate_number!=?5 and am.is_in_active=0 and is_transferred=0",nativeQuery=true)
	List<AppMeta> checkDuplicatesRenewalfromApp(String vinNumber, String chasisNumber, String engineNumber,String frameNumber,String plateno);

@Query(value="SELECT * FROM app_meta am inner join app_master ama on am.appmaster_id=ama.id inner join vehicle_details v on " 
					+ "ama.vehicle_id=v.id where v.plate_number=?1",nativeQuery=true)
public List<AppMeta> getAppByPlateNo(String plateNumber);
//	@Query("SELECT a FROM AppMeta a  WHERE a.policyNumber = ?1")
//  List<AppMeta> getupdateExpirity(String policyNumber);


}
