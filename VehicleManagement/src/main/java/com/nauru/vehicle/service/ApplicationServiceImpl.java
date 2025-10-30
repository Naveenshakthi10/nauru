package com.nauru.vehicle.service;

import static java.time.temporal.TemporalAdjusters.lastDayOfYear;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.Dao.ApplicationDao;
import com.nauru.vehicle.model.AppMaster;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.model.ownerDetails;
import com.nauru.vehicle.model.vehicleInfo;
import com.nauru.vehicle.repository.AppMasterRepository;
import com.nauru.vehicle.repository.AppMetaRepository;
import com.nauru.vehicle.repository.RentalInfoRepository;
import com.nauru.vehicle.repository.VehicleInfoRepository;
import com.nauru.vehicle.repository.ownerDetailsRepository;

@Service("applicationService")
public class ApplicationServiceImpl implements ApplicationService {
	
	@Autowired
	private AppMasterRepository appmasterrepository;
	
	@Autowired
	private AppMetaRepository appmetarepository;
	
	@Autowired
	private ApplicationDao applicationdao;
	
	@Autowired
	private ownerDetailsRepository ownerdetailsrepository;
	
	@Autowired
	private VehicleInfoRepository vehicleinforepository;
	
	@Autowired
	private Adminservice adminservice;
	
	@Autowired
	RentalInfoRepository rentalInfoRepository; 
	
	@PersistenceContext
	private EntityManager entitymanager;

	@Override
	public void SaveApplication(AppMaster app) {
		// TODO Auto-generated method stub
		appmasterrepository.save(app);

	}

	@Override
	public AppMaster getAppMasterbyId(int id) {
		// TODO Auto-generated method stub
		return appmasterrepository.findOne(id);
	}

	
	@Override
	public List<AppMeta> getAllApplications() {
		//Pageable pageable
		// TODO Auto-generated method stub
				List<AppMeta> page=	appmetarepository.findAll();
				return page;
	}
//=============================================================================
	@Override
	public void SaveApplicationMeta(AppMeta appmeta) {
		// TODO Auto-generated method stub
		
		AppMeta mergedAppMeta = applicationdao.MergeAppMeta(appmeta);
		
		appmetarepository.save(mergedAppMeta);
		
	}
//============================================================================

	@Override
	public void UpdateApplications(AppMeta appmeta) {
		// TODO Auto-generated method stub
		appmetarepository.saveAndFlush(appmeta);
	}
	
	@Override
	public AppMeta getAppMetabyId(int id) {
		// TODO Auto-generated method stub
		return appmetarepository.findOne(id);
	}

	@Override
	public List<Object[]> getSortedClassfication(int[] ids) {
		// TODO Auto-generated method stub
		return applicationdao.getSortedRegClassfication(ids);
	}

	@Override
	public List<Object[]> getSortedOtherFees(int[] ids) {
		// TODO Auto-generated method stub
		return applicationdao.getSortedOtherFees(ids);
	}

	@Override
	public List<Object[]> getSortedInsClassification(int[] ids) {
		// TODO Auto-generated method stub
		return applicationdao.getSortedInsClassification(ids);
	}
 
	@Override
	public List<AppMeta> listByInvoiceId(int invoice_id) {
		// TODO Auto-generated method stub
		return appmetarepository.findByInvoiceId(invoice_id);
	}

	@Override
	public void SaveOwnerDetails(ownerDetails owner) {
		// TODO Auto-generated method stub
		ownerdetailsrepository.save(owner);
		
	}

	@Override
	public ownerDetails getownerdetailsbyId(int id) {
		// TODO Auto-generated method stub
		return ownerdetailsrepository.findOne(id);
	}

	@Override
	public List<ownerDetails> getAllOwners() {
		// TODO Auto-generated method stub
		return ownerdetailsrepository.findAll();
	}

	@Override
	public List<vehicleInfo> checkDuplicates(String vinNumber, String chasisNumber, String engineNumber,String frameNumber) {
		// TODO Auto-generated method stub
		System.out.println("Worked here");
		return vehicleinforepository.checkDuplicates(vinNumber, chasisNumber, engineNumber,frameNumber);
	}

	@Override
	public List<Object[]> listSearch(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return applicationdao.listSearch(searchValue, filterBy);
	}
	public int checkvehiclecount(String vinNumber, String chasisNumber, String engineNumber) {
		// TODO Auto-generated method stub
		return applicationdao.checkDuplicates(vinNumber, chasisNumber, engineNumber);
	}

	@Override
	public ownerDetails saveOwner(ownerDetails owner) {
		// TODO Auto-generated method stub
		return ownerdetailsrepository.save(owner);
	}

	public int countofIssued(int status) {
		// TODO Auto-generated method stub
		return applicationdao.IssuedCount(status);
	}

	@Override
	public List<vehicleInfo> checkPlateNumberDuplicates(String plateNumber) {
		// TODO Auto-generated method stub
		return vehicleinforepository.checkplateNumberDuplicates(plateNumber);
	}

	@Override
	public List<AppMeta> checkPolicyNumberDuplicates(String policyNumber) {
		// TODO Auto-generated method stub
		return appmetarepository.checkPolicyNumber(policyNumber);
	}

	@Override
	public void updateExpirity(String date) {
		applicationdao.updateExpirityBydate(date);
		}
	 public List<AppMeta> filterby(int filterby){
		return appmetarepository.filterby(filterby);
		
	}
		public int CheckAPpStatus(int appid) {
			return applicationdao.CheckAPpStatus(appid);
		}
		public AppMeta findOne(int appid) {
			return appmetarepository.findOne(appid);
		}

		@Override
		public List<vehicleInfo> checkDuplicatesRenewal(String vinNumber, String chasisNumber, String engineNumber,String frameNumber,
				String plateno) {
			// TODO Auto-generated method stub
			return vehicleinforepository.checkDuplicatesRenewal(vinNumber, chasisNumber, engineNumber,frameNumber, plateno);
		}

		@Override
		public VehicleClassification getDifferencefees(Long Id) throws ParseException  {
			// TODO Auto-generated method stub
			Settings settings=adminservice.getsettings();
			if(settings.getIsProRate()==1) {
			
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			SimpleDateFormat s1 = new SimpleDateFormat("dd-MMM-yyyy");
			
			 LocalDate now =LocalDate.now() ;
			 LocalDate lastDay = now.with(lastDayOfYear());
			
			
			    String datee = lastDay.format(dtf);
		
				Date validupto = s1.parse(datee);
				System.out.println(validupto);
				Date start=new Date();
				System.out.println(start);
				
				Calendar startCalendar = new GregorianCalendar();
				startCalendar.setTime(start);
				Calendar endCalendar = new GregorianCalendar();
				endCalendar.setTime(validupto);
			//	int diffYear = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
				int diffMonth =endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH)+1;
				VehicleClassification classi=adminservice.getClassification(Id);
				Double totalfee=(double)(classi.getFees()/12 ) * diffMonth;
				DecimalFormat f = new DecimalFormat("##.00");
				String rndValue=f.format(totalfee);
				Double rounded=Double.parseDouble(rndValue);
			//	int totalfee1=Double.parseDouble(totalfee);
			//	Double.parseDouble(s)
			    classi.setFees(rounded);
				System.out.println(diffMonth);
				entitymanager.detach(classi);
				return classi;
				
			}
			else {
				
				VehicleClassification classi=adminservice.getClassification(Id);
				return classi;
				
			}
			
		}	

		@SuppressWarnings("static-access")
		@Override
		public Date getEnddate() throws ParseException {
			// TODO Auto-generated method stub
			
			Settings settings=adminservice.getsettings();
			if(settings.getIsProRate()==1) {
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			SimpleDateFormat s1 = new SimpleDateFormat("dd-MMM-yyyy");
			
			LocalDate now = LocalDate.now();
			LocalDate lastDay = now.with(lastDayOfYear());
			String datee = lastDay.format(dtf);
			Date validupto = s1.parse(datee);
			System.out.println("Valid UptoAppSerImpl--" + validupto);

			return validupto;
			}
			else {
			//	DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			//	SimpleDateFormat s1 = new SimpleDateFormat("dd-MMM-yyyy");
			//	 LocalDate now =LocalDate.now() ;
				 Calendar Calendar = new GregorianCalendar();
				 Date date=new Date();
			//	 String datee = now.format(dtf);
			//	 Date validupto = s1.parse(datee);
				 Calendar.setTime(date);
				 Calendar.add(Calendar.YEAR, 1);
				 Date validupto=Calendar.getTime();
				 System.out.println(validupto);
				 return validupto;
			}
		}
		@Override
		public Date getEnddateFromGiven(Date dates) throws ParseException  {
			// TODO Auto-generated method stub
//			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
					//	SimpleDateFormat s1 = new SimpleDateFormat("dd-MMM-yyyy");
					//	 LocalDate now =LocalDate.now() ;
						 Calendar Calendar = new GregorianCalendar();
						 Date date=new Date();
					//	 String datee = now.format(dtf);
					//	 Date validupto = s1.parse(datee);
						 Calendar.setTime(dates);
						 Calendar.add(Calendar.YEAR, 1);
						 Date validupto=Calendar.getTime();
						 return validupto;
		}
		
		@Override
		public int setApplicationInactive(int appid,String user,String cancelRemark) {
			// TODO Auto-generated method stub
			
			return applicationdao.setApplicationInactive(appid,user,cancelRemark);
			
		}

		@Override
		public List<AppMeta> checkplateNumberDuplicatesfromApp(String plateNumber) {
			// TODO Auto-generated method stub
			return appmetarepository.checkplateNumberDuplicatesfromApp(plateNumber);
		}

		@Override
		public List<AppMeta> checkvehicleNumberDuplicatesfromApp(String vin,String chasis,String engine,String frame) {
			// TODO Auto-generated method stub
			return appmetarepository.checkvehicleNumberDuplicatesfromApp(vin,chasis,engine,frame);
		}

		@Override
		public List<AppMeta> checkDuplicatesRenewalfromApp(String vinNumber, String chasisNumber, String engineNumber,
				String frameNumber, String plateno) {
			// TODO Auto-generated method stub
			return appmetarepository.checkDuplicatesRenewalfromApp(vinNumber, chasisNumber, engineNumber, frameNumber, plateno);
		}

		@Override
		public List<AppMeta> getAppByPlateNo(String plateNumber) {
			// TODO Auto-generated method stub
			return appmetarepository.getAppByPlateNo(plateNumber);
		}

		@Override
		public int setTransfferedApps(int[] ids,String plateno) {
			// TODO Auto-generated method stub
			return applicationdao.setTransfferedApps(ids, plateno);
		}

		@Override
		public List<vehicleInfo> getVehicles(int[] ids) {
			// TODO Auto-generated method stub
			return applicationdao.getVehicles(ids);
		}

		@Override
		public void saveRental(RentalInfo rental) {
			// TODO Auto-generated method stub
			applicationdao.saveRental(rental);
			
		}
		

//		@Override
//		public void updateRental(RentalInfo rental) {
//			// TODO Auto-generated method stub
//			entitymanager.merge(rental);
//		}
		
		
		

		@Override
		public RentalInfo ViewRental(int id) {
			// TODO Auto-generated method stub
			return applicationdao.ViewRental(id);
		}

		@Override
		public List<AppMeta> getAppByVehicleId(int[] id) {
			// TODO Auto-generated method stub
			return applicationdao.getAppByVehicleId(id);
		}

		public List<RentalInfo> listRentalSearch(String searchValue, String filterBy) {
			// TODO Auto-generated method stub
			return applicationdao.listRentalSearch(searchValue, filterBy);

		}

		@Override
		public List<RentalInfo> listRenalInfoByInvoiceId(InvoiceInfo invoice_id) {
			// TODO Auto-generated method stub
			return rentalInfoRepository.findByInvoiceId(invoice_id);
		}

		@Override
		public void SaveApplicationRentalInfo(RentalInfo rental) {
			// TODO Auto-generated method stub
			rentalInfoRepository.save(rental);
			
		}

		@Override
		public int setRentalPermitInactive(int appid, String user, String rentalRemoveRemark) {
			// TODO Auto-generated method stub
			return applicationdao.setRentalPermitInactive(appid, user,rentalRemoveRemark);
		}
		
		@Override
		public int setRentalPermitInactiveInvoice(int appid, String user) {
			// TODO Auto-generated method stub
			return applicationdao.setRentalPermitInactiveInvoice(appid, user);
		}

		@Override
		public RentalInfo findLatestRentalPermit(String rentalno) {
			// TODO Auto-generated method stub
			return applicationdao.findLatestRentalPermit(rentalno);
		}

		@Override
		public void updateRentalExpirityBydate(String date) {
			// TODO Auto-generated method stub
			applicationdao.updateRentalExpirityBydate(date);
		}
		
		@Override
		public void updateRentalBydate(String date,int id) throws ParseException {
			// TODO Auto-generated method stub
			applicationdao.updateRentalBydate(date,id);
		}

		@Override
		public void updateIsreuableAsZero(int id) {
			// TODO Auto-generated method stub
			applicationdao.updateIsreuableAsZero(id);
		}

		@Override
		public RentalInfo transferId(String transferId) {
			// TODO Auto-generated method stub
			return applicationdao.findTransferId(transferId);
		}

	

		

		



}
