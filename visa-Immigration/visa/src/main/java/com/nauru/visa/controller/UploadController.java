package com.nauru.visa.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.WrapperObjects;
import com.nauru.visa.models.inOut;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.ArrivalService;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaRenewalService;

@Controller
@RequestMapping(value="/upload")
public class UploadController {
	
	@Autowired
	public AdminService adminservice;
	@Autowired
	public VisaApplicationService visaapplicationservice;
	@Autowired
	public VisaRenewalService renewalservice;
	@Autowired
	public ArrivalService arrivalservice;
	@Autowired
	public AuthenticationService authenticationService;
		
	@RequestMapping(value="/add", method=RequestMethod.GET)
	public ModelAndView addFromExcel(){
		ModelAndView mv = new ModelAndView("upload");
		return mv;
		
	}
	
	
	@RequestMapping(value="/processExcel", method=RequestMethod.POST)
	public ModelAndView processExcel(Model model, @RequestParam("excelfile") MultipartFile excelfile, @RequestParam("type_visa") String type_visa){
		System.out.println("Visa Type is :"+type_visa);
		try {
            XSSFWorkbook myWorkBook = new XSSFWorkbook (excelfile.getInputStream());
            XSSFSheet mySheet = myWorkBook.getSheetAt(0);
            Iterator<Row> rowIterator = mySheet.iterator();
            while (rowIterator.hasNext()) {
            	//System.out.println("Visa Type is :"+type_visa);
                Row row = rowIterator.next();
                Iterator<Cell> cellIterator = row.cellIterator();
            	ApplicantInfo appinfo = new ApplicantInfo();
            	PassportInfo pasinfo = new PassportInfo();
            	VisaInfo vsinfo = new VisaInfo();
            	PaymentInfo pyinfo = new PaymentInfo();
            	RenewalInfo renewalinfo = new RenewalInfo();
            	String visatype ="";
            	String classification ="";
            	String visa_number ="";
            	int duration_type = 2;
            	boolean renewal = false;
            	Date issued_date = null;
            	Long duration = null;
            	String value="";
            	Date alldates = null;
                
            	System.out.println("Row Index is :"+row.getRowNum());
                while (cellIterator.hasNext()) {
                    Cell cell = cellIterator.next();
                    if(cell.getRowIndex() > 1  && cell.getRowIndex() < 91){
                    
                    	
                        switch (cell.getCellType()) {
                        case Cell.CELL_TYPE_STRING:
                            //System.out.print("S --"+cell.getColumnIndex()+"---"+cell.getStringCellValue() + "\n");
                        	value = cell.getStringCellValue();
                            break;
                        case Cell.CELL_TYPE_NUMERIC:
                            if(cell.getColumnIndex() == 16 || cell.getColumnIndex() == 17 || cell.getColumnIndex() == 18 || cell.getColumnIndex() == 15 ){
                            	//System.out.print("D--"+cell.getColumnIndex()+"---"+cell.getDateCellValue());
                            	SimpleDateFormat dt = new SimpleDateFormat("dd-mmm-yyyy");
                            	String temp_date  = dt.format(cell.getDateCellValue());
                            	alldates = cell.getDateCellValue();
                            }else{
                            	//System.out.print("N--"+cell.getColumnIndex()+"---"+cell.getNumericCellValue() + "\n");
                            	value = String.valueOf(cell.getNumericCellValue());
                            }
                            
                            
                            break;
                        case Cell.CELL_TYPE_BOOLEAN:
                            //System.out.print("B--"+cell.getColumnIndex()+"---"+cell.getBooleanCellValue() + "\n");
                            value = String.valueOf(cell.getBooleanCellValue());
                            break;
                        case Cell.CELL_TYPE_BLANK:
                        	//System.out.println("BL--"+cell.getColumnIndex()+"---"+"Blank Value");
                        	value ="";
                        default :
                     
                        }
                    if(cell.getColumnIndex() == 1){
                    	pasinfo.setSur_name(String.valueOf(value));
                    }
                    if(cell.getColumnIndex() == 2){
                    	//The value is First Name
                    	pasinfo.setFirst_name(String.valueOf(value));
                    }
                    if(cell.getColumnIndex() == 3){
                    	//The Value is Middle Name
                    	pasinfo.setMiddle_name(String.valueOf(value));
                    }
                    if(cell.getColumnIndex() ==4){
                    	//The value is Passport number
                    	pasinfo.setPassport_num(String.valueOf(value.replace(".", "").replace("E8", "").replace(".0", "")));
                    	//pasinfo.setPassport_num(String.valueOf(value.trim().replace(".", "")));
                    	//pasinfo.setPassport_num(value.replaceAll("[\u0000-\u001f]", ""));
                    }
                    if(cell.getColumnIndex() == 5){
                    	//The value is Gender
                    	System.out.println("Gender is :"+String.valueOf(value));
                    	if(String.valueOf(value) != ""){
                    		if(String.valueOf(value).trim().toLowerCase().charAt(0) == 'm'){
                        		pasinfo.setGender(String.valueOf("Male"));
                        	}else if(String.valueOf(value).trim().toLowerCase().charAt(0) == 'f'){
                        		pasinfo.setGender(String.valueOf("Female"));
                        	}else{
                        		pasinfo.setGender(String.valueOf("Others"));
                        	}
                    		
                    	}else{
                    		pasinfo.setGender(String.valueOf("Others"));
                    	}
                    	
                    	//pasinfo.setGender(String.valueOf(value));
                    }
                    if(cell.getColumnIndex() == 6){
                    	//The value is Visa Letter
                    	//System.out.println("Value Inside is :"+String.valueOf(value));
                    }
                    if(cell.getColumnIndex() == 7){
                    	//The value is Type Renewal or New Visa
                    	//System.out.println(String.valueOf(value).trim().toLowerCase().contains("r"));
                    	
                    	if(String.valueOf(value).trim().toLowerCase().contains("r")){
                    		renewal = true;
                    	}
                    }
                    if(cell.getColumnIndex() == 8){
                    	//The value is Nationality
                    	String Countrycode = "";
                    	String countryname = cell.getStringCellValue();
                    	pasinfo.setCountry_name(String.valueOf(value));
                    	if(countryname.isEmpty()){
                    		 Countrycode = "NIL";
                    	}else{
                    		CountryInfo country = adminservice.getCountryCodebyName(countryname);
                    		//System.out.println("From AdminService is : "+country.getCountry_code());
                    		if(country != null){
                    			Countrycode = country.getCountry_code();
                    		}else{
                    			Countrycode = countryname.substring(0, Math.min(countryname.length(), 3));
                    		}
                    	}
                    	System.out.println("Nationality is :"+Countrycode);
                    	pasinfo.setNationality(Countrycode);
                    }
                    if(cell.getColumnIndex() == 9){
                    	System.out.println("fhjhijdsivch value is :"+value);
                    	//The value is Visa Type
                    	if(value.indexOf('(') != -1){
                    		visatype =  value.substring(0, value.indexOf('('));
                        	classification = value.substring(value.indexOf("(") + 1, value.indexOf(")"));
                    	}else{
                    		visatype = String.valueOf(value);
                    	}
                    	//vsinfo.setClassification(classification);
                    	vsinfo.setVisa_type(value);
                    }
                    if(cell.getColumnIndex() == 10){
                    	//The value is Category
                    	Long category_id = null;
                    	if(visatype.trim().toLowerCase().charAt(0) == 'b'){  
                    		vsinfo.setClassification("Employment(RPC)");
                    		category_id = adminservice.getCategoryName("Business Visa", "Employment(RPC)", value);
                    	}
                    	if(visatype.trim().toLowerCase().charAt(0) == 'e'){  
                    		vsinfo.setClassification("Employment(RPC)");
                    		category_id = adminservice.getCategoryName("Business Visa", "Employment(RPC)", value);
                    	}
                    	if(visatype.trim().toLowerCase().charAt(0) == 'v'){   
                    		vsinfo.setClassification("Visit");
                    		category_id = adminservice.getCategoryName("Visitor Visa", "Visit", value);
                    	}
                    	if(visatype.trim().toLowerCase().charAt(0) == 'r'){     	
                    		category_id = adminservice.getCategoryName("Resident visa", "", value);
                    	}
                    	if(visatype.trim().toLowerCase().charAt(0) == 'd'){ 
                    		vsinfo.setClassification("Dependent(Others)");
                    		category_id = adminservice.getCategoryName("Dependent Visa", "Dependent(Others)", value);
                    	}
                    	
                    	//category_id = adminservice.getCategoryName(visatype, classification, value);
                    	if(category_id != null){
                    		vsinfo.setCategory(category_id);
                    	}else{
                    		vsinfo.setCategory((long) 16);
                    	}
                    	
                    }
                    if(cell.getColumnIndex() == 11){
                    	//The value is Duration
                    	if(String.valueOf(value) !=""){
                    		System.out.println("Duration value is :"+value);
                    		System.out.println("Row Index is :"+cell.getRowIndex());
                    		String [] strArray = value.split("[^A-Z0-9]+|(?<=[A-Z])(?=[0-9])|(?<=[0-9])(?=[A-Z])");
                    		System.out.println("Length is : "+strArray.length);
                    		if(strArray.length == 2){
                    		if(strArray[0] != ""){
                    			duration = Long.valueOf(strArray[0]);
                    			vsinfo.setDuration(duration);
                    		}
                    		if( strArray[1] != ""){
                    			if(strArray[1].trim().toLowerCase().charAt(0) == 'm'){
                            		vsinfo.setDuration_type((long) 1);
                            		duration_type = 1;
                            		
                            	}
                            	if(strArray[1].trim().toLowerCase().charAt(0) == 'y'){
                            		vsinfo.setDuration_type((long) 0);
                            		duration_type = 0;
                            	}
                    			
                    		}
                    		}
        	}
                    	
                    	
                    	//vsinfo.setDuration((long) 5);
                    	
                    }
                    if(cell.getColumnIndex() == 12){
                    	//The value is Visa Number
                    	//System.out.println("Value Inside is :"+String.valueOf(value));
                    	visa_number = String.valueOf(value);
                    	System.out.println("Visa Number is :"+visa_number);
                    	vsinfo.setVisa_number(String.valueOf(value));
                    }
                    if(cell.getColumnIndex() == 13){
                    	//The value is Payment Receipt
                    	//System.out.println("Value Inside is :"+String.valueOf(value));
                    	pyinfo.setReceipt_no(String.valueOf(value));
                    }
                    if(cell.getColumnIndex() == 14){
                    	//The value is Eligible for visa waiver
                    	//System.out.println("Value Inside is :"+String.valueOf(value));
                    }
                    if(cell.getColumnIndex() == 15){
                    	//The value is Arrival Date
                    	//System.out.println("Value Inside is :"+alldates);
                    	/*if(!String.valueOf(value).equals("")){
                    		DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                        	Date arrival_date = df.parse(String.valueOf(value));
                    	}*/
                    	
                    	appinfo.setArrival_date(alldates);
                    }
                    if(cell.getColumnIndex() == 16){
                    	//The value is Request Date
                    	//System.out.println("Value Inside is :"+alldates);
                    	//vsinfo.setRequest_date(alldates);
                    	/*if(!String.valueOf(value).equals("")){
                    		DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                        	Date request_date = df.parse(String.valueOf(value));
                        	//vsinfo.setRequest_date(request_date);
                    	}*/
                    	vsinfo.setRequest_date(alldates);
                    }
                    if(cell.getColumnIndex() == 17){
                    	//The value is Visa Issued Date
                    	//System.out.println("Value Inside is :"+alldates);
                    	/*if(!String.valueOf(value).equals("")){
                    		DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                        	Date issued_date = df.parse(String.valueOf(value));
                        	//vsinfo.setIssued_date(issued_date);
                    	}*/
                    	issued_date = alldates;
                    	vsinfo.setIssued_date(alldates);
                    }
                    if(cell.getColumnIndex() == 18){
                    	//The value is Visa Expiry Date
                    	//System.out.println("Value Inside is :"+alldates);
                    	/*if(!String.valueOf(value).equals("")){
                    		DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                        	Date expiry_date = df.parse(String.valueOf(value));
                        	//vsinfo.setExpiry_date(expiry_date);
                    	}*/
                    	/*if( alldates == null && issued_date != null && duration != null){
                    		Calendar cal = Calendar.getInstance();
                    		cal.setTime(issued_date);
                    		if(duration_type == 1){
                    			cal.set(Calendar.MONTH, (int) (cal.get(Calendar.MONTH)+duration));
                    		}else if( duration_type == 0){
                    			cal.set(Calendar.YEAR, (int) (cal.get(Calendar.YEAR)+duration));
                    		}
                    		//cal.set(Calendar.MONTH, (cal.get(Calendar.MONTH)+6));
                    		Date expiry = cal.getTime();
                    		System.out.println("Expiry Date is :"+expiry);
                    		vsinfo.setExpiry_date(expiry);
                    	}else{*/
                    		vsinfo.setExpiry_date(alldates);
                    	//}
                    	
                    }
                    if(cell.getColumnIndex() == 19){
                    	//The value is Sponsor Name
                    	System.out.println("Value Inside is :"+String.valueOf(value));
                    	
                    		appinfo.setSponsor_name(String.valueOf(value));
                    	
                    	
                    }
                    if(cell.getColumnIndex() == 20){
                    	//The value is Issued Officer Name
                    	//System.out.println("Value Inside is :"+String.valueOf(value));
                    
                    		appinfo.setOfficer_name(String.valueOf(value));
                    		vsinfo.setIssued_officer(String.valueOf(value));
                    	
                    }
                    if(cell.getColumnIndex() == 21){
                    	//The value is Remarks
                    	//System.out.println("Renewal is :"+renewal);
                    	//System.out.println("Value Inside is :"+String.valueOf(value));
                    /*	if(renewal){
                    		//System.out.println("Inside Renewal Save");
                    		renewalinfo.setRemarks(String.valueOf(value));
                    		renewalinfo.setStatus("renewed");
                    		PassportInfo passinfo = adminservice.getPassportInfo(pasinfo.getPassport_num());
                    		if(passinfo != null){
                    			Long applicant_id = adminservice.getAppIdbyPassport(pasinfo.getPassport_num());
                    			renewalinfo.setApplicant_id(applicant_id);
                    			renewalinfo.setPassport_id(passinfo.getId());
                    		}else{
                    			Long pass_id = visaapplicationservice.SavePassport(pasinfo);
                    			renewalinfo.setPassport_id(pass_id);
                    		}
                    		//Long applicant_id = adminservice.getAppIdbyVisaNum(visa_number);
                    		
                    		renewalinfo.setPaymentinfo(pyinfo);
                    		renewalinfo.setVisainfo(vsinfo);
                    		renewalservice.saveVisaRenewal(renewalinfo);*/
                    		
                    	//}else{
                    	PassportInfo passinfo = adminservice.getPassportInfo(pasinfo.getPassport_num());
                		if(passinfo != null){
                			appinfo.setPassport_info(passinfo);
                		}else{
                			appinfo.setPassport_info(pasinfo);
                		}
                    		appinfo.setRemarks(String.valueOf(value));
                            appinfo.setStatus("issued");
                            
                            appinfo.setVisainfo(vsinfo);
                            
                            pyinfo.setTotal_amount(BigDecimal.ZERO);
                            appinfo.setPaymentinfo(pyinfo);
                            visaapplicationservice.saveVisaApplication(appinfo);
                    		
                    	//}
                    	
                    }
                    
                   
                    }
                }
                
                
            }


		} catch (Exception e) {
			e.printStackTrace();
		}


		return null;
		
		
	}
	
	
	
	
	@RequestMapping(value="/arrival/direct_excel", method=RequestMethod.GET)
	public ModelAndView addFromExcel_direct_immi(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		ModelAndView mv = new ModelAndView("arrival/direct_excel");
		mv.addObject("user", user);
		mv.addObject("role", role);
		return mv;
		
	}
	
	/*@RequestMapping(value="/directExcel", method=RequestMethod.POST)
	public ModelAndView directExcel(Model model, @RequestParam("excelfile") MultipartFile excelfile, @RequestParam("entry_type") String entry_type){
		System.out.println("Visa Type is :"+entry_type);
		try {
            XSSFWorkbook myWorkBook = new XSSFWorkbook (excelfile.getInputStream());
            XSSFSheet mySheet = myWorkBook.getSheetAt(0);
            Iterator<Row> rowIterator = mySheet.iterator();
            while (rowIterator.hasNext()) {
            	//System.out.println("Visa Type is :"+type_visa);
                Row row = rowIterator.next();
                Iterator<Cell> cellIterator = row.cellIterator();
                WrapperObjects immigration=new WrapperObjects();
            	
                PassportInfo pasinfo = new PassportInfo();
            	VisaInfo vsinfo = new VisaInfo();
            	PassengerInfo passengerInfo=new PassengerInfo();
            	
            	String visa_number ="";
            	boolean renewal = false;
                while (cellIterator.hasNext()) {
                    Cell cell = cellIterator.next();

                    if(cell.getRowIndex() != 0){
                    	String value="";
                    	Date alldates = null;
                        switch (cell.getCellType()) {
                        case Cell.CELL_TYPE_STRING:
                        	 System.out.print("S --"+cell.getColumnIndex()+"---"+cell.getStringCellValue() + "\n");
                        	value = cell.getStringCellValue();
                        	System.out.println("cell value:"+value);
                            break;
                        case Cell.CELL_TYPE_NUMERIC:
                            if(cell.getColumnIndex() == 16 ){
                            	alldates = cell.getDateCellValue();
                            }else{
                            	value = String.valueOf(cell.getNumericCellValue());
                            }
                            
                            
                            break;
                        case Cell.CELL_TYPE_BOOLEAN:
                            value = String.valueOf(cell.getBooleanCellValue());
                            break;
                        case Cell.CELL_TYPE_BLANK:
                        	value ="";
                        default :
                     
                        }
                        Long passportId;   
                        PassportInfo pasdetail;
                 //passport number     
                     if(cell.getColumnIndex() ==0){
                    	 System.out.println("Passport number Inside is :"+String.valueOf(value).trim());
                 
                   pasdetail=	arrivalservice.getpassportDetails(value);
                   
                   
                   
                   
                    	 if(pasdetail != null){
                    		 System.out.println(" Passport Info is Not Null");
                    		 System.out.println("passport is :"+pasdetail.getId());
                    		 passportId = pasdetail.getId();
                    	 }else{
                    		 System.out.println("Passport Info is Null");
                    		
                    		//passport number
                    		if(cell.getColumnIndex()==0){
                    			System.out.println("value inside else:"+String.valueOf(value));
                    			//pasinfo.setPassport_num(String.valueOf(value));
                    			pasinfo.setPassport_num(value);
                    		}
                    		
                    		 
                           //nationality
                    		
                    		 //System.out.println("cell value of 2:"+cell.getColumnIndex());
                             if(cell.getColumnIndex() == 2){
                            	 System.out.println("nationality value inside else:"+value);
                            	 String Countrycode = "";
                            	 String countryname = cell.getStringCellValue();
                            	 pasinfo.setCountry_name(String.valueOf(value));
                            	 if(countryname.isEmpty()){
                            		 Countrycode = "NIL";
                            	 }else{
                            		 CountryInfo country = adminservice.getCountryCodebyName(countryname);
                            		 if(country != null){
                            			 Countrycode = country.getCountry_code();
                            		 }else{
                            			 Countrycode = countryname.substring(0, Math.min(countryname.length(), 3));
                            		 }
                            	 }
                            	// pasinfo.setNationality(Countrycode);
                             }
                         //sur name
                             if(cell.getColumnIndex() == 3){
                            	 System.out.println("Surname in else:"+value);
                            	 pasinfo.setSur_name(String.valueOf(value));
                             }
                        //first name
                             if(cell.getColumnIndex() == 4){
                            	 System.out.println("firstname in else:"+String.valueOf(value));
                            	 pasinfo.setFirst_name(String.valueOf(value));
                             }
                        //middle name
                             if(cell.getColumnIndex() == 5){
                    	
                            	 pasinfo.setMiddle_name(String.valueOf(value));
                             }
                         //gender
                             if(cell.getColumnIndex() == 6){
                    	
                            	 pasinfo.setGender(String.valueOf(value));
                             }
                   
                    
                      //Issued Date
                             if(cell.getColumnIndex() == 7){
                    	
                    	//System.out.println("Value Inside is :"+alldates);
                            	 if(!String.valueOf(value).equals("")){
                            		 DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                            		 Date arrival_date = df.parse(String.valueOf(value));
                            	 }
                    	
                    	
                            	 pasinfo.setPassport_issueddate(alldates);
                             }
                        //Expiry date
                             if(cell.getColumnIndex() == 8){
                    	
                            	 System.out.println("Value Inside is :"+alldates);
                            	 if(!String.valueOf(value).equals("")){
                            		 DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                            		 Date request_date = df.parse(String.valueOf(value));
                            		 //vsinfo.setRequest_date(request_date);
                            	 }
                            	 pasinfo.setPassport_expirydate(alldates);
                             }
                       //DOB
                             if(cell.getColumnIndex() == 9){
                    	
                            	 //System.out.println("Value Inside is :"+alldates);
                            	 if(!String.valueOf(value).equals("")){
                            		 DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                            		 Date issued_date = df.parse(String.valueOf(value));
                            		 //vsinfo.setIssued_date(issued_date);
                            	 }
                            	 pasinfo.setDob(alldates);
                             }
       				
       				
                             pasinfo.setIs_blacklisted(0);
                            // pasinfo.setNationality("IND");
                             passportId = arrivalservice.SavePassportInfo(pasinfo);
                             System.out.println("pass id:"+passportId);
                    	 }
       			
                    	 passengerInfo.setPassport_id(passportId);
       			
       			
                   
                        	
                        }
               
                 //nationality
                    if(cell.getColumnIndex() == 2){
                     	//The value is Nationality
                     	String Countrycode = "";
                     	String countryname = cell.getStringCellValue();
                     	//pasinfo.setCountry_name(String.valueOf(value));
                     	if(countryname.isEmpty()){
                     		 Countrycode = "NIL";
                     	}else{
                     		CountryInfo country = adminservice.getCountryCodebyName(countryname);
                     		if(country != null){
                     			Countrycode = country.getCountry_code();
                     		}else{
                     			Countrycode = countryname.substring(0, Math.min(countryname.length(), 3));
                     		}
                     	}
                     	//pasinfo.setNationality(Countrycode);
                     }
                  //sur name
                     if(cell.getColumnIndex() == 3){
                    	//pasinfo.setSur_name(String.valueOf(value));
                    }
                   //first name
                    if(cell.getColumnIndex() == 4){
                    	
                    	//pasinfo.setFirst_name(String.valueOf(value));
                    }
                  //middle name
                    if(cell.getColumnIndex() == 5){
                    	
                    	//pasinfo.setMiddle_name(String.valueOf(value));
                    }
                 //gender
                    if(cell.getColumnIndex() == 6){
                    	
                    	//pasinfo.setGender(String.valueOf(value));
                    }
                   
                    
                  //Issued Date
                   if(cell.getColumnIndex() == 7){
                    	
                    	//System.out.println("Value Inside is :"+alldates);
                    	if(!String.valueOf(value).equals("")){
                    		DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                        	Date arrival_date = df.parse(String.valueOf(value));
                    	}
                    	
                    	
                    	//pasinfo.setPassport_issueddate(alldates);
                    }
                  //Expiry date
                    if(cell.getColumnIndex() == 8){
                    	
                    	//System.out.println("Value Inside is :"+alldates);
                    	if(!String.valueOf(value).equals("")){
                    		DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                        	Date request_date = df.parse(String.valueOf(value));
                        	//vsinfo.setRequest_date(request_date);
                    	}
                    	//pasinfo.setPassport_expirydate(alldates);
                    }
                  //DOB
                    if(cell.getColumnIndex() == 9){
                    	
                    	//System.out.println("Value Inside is :"+alldates);
                    	if(!String.valueOf(value).equals("")){
                    		DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                        	Date issued_date = df.parse(String.valueOf(value));
                        	//vsinfo.setIssued_date(issued_date);
                    	}
                    	//pasinfo.setDob(alldates);
                    }
                    
                  //Immigration status
                    if(cell.getColumnIndex() == 10){
                                       	
                             System.out.println("Value status is :"+String.valueOf(value));
                                       	
                                       	
                    	if(!value.equals("immigration cleared")){
                    		passengerInfo.setStatus("approved");
                    	}
                    	else if(!value.equals("on hold"))
                    	{
                    		passengerInfo.setStatus("on hold");
                    	}
                    	else if(!value.equals("rejected"))
                    	{
                    		passengerInfo.setStatus("rejected");
                    	}
                    	else
                    	{
                    		passengerInfo.setStatus("in progress");
                    	}
                                       	
                    }
                  //Incomming/Out going
                    	if(cell.getColumnIndex() == 11){
                    	
                    	System.out.println(" Incomming / outgoingValue Inside is :"+String.valueOf(value));
                    	System.out.println("value of value:"+value);
                    		
                    	if(!value.equals("Incoming"))
                    	{
                    		passengerInfo.setType(0);
                    	}
                    	else
                    	{
                    		passengerInfo.setType(1);
                    	}
                    }
                    
                 //flight number
                    if(cell.getColumnIndex() == 12){
                    	
                    	System.out.println(" flight number Value Inside is :"+String.valueOf(value));
                    	System.out.println("value of value:"+value);
                    		
                    	if(!(String.valueOf(value)).equals("")){
                    		System.out.println("inside if:"+String.valueOf(value));
                    		//immigration.getPassenger().setFlight_num("hellooo");
                    		passengerInfo.setFlight_num(String.valueOf(value));
                    	}
                    	else
                    	{
                    		passengerInfo.setFlight_num("");
                    	}
                    	
                    }
                    
                  // Officer Name
                    if(cell.getColumnIndex() == 13){
                    	
                    	System.out.println("Value Inside is :"+String.valueOf(value));
                    	
                    		
                    	if(null != value)
                    	{
                    		passengerInfo.setChecking_officer(value);
                    	}
                    	else
                    	{
                    		passengerInfo.setChecking_officer("");
                    	}
                    	
                    }
                    
                    //Remarks
                    if(cell.getColumnIndex() == 14){
                    	
                    	System.out.println("Value Inside is :"+String.valueOf(value));
                    	
                    		
                    	if(!value.equals(""))
                    	{
                    		passengerInfo.setReason((String.valueOf(value)));
                    	}
                    	else
                    	{
                    		passengerInfo.setReason("");
                    	}
                    	   
                    	DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         				Date date = new Date();
         				passengerInfo.setCreated_date(dateFormat.format(date));
                      //  Long id=(long) 100;
                     	//passengerInfo.setPassport_id(id);
                     	//passengerInfo.setStatus("immigration cleared");
                     	  immigration.setPassenger(passengerInfo);
                           arrivalservice.SavePassengerInfo(passengerInfo);
                      
                    	
                    }
                   
                  
                    //doument upload
                    if(cell.getColumnIndex() == 15){
                    	System.out.println("Value Inside is :"+String.valueOf(value));
                    		
                    	if(!value.equals(""))
                    	{
                    		passengerInfo.setReason((String.valueOf(value)));
                    	}
                    	else
                    	{
                    		passengerInfo.setReason("");
                    	}
                    	  
                    	
                    }
                   
                    
                    
                   
                    }
                }
                
                
            }


		} catch (Exception e) {
			e.printStackTrace();
		}


		return null;
		
		
	}
	
*/
	
	
	@SuppressWarnings({ "unused", "null" })
	@RequestMapping(value="/directExcel", method=RequestMethod.POST)
	public ModelAndView directExcel(Model model, @RequestParam("excelfile") MultipartFile excelfile,RedirectAttributes attributes, HttpServletRequest request){
		//, @RequestParam("entry_type") String entry_type 
		//System.out.println("Visa Type is :"+entry_type);
		 Long user_id = (Long) request.getSession().getAttribute("USERID");
 		Users user = authenticationService.getuser(user_id);
 		Roles role = authenticationService.get_role(user.getRole_id());
 		model.addAttribute("message","Error..");
 		
 		ModelAndView modelview=new ModelAndView("arrival/direct_excel");
 		modelview.addObject("user", user);
 		modelview.addObject("role", role);
 		
		try {
            XSSFWorkbook myWorkBook = new XSSFWorkbook (excelfile.getInputStream());
            XSSFSheet mySheet = myWorkBook.getSheetAt(0);
            Iterator<Row> rowIterator = mySheet.iterator();
            while (rowIterator.hasNext()) {
            	System.out.println("Whilw Loop");
                Row row = rowIterator.next();
                Iterator<Cell> cellIterator = row.cellIterator();
                WrapperObjects immigration=new WrapperObjects();
            	
                PassportInfo pasinfo = new PassportInfo();
            	VisaInfo visa = new VisaInfo();
            	PassengerInfo passengerInfo=new PassengerInfo();
                PassportInfo  pasdetail=new PassportInfo();  
                String type="";
            	Long visaid;
            	String visa_number ="";
            	String status="";
            	inOut inout= new inOut();
                while (cellIterator.hasNext()) {
//                	System.out.println("While Loop CellIterator");
                    Cell cell = cellIterator.next();

                    if(cell.getRowIndex() != 0){
                    	String value="";
                    	Date alldates = null;
                        switch (cell.getCellType()) {
                        case Cell.CELL_TYPE_STRING:
                        	 System.out.print("S --"+cell.getColumnIndex()+"---"+cell.getStringCellValue() + "\n");
                        	value = cell.getStringCellValue();
                        	System.out.println("cell value:"+value);
                            break;
                        case Cell.CELL_TYPE_NUMERIC:
                            if(cell.getColumnIndex() == 7 || cell.getColumnIndex() == 8 || cell.getColumnIndex() == 9 || cell.getColumnIndex()==10){
                            	alldates = cell.getDateCellValue();
                            	System.out.println("all dates in case:"+alldates);
                            }else{
                            	value = String.valueOf(cell.getNumericCellValue());
                            }
                            
                            
                            break;
                        case Cell.CELL_TYPE_BOOLEAN:
                            value = String.valueOf(cell.getBooleanCellValue());
                            break;
                        case Cell.CELL_TYPE_BLANK:
                        	System.out.println("null value:"+value);
                        	value ="";
                        default :
                     
                        }
                        Long passportId;
                        
                        
                        if(cell.getColumnIndex()==14){
                        	   System.out.println("Staus.............inside If condition............");
                        	String status_val=value;
                        	
                        	System.out.println("value of status inside if"+status_val);
                        	if(status_val.equals("immigration cleared")|| status_val.equals("Immigration Cleared")|| status_val.equals("Immigartion cleared")){
                        		status="approved";
                        	}
                        	else if(status_val.equals("on hold")|| status_val.equals("On Hold")|| status_val.equals("On hold"))
                        	{
                        		status="onhold";
                        	}
                        	else if(status_val.equals("rejected")|| status_val.equals("Rejected"))
                        	{
                        		status="rejected";
                        	}
                        	else if(status_val.equals("Override") || status_val.equals("override"))
                        	{
                        		status="override";
                        	}
                        	else
                        	{
                        		status="progress";
                        	}
                        	
                        	
                        }
                        System.out.println("status value outside:"+status);
                        if(cell.getColumnIndex()==15){
                        	type =value;
                        	System.out.println("colum value of 11:incomming/outgoing"+value);
                        }
                        System.out.println("type value outside if"+type);
                       
                        
                        
                        
                 //passport number  
                        if(cell.getColumnIndex() ==0){
                    	 System.out.println("Passport number Inside is :"+String.valueOf(value).trim());
                 
                    	 pasdetail=	arrivalservice.getpassportDetails(value);
                    	 System.out.println("Passport Number: From pasdetail::"+pasdetail);
                    	 
                    	 System.out.println("*************************************************************************");
                    	 if(pasdetail != null){
                    		 System.out.println(" Passport Info is Not Null");
                    		 System.out.println("passport Number is :"+pasdetail.getId());
                    		 passportId = pasdetail.getId();
                    		 passengerInfo.setPassport_id(passportId);
                    	 }
                    	 else
                    	 {
                    		 System.out.println("value inside else:"+String.valueOf(value.replaceAll("[.0]*$", "")));
                 			//pasinfo.setPassport_num(String.valueOf(value));
                 			//if(null==pasdetail){
                 				System.out.println("setting pass number");
                 				pasinfo.setPassport_num(value.replaceAll("[.0]*$", ""));
                 			//}
                    	 }
                        
                        } 
                        
                        //visa number
                        if(cell.getColumnIndex() == 1){
                       	 if(!value.equals("")){
                       		 System.out.println("inside value not null");
                       	 visa=arrivalservice.getVisaByNumber(value);
                       	 }
                       	 if(null != visa){
                       		 if(null !=visa.getId()){
                 					System.out.println(" visa Info is Not Null");
                 					System.out.println("visa id is :"+visa.getId());
                 					visaid = visa.getId();
                 					passengerInfo.setVisa_id(visa.getId());
                 				}
                       	 }
                       	 else
                       	 {
//                         	 if(cell.getColumnIndex() == 8){
//                       	
//                       	System.out.println("Cell 19:: :"+String.valueOf(value));
//                       	if(!value.equals(""))
//                       	{
//                       		passengerInfo.setFlight_name((String.valueOf(value)));
//                       	}
//                       	else
//                       	{
//                       		passengerInfo.setFlight_name("");
//                       	}
//                       	
//                       	
//                       	
//                       	
//                  	 }
                       		 
                       		 System.out.println("inside else visa number is null");
              					passengerInfo.setVisa_id(null);
                       	 }
                       	 
                        }
                    		 
                           //nationality
                    		
                    		 
                    		  if(cell.getColumnIndex() ==2){
                            	 System.out.println("nationality value inside else:"+value);
                            	 String Countrycode = "";
                            	 String countryname = cell.getStringCellValue();
                            	 if(null==pasdetail){
                            	 pasinfo.setCountry_name(String.valueOf(value));
                            	 }
                            	 if(countryname.isEmpty()){
                            		 Countrycode = "NIL";
                            	 }else{
                            		 CountryInfo country = adminservice.getCountryCodebyName(countryname);
                            		 if(country != null){
                            			 Countrycode = country.getCountry_code();
                            			 System.out.println("**************country code*****************"+Countrycode);
                            		 }else{
                            			 System.out.println("&&&&&inside else&&&&&"+Countrycode);
                            			 Countrycode = countryname.substring(0, Math.min(countryname.length(), 3));
                            		 }
                            	 }
                            	 if(null==pasdetail){
                            	 pasinfo.setNationality(Countrycode);
                            	 }
                             }
                         //sur name
                    		 else   if(cell.getColumnIndex() == 3){
                            	 System.out.println("Surname in else:"+value);
                            	 //System.out.println("pass details:"+pasdetail.getId());
                            	 if(null==pasdetail){
                            		 System.out.println("surname inside pass detail  null");
                            	 pasinfo.setSur_name(String.valueOf(value));
                            	 }
                             }
                        //first name
                    		 else  if(cell.getColumnIndex() == 4){
                            	 System.out.println("firstname in else:"+String.valueOf(value));
                            	 if(null==pasdetail){
                            	 pasinfo.setFirst_name(String.valueOf(value));
                            	 }
                             }
                        //middle name
                    		 else   if(cell.getColumnIndex() == 5){
                    			   if(null==pasdetail){
                    				   if(null != String.valueOf(value)){
                    					   pasinfo.setMiddle_name(String.valueOf(value));
                    				   }
                    				   else
                    				   {
                    					   System.out.println("insid else "+value);
                    					   pasinfo.setMiddle_name("");
                    				   }
                            	
                    			   }
                             }
                         //gender
                    		 else if(cell.getColumnIndex() == 6){
                    			  if(null==pasdetail){
                            	 pasinfo.setGender(String.valueOf(value));
                    			  }
                             }
//                    		  DateOfBirth
                    		 else if(cell.getColumnIndex() == 7){
                    			 System.out.println("DateohBirth date:"+value);
                    			 if(null ==pasdetail){
                    			 
                    			/* if(!String.valueOf(value).equals("")){
                    				 System.out.println("Date of issued inside if:"+value);
                            		 DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                            		 Date arrival_date = df.parse(value);
                            		 System.out.println("parsed date:"+arrival_date);
                            	 }*/
                    				 pasinfo.setDob(alldates);
                    		}
                            	
                    		 }
                    		  
//                    		  Issued Date
                    		 else if(cell.getColumnIndex() == 8){
                    			 System.out.println(" issued date (99Gender):"+value);
                    			 if(null ==pasdetail){
                    			 
                    			/* if(!String.valueOf(value).equals("")){
                    				 System.out.println("Date of issued inside if:"+value);
                            		 DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                            		 Date arrival_date = df.parse(value);
                            		 System.out.println("parsed date:"+arrival_date);
                            	 }*/
                    				 pasinfo.setPassport_issueddate(alldates);
                    		}
                            	 
                    		 }
                      
//                    		  Expiry Date
                    		 else if(cell.getColumnIndex() == 9){
                    			 System.out.println("Expiry issued date:"+value);
                    			 if(null ==pasdetail){
                    			 
                    			/* if(!String.valueOf(value).equals("")){
                    				 System.out.println("Date of issued inside if:"+value);
                            		 DateFormat df = new SimpleDateFormat("dd-MMM-yyyy"); 
                            		 Date arrival_date = df.parse(value);
                            		System.out.println("parsed date:"+arrival_date);
                            	 }*/
                    				 pasinfo.setPassport_expirydate(alldates);
                    		}
                            	
                    		 }
                             

                             
                  
                  
                  
                 //flight number
                    if(cell.getColumnIndex() == 12){
                    	
                    	System.out.println(" flight number Value Inside is :"+String.valueOf(value));
                    	System.out.println("value of 12:"+value);
                    		
                    	if(!(String.valueOf(value)).equals("")){
                    		System.out.println("inside if:"+String.valueOf(value));
                    		//immigration.getPassenger().setFlight_num("hellooo");
                    		passengerInfo.setFlight_num(String.valueOf(value));
                    	}
                    	else
                    	{
                    		passengerInfo.setFlight_num("");
                    	}
                    }
                    
                    //	Flight Name
                  	
                 	 if(cell.getColumnIndex() == 13){
                      	
                      	System.out.println("Cell 19:: :"+String.valueOf(value));
                      	if(!value.equals(""))
                      	{
                      		passengerInfo.setFlight_name((String.valueOf(value)));
                      	}
                      	else
                      	{
                      		passengerInfo.setFlight_name("");
                      	}
                      	
                      	
                      	
                      	
                 	 }
                 	 
//                 	 ----start---------------------------------------------------
////                 	Visa type
                 	 
//                 	 if(cell.getColumnIndex() == 8){
//                      	
//                      	System.out.println("Cell 19:: :"+String.valueOf(value));
//                      	if(!value.equals(""))
//                      	{
//                      		passengerInfo.setFlight_name((String.valueOf(value)));
//                      	}
//                      	else
//                      	{
//                      		passengerInfo.setFlight_name("");
//                      	}
//                      	
//                      	
//                      	
//                      	
//                 	 }
////                 	 
//////                 	Classification
////
//
//                 	 if(cell.getColumnIndex() == 9){
//                      	
//                      	System.out.println("Cell 19:: :"+String.valueOf(value));
//                      	if(!value.equals(""))
//                      	{
//                      		passengerInfo.setFlight_name((String.valueOf(value)));
//                      	}
//                      	else
//                      	{
//                      		passengerInfo.setFlight_name("");
//                      	}
//                      	
//                      	
//                      	
//                      	
//                 	 }
//                 	 
////                 	 
//////                 	Visa Category
//
//
//                 	 if(cell.getColumnIndex() == 10){
//                      	
//                      	System.out.println("Cell 19:: :"+String.valueOf(value));
//                      	if(!value.equals(""))
//                      	{
//                      		passengerInfo.setFlight_name((String.valueOf(value)));
//                      	}
//                      	else
//                      	{
//                      		passengerInfo.setFlight_name("");
//                      	}
//                      	
//                      	
//                      	
//                      	
//                 	 }
//                 	 
//
//////                 	Duration
//
//                 	 
//                 	 if(cell.getColumnIndex() == 11){
//                      	
//                      	System.out.println("Cell 19:: :"+String.valueOf(value));
//                      	if(!value.equals(""))
//                      	{
//                      		passengerInfo.setFlight_name((String.valueOf(value)));
//                      	}
//                      	else
//                      	{
//                      		passengerInfo.setFlight_name("");
//                      	}
//                      	
//                      	
//                      	
//                      	
//                 	 }
//                 	 
//////                 	Name of Sponspor
//
//
//                 	 if(cell.getColumnIndex() == 14){
//                      	
//                      	System.out.println("Cell 19:: :"+String.valueOf(value));
//                      	if(!value.equals(""))
//                      	{
//                      		
////                      		visa.set
////                      		passengerInfo.setv
//                      		passengerInfo.setFlight_name((String.valueOf(value)));
//                      	}
//                      	else
//                      	{
//                      		passengerInfo.setFlight_name("");
//                      	}
//                      	
//                      	
//                      	
//                      	
//                 	 }
                 	 
//
////                 	Arrival/Departure Date

//                 	 
//                 	 if(cell.getColumnIndex() == 15){
//                      	
//                      	System.out.println("Cell 19:: :"+String.valueOf(value));
//                      	if(!value.equals(""))
//                      	{
//                      		passengerInfo.setFlight_name((String.valueOf(value)));
//                      	}
//                      	else
//                      	{
//                      		passengerInfo.setFlight_name("");
//                      	}
//                      	
//                      	
//                      	
//                      	
//                 	 }
                 	 

////                 	Arrival/Departure Time

                 	 
                 	 if(cell.getColumnIndex() == 11){
                      	
                      	System.out.println("Cell 19:: :"+String.valueOf(value));
                      	if(!value.equals(""))
                      	{
//                      		passengerInfo.setFlight_name((String.valueOf(value)));
                      	}
//                      	else
//                      	{
//                      		passengerInfo.setFlight_name("");
//                      	}
                      	
                      	
                      	
                      	
                 	 }
                 	 
//                 	----------------------------------------------------------- 
                 	 
                 	 
                 	//Immigration status
                     if(cell.getColumnIndex() == 14){
                                        	
                         System.out.println("Value status is :"+String.valueOf(value));
                     	if(value.contains("immigration cleared")||value.contains("Immigration Cleared") || value.contains("Immigration cleared")){
                     		passengerInfo.setStatus("approved");
                     	}
                     	else if(value.contains("on hold")||value.contains("On hold")|| value.contains("On Hold"))
                     	{
                     		passengerInfo.setStatus("onhold");
                     	}
                     	else if(value.contains("rejected")||value.contains("Rejected"))
                     	{
                     		passengerInfo.setStatus("rejected");
                     	}
                     	else if(value.contains("override")||value.contains("Override"))
                     	{
                     		passengerInfo.setStatus("override");
                     	}
                     	else
                     	{
                     		passengerInfo.setStatus("in progress");
                     	}
                     }
                    
                  // Officer Name
                    if(cell.getColumnIndex() == 15){
                    	
                    	System.out.println("Value Inside 13 is :"+String.valueOf(value));
                    	if(null != value)
                    	{
                    		passengerInfo.setChecking_officer(value);
                    	}
                    	else
                    	{
                    		passengerInfo.setChecking_officer("");
                    	}
                    }
                    
//                	Remarks
                 	
                	 if(cell.getColumnIndex() == 16){
                     	
                     	System.out.println("Cell 15:: :"+String.valueOf(value));
                     	if(!value.equals(""))
                     	{
                     		passengerInfo.setRemark((String.valueOf(value)));
                     	}
                     	else
                     	{
                     		passengerInfo.setRemark("");
                     	}
                	 }
                	 
                	//Incomming/Out going
                 	if(cell.getColumnIndex() == 17){
                 	
                 	System.out.println(" Incomming / outgoingValue Inside is :"+String.valueOf(value));
                 	System.out.println("value of 11:"+value);
                 		
                 	if(value.contains("Incoming")|| value.contains("incoming"))//equals("Incoming")
                 	{
                 		System.out.println("Type value inside if:"+value);
                 		passengerInfo.setType(0);
                 	}
                 	else
                 	{
                 		passengerInfo.setType(1);
                 	}
                 }
                    
                 // Arrival/Departure date
                    if(cell.getColumnIndex() == 10){
                    	
                    	System.out.println("Value Inside 16 is :"+String.valueOf(alldates));
                    	if(null != value)
                    	{
                    		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    		passengerInfo.setCreated_date(dateFormat.format(alldates));
                    		 
                    	}
                    	else
                    	{
                    		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
             				Date date = new Date();
             				passengerInfo.setCreated_date(dateFormat.format(date));
                    	}
                    }
                    
//                    ownCommentJeen****************
                    
//                    if(cell.getColumnIndex() == 16){
//                    	
//                    	System.out.println("Value Inside 14 is :"+String.valueOf(alldates));
//                    	if(null != value)
//                    	{
//                    		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//                    		passengerInfo.setCreated_date(dateFormat.format(alldates));
//                    		 
//                    	}
//                    	else
//                    	{
//                    		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//             				Date date = new Date();
//             				passengerInfo.setCreated_date(dateFormat.format(date));
//                    	}
//                    }
                    
                	
//                    HoldType
                    
//                    if(cell.getColumnIndex() == 17){
//                      	
//                      	System.out.println("Cell 18:: :"+String.valueOf(value));
//                      	if(!value.equals(""))
//                      	{
//                      		passengerInfo.setHoldType((String.valueOf(value)));
//                      	}
//                      	else
//                      	{
//                      		passengerInfo.setReason("");
//                      	}
//                 	 }
                    
                    
                	
                    //	Reason
                     	
                     	 if(cell.getColumnIndex() == 20){
                          	
                          	System.out.println("Cell 18:: :"+String.valueOf(value));
                          	if(!value.equals(""))
                          	{
                          		passengerInfo.setReason((String.valueOf(value)));
                          	}
                          	else
                          	{
                          		passengerInfo.setReason("");
                          	}
//                     	 }
//                     	 
//                     	 
//                     	//cell 19
//                     	
//                        
//                          	 // my comment
//                    
//                 
//                    
//                    
//                    //Visa Category
//                    if(cell.getColumnIndex() == 20 ){
//                    	
//                    	System.out.println("Visa Category Inside 20 is :"+String.valueOf(value));
//                    	if(!value.equals(""))
//                    	{
////                    		passengerInfo.setReason((String.valueOf(value)));
//                    	}
//                    	else
//                    	{
////                    		passengerInfo.setReason("");
//                    	}
                    	
                    	
                    	
                    	//DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         				//Date date = new Date();
         				//passengerInfo.setCreated_date(dateFormat.format(date));
                      //  Long id=(long) 100;
                     	//passengerInfo.setPassport_id(id);
                     	//passengerInfo.setStatus("immigration cleared");
         				        				 
                              				
         				
         				
         				if(null==pasdetail)
         				{
         				passportId = arrivalservice.SavePassportInfo(pasinfo);
                        passengerInfo.setPassport_id(passportId);
         				}
         				System.out.println("saving data");
         				 immigration.setPassenger(passengerInfo);
                         arrivalservice.SavePassengerInfo(passengerInfo);
                        
                       

                         System.out.println("Status value outside  if, iteration:"+status);
          				 System.out.println("Type value outside  if, iterator:"+type);
          				 if(status.equals("approved") && type.contains("Incoming")|| type.contains("incoming")){
                          	System.out.println("Status value inside iterator:"+status);
                          	System.out.println("Type value inside iterator:"+type);
              	            System.out.println("inside status and type, passport id:"+passengerInfo.getPassport_id());
              	            inout.setPassport_id(passengerInfo.getPassport_id());
              	            inout.setIn_passen(1);
              	            inout.setIn_date(new Date());
              	            Long id=arrivalservice.SaveinOutPassengers(inout);
              	        }
          				 
                         
          				  System.out.println("inside  passport id:"+passengerInfo.getPassport_id());
                          System.out.println("inside status :"+passengerInfo.getStatus());
                          System.out.println("inside status :"+passengerInfo.getType());
                         if(status.equals("approved") && type.contains("Outgoing")|| type.contains("outgoing")){
           		        	System.out.println("Passsport id inside outgoing:"+passengerInfo.getPassport_id());
           		        	inOut inOut2 =arrivalservice.getinOutBypassportID(passengerInfo.getPassport_id());
           		        	System.out.println("inout2 value :"+inOut2);
           		        	if(inOut2 ==  null){
           		        		 System.out.println("INSIDE NULL pass id:"+passengerInfo.getPassport_id());

           		        		 inout.setPassport_id(passengerInfo.getPassport_id());
           		                 inout.setIn_passen(1);
           		                 inout.setIn_date(new Date());
           		                 inout.setOut_passen(1);
           		                 inout.setOut_date(new Date());
           		                 inout.setStatus(1);
           		            	 Long iddd = arrivalservice.SaveinOutPassengers(inout);
           		        	}
           		        	else{
           		        		System.out.println("not null inside out"+inOut2.getPassport_id());
           		        		inOut2.setPassport_id(passengerInfo.getPassport_id());
           		        		inOut2.setOut_passen(1);
           		        		inOut2.setOut_date(new Date());
           		        		inOut2.setStatus(1);
           		        		Long idd=arrivalservice.updateinOutPassengers(inOut2);
           		        		System.out.println("Updated id"+idd);
           		        	}
           		           
           		        }
          				 
                    }
                    
                    //passportId = arrivalservice.SavePassportInfo(pasinfo);
                    //passengerInfo.setPassport_id(passportId);
                    }
                }
            }
            model.addAttribute("message","Sucessfully Uploaded..");
		} catch (Exception e) {
			e.printStackTrace();
		}
		//return null;
		
		return modelview;
	}
	

}
