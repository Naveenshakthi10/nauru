package com.nauru.vehicle.service;


import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.Dao.RegistrationDao;
import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.model.RegistrationMeta;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.model.vehicleInfo;
import com.nauru.vehicle.repository.VehicleClassificationRepository;
import com.nauru.vehicle.repository.VehicleInfoRepository;

@Service("/utilservice")
public class UtilsServiceImpl implements UtilsService {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private VehicleClassificationRepository classificationRepository;
	
	@Autowired
	private RegistrationDao registrationdao;
	
	@Autowired
	VehicleInfoRepository vehicleInfoRepository;
	
	
	private static final DateFormat DATEFORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	@Override
	public Date getCurrentDate() {
		// TODO Auto-generated method stub
		Date date = new Date();
		Date currentDate = null;
		try {
			currentDate =  DATEFORMAT.parse(DATEFORMAT.format(date));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return currentDate;
	}
	@Override
	public Long getCurrentUserId() {
		// TODO Auto-generated method stub
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		return user.getId();
	}
	@Override
	public List<VehicleClassification> getClassificationbyType(String type, String apptype) {
		// TODO Auto-generated method stub
		return classificationRepository.findByVehicleType(type,apptype);
	}
	@Override
	public List<VehicleClassification> getClassificationList() {
		// TODO Auto-generated method stub
		return classificationRepository.findAll();
	}
	@Override
	public List<String> distinctClassification() {
		// TODO Auto-generated method stub
		return classificationRepository.getDistinctType();
	}
	@Override
	
	public List<VehicleClassification> getDistinctTypeClassification(String type){
		return classificationRepository.getDistinctTypeClassification(type);
	}
	@Override
	public List<VehicleClassification> getInsDistinctTypeClassification(String type) {
		// TODO Auto-generated method stub
		return classificationRepository.getInsDistinctTypeClassification(type);
	}


	@Override
	public List<String> distinctIncCalssification() {
		// TODO Auto-generated method stub
		return classificationRepository.getInsDistinctType();
	}
	@Override
	public String NumbertoWords(Long Number) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public List<VehicleClassification> getClassificationbyInsType(String type) {
		// TODO Auto-generated method stub
		return classificationRepository.findByVehType(type);
	}
	@Override
	public String classificationNamebyId(Long id) {
		// TODO Auto-generated method stub
		return classificationRepository.findbyId(id);
	}
	@Override
	public List<FeeTypes> getFeeTypesbyPaymentId(int id) {
		// TODO Auto-generated method stub
		return registrationdao.getFeeTypesbyPaymentId(id);
	}
	@Override
	public VehicleClassification getClassificationbyId(Long id) {
		// TODO Auto-generated method stub
		return classificationRepository.findOne(id);
	}
	@Override
	public InsuranceMeta MapRegisterToInsurance(RegistrationMeta register) {
		// TODO Auto-generated method stub
		InsuranceMeta insuranceMeta = new InsuranceMeta();
		insuranceMeta.setVehicleId(register.getVehicleId());
		insuranceMeta.setOwnerId(register.getOwnerId());
		//insuranceMeta.setPaymentId(register.getPaymentId());
		insuranceMeta.setCreateDate(register.getCreateDate());
		insuranceMeta.setStartdate(register.getRegisterdate());
		insuranceMeta.setEnddate(register.getValidupto());
		insuranceMeta.setStatus(1);
		//insuranceMeta.setwrite
		return insuranceMeta;
	}
	@Override
	public RegistrationMeta MapInsuranceToRegister(InsuranceMeta insurance) {
		// TODO Auto-generated method stub
		RegistrationMeta registration  = new RegistrationMeta();
		registration.setVehicleId(insurance.getVehicleId());
		registration.setOwnerId(insurance.getOwnerId());
		//registration.setPaymentId(insurance.getPaymentId());
		registration.setCreateDate(insurance.getCreateDate());
		registration.setRegisterdate(insurance.getStartdate());
		registration.setValidupto(insurance.getEnddate());
		return registration;
	}
	@Override
	public String getUpdateExpirity(String date) {
		
		return null;
	}
	@Override
	public List<vehicleInfo> getpaleteNumberLike(String plateNumber) {
		// TODO Auto-generated method stub
		
		return vehicleInfoRepository.findByPlateNumberContainingIgnoreCase(plateNumber);
	}
	@Override
	public String getCurrrntFinancialYear() {
	    
		int CurrentMonth = (Calendar.getInstance().get(Calendar.MONTH)+1);
		DateFormat dateFormat = new SimpleDateFormat("yyyy");
		Date date = new Date();
	    String currntFinacialYear="";
	    if(CurrentMonth<7)
	    { 
	    	currntFinacialYear=dateFormat.format(date);
	    	
	    }
	    else
	    {
	    	Instant instant = date.toInstant();
	    	ZonedDateTime zdt = instant.atZone(ZoneId.systemDefault());
	    	LocalDate datess = zdt.toLocalDate();
	        datess = datess.plusYears(1);
	    	currntFinacialYear= datess.format(
	    	                	    DateTimeFormatter.ofPattern("yyyy"));
	    }
		return currntFinacialYear;
	}
	@Override
	public void updateInvoiceNumber() {
		// TODO Auto-generated method stub
		registrationdao.updateInvoiceNumber();
	}
	
	}
