package com.nauru.visa.daoImpl;

import java.awt.Label;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.hql.internal.ast.util.NodeTraverser.VisitationStrategy;
import org.hibernate.mapping.Array;
import org.hibernate.transform.AliasToEntityMapResultTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itextpdf.text.log.SysoCounter;
import com.itextpdf.text.pdf.hyphenation.TernaryTree.Iterator;

import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;

import com.nauru.visa.dao.ReportsDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.ArrivalHelper;
import com.nauru.visa.models.BlacklIstedInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DeportedInfo;
import com.nauru.visa.models.OverStayedInfo;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.TravelBanInfo;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.inOut;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaRenewalService;


public class ReportsDaoImpl implements ReportsDao {
	
	private static final DateFormat df = new SimpleDateFormat("dd-mm-yyyy HH:mm:ss sss");
	
	@Resource(name="sessionFactory")
    protected SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
           this.sessionFactory = sessionFactory;
    }
   
    protected Session getSession(){
           return sessionFactory.openSession();
    }
    
    @Autowired
	public VisaApplicationService visaapplicationservice;
    
    @Autowired
	public VisaRenewalService renewalservice;
    
    @Autowired
    public  AdminService  adminService ;
    
   
    

    
  	 SimpleDateFormat formatter1 = new SimpleDateFormat("dd-MMM-yyyy");

    
	public String prepareIssuanceExcel(List<ApplicantInfo> applicants, String excelPath) {
		// TODO Auto-generated method stub
		Workbook workbook = new HSSFWorkbook();
		Sheet sheet = workbook.createSheet("Visa Issuance");
		int rowCount = 0;
		createIssuanceHeader(sheet);
		for (ApplicantInfo applicant : applicants) {
			Row row = sheet.createRow(++rowCount);
			writeIssuanceBook(applicant, row);
			
		}
		try{
			FileOutputStream outputStream = new FileOutputStream(excelPath);
			try {
				workbook.write(outputStream);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}catch(FileNotFoundException e){
			e.printStackTrace();
			System.out.println();
		}
		
		return excelPath;
	}
	public void createIssuanceHeader(Sheet sheet){
		
		String[] headers = new String[] { "Passport Number",
											"Visa Number", 
											"Nationality",
											"SurName",
											"First Name",
											"Gender",
											"Date Of Birth",
											"Passport Issued Date",
											"Passport Expiry Date",
											"Visa type",
											"Classification",
											"Visa Category",
											"Arrival Date",
											"Duration",
											"Issued Date",
											"Expiry Date",
											"Request Submitted Date",
											"Name of Sponsor",
											"Name of Officer",
											"Remarks",
											"Status",
											"Visa Fee",
											"Processing Fee",
											"Special Fee",
											"Invoice Number",
											"Time Taken"
											};
		CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
	    Font font = sheet.getWorkbook().createFont();
	    font.setBold(true);
	    font.setFontHeightInPoints((short) 10);
	    cellStyle.setFont(font);
	    Row row = sheet.createRow(0);
	    for (int rn=0; rn<headers.length; rn++) {
	    	   Cell cellTitle = row.createCell(rn);
	   	       cellTitle.setCellStyle(cellStyle);
	   	       cellTitle.setCellValue(headers[rn]);
	    	}
	}
	
	public void writeIssuanceBook(ApplicantInfo applicant, Row row){
		       String status="";
		       String st="";
		       double dd;
		       double total;
		       
		        Cell cell = row.createCell(0);
			

		
		//Passport Number
				if(null !=applicant.getPassport_info().getPassport_num()){
					cell.setCellValue(applicant.getPassport_info().getPassport_num());
				}else{
					cell.setCellValue("");
				}
				//Visa Number
				cell = row.createCell(1);
				if(null != applicant.getVisainfo().getVisa_number()){
					cell.setCellValue(applicant.getVisainfo().getVisa_number());
				}else{
					cell.setCellValue("");
				}
				//Nationality
				cell = row.createCell(2);
				if(null !=applicant.getPassport_info().getNationality()){
					cell.setCellValue(applicant.getPassport_info().getCountry_name());
				}else{
					cell.setCellValue("");
				}
				
				//SurName
				cell = row.createCell(3);
				if(null !=applicant.getPassport_info().getSur_name()){
					cell.setCellValue(applicant.getPassport_info().getSur_name());
				}else{
					cell.setCellValue("");
				}
				//First name 
				cell = row.createCell(4);
				if(null !=applicant.getPassport_info().getFirst_name()){
					cell.setCellValue(applicant.getPassport_info().getFirst_name());
				}else{
					cell.setCellValue("");
				}
				
				//Gender
				cell = row.createCell(5);
				if(null !=applicant.getPassport_info().getGender()){
					cell.setCellValue(applicant.getPassport_info().getGender());
				}else{
					cell.setCellValue("");
				}
				//DOB
				cell = row.createCell(6);
				if(null !=applicant.getPassport_info().getDob()){
					cell.setCellValue(formatter1.format(applicant.getPassport_info().getDob()));
				}else{
					cell.setCellValue("");
				}
				
				cell = row.createCell(7);
				if(null !=applicant.getPassport_info().getPassport_issueddate()){
					cell.setCellValue(formatter1.format(applicant.getPassport_info().getPassport_issueddate()));
				}else{
					cell.setCellValue("");
				}
				
				cell = row.createCell(8);
				if(null !=applicant.getPassport_info().getPassport_expirydate()){
					cell.setCellValue(formatter1.format(applicant.getPassport_info().getPassport_expirydate()));
				}else{
					cell.setCellValue("");
				}
				//Visa Type
				cell = row.createCell(9);
				if(null !=applicant.getVisainfo().getVisa_type()){
					cell.setCellValue(applicant.getVisainfo().getVisa_type());
				}else{
					cell.setCellValue("");
				}
				//Classification
				cell = row.createCell(10);
				if(null !=applicant.getVisainfo().getClassification()){
					cell.setCellValue(applicant.getVisainfo().getClassification());
				}else{
					cell.setCellValue("");
				}
				//category
				cell = row.createCell(11);
				if(null!=applicant.getVisainfo().getCategory()){
					String category=visaapplicationservice.getCategorybyName(applicant.getVisainfo().getCategory());
					System.out.println("CATEGORY IN VISA"+category);
				cell.setCellValue(category);
				}else{
					cell.setCellValue("");
				}
				
				cell=row.createCell(12);
				if(applicant.getArrival_date()!=null) {
					cell.setCellValue(formatter1.format(applicant.getArrival_date()));
				}
				else {
					cell.setCellValue("");
				}
				
				//duration
				cell = row.createCell(13);
				if(null!=applicant.getVisainfo().getDuration()){
					String dur="";
					Long duration=applicant.getVisainfo().getDuration();
					Long type=applicant.getVisainfo().getDuration_type();
					System.out.println("DURATION IN VISA"+duration);
					if(duration==1){
						dur=duration+" Month";
					}
					else if(duration==12){
						dur=duration+" Months";
					}
					else if(duration > 12 && type ==0){
						System.out.println("iside > 12 and type 00000000000000000000");
						Long split=duration/12;
						System.out.println("split"+split);
						String string_temp = new Double(split).toString();
						String string_form = string_temp.substring(0,string_temp.indexOf('.'));
						System.out.println("splitted value"+string_form);
							dur=string_form+" Year" ;
					}
					else if(duration > 12 && type ==1){
						System.out.println("inside >12 and type 11111111111111111111");
						dur=duration+" Months";
					}
					else{
						dur=duration+" Months";
					}
					
				cell.setCellValue(dur);
				}else{
					cell.setCellValue("");
				}
				
				
				
				//Visa Issued Date
				cell = row.createCell(14);
				if(null !=applicant.getVisainfo().getIssued_date()){
					String issude_date=formatter1.format(applicant.getVisainfo().getIssued_date());
					System.out.println("CONVERTED DATE"+issude_date);
					Date date=applicant.getVisainfo().getIssued_date();
					String formated=formatter1.format(date);
					System.out.println("FORMATED DATE"+formated);
					System.out.println("SETTING DATE"+formated.toString());
					cell.setCellValue(formated.toString());
					//cell.setCellValue(applicant.getVisainfo().getIssued_date().toString());
				}
				else{
					cell.setCellValue("");
				}
				
				//Visa Expiry Date
				cell=row.createCell(15);
				if(null !=applicant.getVisainfo().getExpiry_date()){
					String expiry_date=formatter1.format(applicant.getVisainfo().getExpiry_date());
					Date date=applicant.getVisainfo().getExpiry_date();
					System.out.println("CONVERTED DATE"+expiry_date);
					String formated=formatter1.format(date);
					cell.setCellValue(formated.toString());
					//cell.setCellValue(applicant.getVisainfo().getExpiry_date().toString());
				}
				else{
					cell.setCellValue("");
				}
				
				//Request submitted Date
				cell=row.createCell(16);
				if(null !=applicant.getCreate_date()){
					String create_date=formatter1.format(applicant.getCreate_date());
					System.out.println("CONVERTED DATE"+create_date);
					Date date=applicant.getCreate_date();
					String formated=formatter1.format(date);
					cell.setCellValue(formated.toString());
					//cell.setCellValue(applicant.getCreate_date().toString());
				}else{
					cell.setCellValue("");
				}
				
				//Sponsor Name
				cell=row.createCell(17);
				if(null !=applicant.getSponsor_name()){
					
					if(applicant.getSponsor_name().equals("Other")){
						cell.setCellValue(applicant.getSponsor_other());
					}
					else{
						cell.setCellValue(applicant.getSponsor_name());
					}
					
				}
				else{
					cell.setCellValue("");
				}
				
				//Officer Name
				cell=row.createCell(18);
				if(null !=applicant.getOfficer_name()){
					cell.setCellValue(applicant.getOfficer_name());
				}else{
					cell.setCellValue("");
				}
				
				//Remarks
				
				cell=row.createCell(19);
				if(null !=applicant.getRemarks()){
					System.out.println("remarks"+applicant.getRemarks());
					cell.setCellValue(applicant.getRemarks());
				}
				else{
					cell.setCellValue("");
				}
				//status
				
				cell=row.createCell(20);
				if(null !=applicant.getStatus()){
					//cell.setCellValue(applicant.getStatus());
					System.out.println("inside status");
					st=applicant.getStatus();
				
					System.out.println(st);
					if(st.equals("issued")){
						System.out.println("inside issued first");
						 status="Issued";
					}
					else if(st.equals("check")){
						System.out.println("inside check");
						status="Check Eligibility";
					}
					else if(st.equals("pending_approval1")){
						status="Pending Initial Approval";
					}
					else if(st.equals("need_dtl_initial")){
						status="Need Further Details";
					}
					else if(st.equals("need_dtl_final" )){
						status="Need Further Details";
					}
					else if(st.equals("geninvoice")){
						status="Generate invoice";
					}
					else if(st.equals("invoiced")){
						status="Invoiced";
					}
					else if(st.equals("cancelled")){
						status="Cancelled";
					}
					else if(st.equals("blacklisted")){
						status="Blacklisted";
					}
					else if(st.equals("pending_approval2")){
						status="Pending Final Approval";
					}
					else if(st.equals("issue_visa")){
						status="Issue visa";
					}
					
					else if(st.equals("cancelled")){
						status="Cancelled";
					}
					else if(st.equals("not_eligible")){
						status="Not Eligible";
					}
					else if(st.equals("Rejected")){
						status="Rejected";
				    }
					
					 cell.setCellValue(status);
				}
				    else{
				    	System.out.println("inside null");
					cell.setCellValue("");
				    }
				
				/*cell=row.createCell(15);
				if(applicant.getVisainfo().getIs_expired()==0){
					cell.setCellValue("Active");
				}else{
					cell.setCellValue("Expired");
				}
				*/
				
				//special fee
				
				//boolean is_special=applicant.getPaymentinfo().isIs_special_fee();
				
				
				
				
				//visa fee
				
				cell=row.createCell(21);
				
				//BigDecimal b=applicant.getPaymentinfo().getTotal_amount();
				if(applicant.getPaymentinfo() != null){
					if(false!=applicant.getPaymentinfo().isIs_special_fee()){
						cell.setCellValue("");
					}
					else
					{
						if("" !=applicant.getPaymentinfo().getTotal_amount().toString() && null !=applicant.getPaymentinfo().getTotal_amount().toString() && 0 !=applicant.getPaymentinfo().getTotal_amount().intValue()){
							double total1= applicant.getPaymentinfo().getTotal_amount().doubleValue();
							System.out.println("visa amount"+total1);
							cell.setCellValue(total1);
						
						}
					}
				
				}else{
					cell.setCellValue("");
				}
				
				//processing fee
				if(applicant.getPaymentinfo() != null){
				cell=row.createCell(22);
				if(false!=applicant.getPaymentinfo().isIs_special_fee()){
					cell.setCellValue("");

				}
				else{
					if(null !=applicant.getPaymentinfo().getProcessing_fee() && "" != applicant.getPaymentinfo().getProcessing_fee().toString() && 0 !=applicant.getPaymentinfo().getProcessing_fee().intValue()){
						double total1= applicant.getPaymentinfo().getProcessing_fee().doubleValue();
						System.out.println("process fee amount"+total1);
						cell.setCellValue(total1);
					}
				}
				
				}else{
					cell.setCellValue("");
				}
				
				//special fee
				if(applicant.getPaymentinfo() != null){
				cell=row.createCell(23);
				if(null !=applicant.getPaymentinfo().getSpecial_fee() && "" != applicant.getPaymentinfo().getSpecial_fee().toString() && 0 !=applicant.getPaymentinfo().getSpecial_fee().intValue()){
					double total1= applicant.getPaymentinfo().getSpecial_fee().doubleValue();
					System.out.println("process fee amount"+total1);
					cell.setCellValue(total1);
				}
				}else{
					cell.setCellValue("");
				}
				
				
				
				//Invoice number
				//System.out.println("inv"+applicant.getPaymentinfo().getInvoice_no());
				cell=row.createCell(24);
				if(applicant.getPaymentinfo() != null){
					System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
					if("" !=applicant.getPaymentinfo().getInvoice_no() && null != applicant.getPaymentinfo().getInvoice_no() ){
						cell.setCellValue(applicant.getPaymentinfo().getInvoice_no());
					}else{
						cell.setCellValue("");
					}
				}else{
					cell.setCellValue("");
				}
			/*	if(null !=applicant.getPaymentinfo().getInvoice_no() && !applicant.getPaymentinfo().getInvoice_no().equals("")){
					cell.setCellValue(applicant.getPaymentinfo().getInvoice_no());
				}else{
					cell.setCellValue("");
				}*/
				
				//Time Taken
				
				cell=row.createCell(25);
				if(null !=applicant.getVisainfo().getIssued_date() && null !=applicant.getCreate_date()){
					    //System.out.println("");
		                long numberOfDays=  Days.daysBetween(
		                        new LocalDate(applicant.getVisainfo().getIssued_date().getTime()), 
		                        new LocalDate(applicant.getCreate_date().getTime())).getDays();
		                Long dayss=Math.abs(numberOfDays);
		                cell.setCellValue(dayss);
						}else
						{
					cell.setCellValue("");
				}
				
				
				
			

		
	}
//RENEWAL EXCEL
	
	public String prepareRenewalExcel(List<RenewalInfo> renewal, String excelPath) {
		// TODO Auto-generated method stub
		
		

		
		System.out.println("INSIDE RENEWAL");
		
		Workbook workbook = new HSSFWorkbook();
		Sheet sheet = workbook.createSheet("Visa Renewal");
		int rowCount = 0;
		createRenewalHeader(sheet);
		for (RenewalInfo renewals : renewal) {
			Row row = sheet.createRow(++rowCount);
			writeRenewalBook(renewals, row);
			
		}
		try{
			FileOutputStream outputStream = new FileOutputStream(excelPath);
			try {
				workbook.write(outputStream);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}catch(FileNotFoundException e){
			e.printStackTrace();
			System.out.println();
		}
		
		return excelPath;
		
		
		
		
	}
	
	
	public void createRenewalHeader(Sheet sheet){
		
		String[] headers = new String[] { "Passport Number",
											"Visa Number", 
											"Nationality",
											"SurName",
											"Middle Name",
											"First Name",
											"Gender",
											"Date Of Birth",
											"Passport Issued Date",
											"Passport Expiry Date",
											"Visa type",
											"Classification",
											"Visa Category",
											
											"Duration",
											"Issued Date",
											"Expiry Date",
											"Request Submitted Date",
											"Name of Sponsor",
											"Name of Officer",
											"Remarks",
											"Status",
											"Visa Fee",
											"Processing Fee",
											"Special Fee",
											"Invoice No",
											"Renewed Date",
											"Time Taken"};
		CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
	    Font font = sheet.getWorkbook().createFont();
	    font.setBold(true);
	    font.setFontHeightInPoints((short) 10);
	    cellStyle.setFont(font);
	    Row row = sheet.createRow(0);
	    for (int rn=0; rn<headers.length; rn++) {
	    	   Cell cellTitle = row.createCell(rn);
	   	       cellTitle.setCellStyle(cellStyle);
	   	       cellTitle.setCellValue(headers[rn]);
	    	}
	}
	
	
	
public void writeRenewalBook(RenewalInfo renewal, Row row){
		Cell cell = row.createCell(0);
		PassportInfo passport = null;
		ApplicantInfo applicant=null;
	    String st="";
		String status="";
		//VisaTypeInfo visatype=null;


		
		if(null !=renewal.getPassport_id()){
			Long passid=renewal.getPassport_id();
			//cell.setCellValue(applicant.getPassport_info().getPassport_num());
			passport= renewalservice.getPassportDetailsbyId(passid);
		}
		
		if(null !=renewal.getApplicant_id()){
			applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			
		}
		
		
		if(null !=renewal.getPassport_id()){
			Long passid=renewal.getPassport_id();
			//cell.setCellValue(applicant.getPassport_info().getPassport_num());
			//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
			cell.setCellValue(passport.getPassport_num());
			
		}else{
			cell.setCellValue("");
		}
		//Visa Number
		cell = row.createCell(1);
		if(null != renewal.getVisainfo().getVisa_number()){
			cell.setCellValue(renewal.getVisainfo().getVisa_number());
		}else{
			cell.setCellValue("");
		}
		//Nationality
		cell = row.createCell(2);
		if(null !=passport.getNationality()){
			cell.setCellValue(passport.getCountry_name());
		}else{
			cell.setCellValue("");
		}
		
		//SurName
		cell = row.createCell(3);
		if(null !=passport.getSur_name()){
			cell.setCellValue(passport.getSur_name());
		}else{
			cell.setCellValue("");
		}
		// middle name
		cell = row.createCell(4);
		if(null !=passport.getMiddle_name()){
			cell.setCellValue(passport.getMiddle_name());
		}else{
			cell.setCellValue("");
		}
		
		//First name 
		cell = row.createCell(5);
		if(null !=passport.getFirst_name()){
			cell.setCellValue(passport.getFirst_name());
		}else{
			cell.setCellValue("");
		}
		cell = row.createCell(6);
		if(null !=passport.getGender()){
			cell.setCellValue(passport.getGender());
		}else{
			cell.setCellValue("");
		}
		
		cell = row.createCell(7);
		if(null !=passport.getDob()){
			cell.setCellValue(formatter1.format(passport.getDob()));
		}else{
			cell.setCellValue("");
		}
		
		cell = row.createCell(8);
		if(null !=passport.getPassport_issueddate()){
			cell.setCellValue(formatter1.format(passport.getPassport_issueddate()));
		}else{
			cell.setCellValue("");
		}
		
		cell = row.createCell(9);
		if(null !=passport.getPassport_expirydate()){
			cell.setCellValue(formatter1.format(passport.getPassport_expirydate()));
		}else{
			cell.setCellValue("");
		}
		
		
		//Visa Type
		cell = row.createCell(10);
		if(null !=renewal.getVisainfo().getVisa_type()){
			cell.setCellValue(renewal.getVisainfo().getVisa_type());
		}else{
			cell.setCellValue("");
		}
		//Classification
		cell = row.createCell(11);
		if(null !=renewal.getVisainfo().getClassification()){
			cell.setCellValue(renewal.getVisainfo().getClassification());
		}else{
			cell.setCellValue("");
		}
		
		//category
		cell = row.createCell(12);
		if(null !=renewal.getVisainfo().getCategory()){
			
			String category=visaapplicationservice.getCategorybyName(renewal.getVisainfo().getCategory());
			System.out.println("CATEGORY IN VISA"+category);
		cell.setCellValue(category);
		}else{
			cell.setCellValue("");
		}
		

		//duration
		cell = row.createCell(13);
		if(null!=renewal.getVisainfo().getDuration()){
			String dur="";
			Long duration=renewal.getVisainfo().getDuration();
			Long type=renewal.getVisainfo().getDuration_type();
			System.out.println("DURATION IN VISA"+duration);
			if(duration==1){
				dur=duration+" Month";
			}
			else if(duration==12){
				dur=duration+" Months";
			}
			else if(duration > 12 && type ==0){
				System.out.println("iside > 12 and type 00000000000000000000");
				Long split=duration/12;
				System.out.println("split"+split);
				String string_temp = new Double(split).toString();
				String string_form = string_temp.substring(0,string_temp.indexOf('.'));
				System.out.println("splitted value"+string_form);
					dur=string_form+" Year" ;
			}
			else if(duration > 12 && type ==1){
				System.out.println("inside >12 and type 11111111111111111111");
				dur=duration+" Months";
			}
			else{
				dur=duration+" Months";
			}
			
		cell.setCellValue(dur);
		}else{
			cell.setCellValue("");
		}
		

		
		
		//Visa Issued Date
		cell = row.createCell(14);
		if(null !=renewal.getVisainfo().getIssued_date()){
             Date date=renewal.getVisainfo().getIssued_date();
             String formatted=formatter1.format(date);
             System.out.println("RENEWAL FORMATTED DATE IS"+formatted.toString());
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//Visa Expiry Date
		cell=row.createCell(15);
		if(null !=renewal.getVisainfo().getExpiry_date()){
			String expiry_date=formatter1.format(renewal.getVisainfo().getExpiry_date());
			Date date=renewal.getVisainfo().getExpiry_date();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//Request submitted Date
		cell=row.createCell(16);
		if(null !=renewal.getCreate_date()){
			String expiry_date=formatter1.format(renewal.getCreate_date());
            Date date=renewal.getCreate_date();
            String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}else{
			cell.setCellValue("");
		}
		
		//Sponsor Name
		cell=row.createCell(17);
		if(null !=renewal.getApplicant_id()){
			
			if(applicant.getSponsor_name().equals("Other")){
				cell.setCellValue(applicant.getSponsor_other());
			}
			else{
				cell.setCellValue(applicant.getSponsor_name());
			}
			
		}
		else{
			cell.setCellValue("");
		}
		
		//Officer Name
		cell=row.createCell(18);
		if(null !=renewal.getOfficer_name()){
			cell.setCellValue(renewal.getOfficer_name());
		}else{
			cell.setCellValue("");
		}
		
		//Remarks
		
		cell=row.createCell(19);
		if(null !=renewal.getRemarks()){
			cell.setCellValue(renewal.getRemarks());
		}
		else{
			cell.setCellValue("");
		}
		
		//status
		cell=row.createCell(20);

		if(null !=renewal.getStatus()){
			//cell.setCellValue(renewal.getStatus());
			st=renewal.getStatus();
			
			System.out.println(st);
			if(st.equals("renewed")){
				System.out.println("inside issued first");
				 status="Renewed";
			}
			else if(st.equals("check_eligibility")){
				System.out.println("inside check");
				status="Check Eligibility";
			}
			else if(st.equals("re_dirapproval1")){
				status="Pending Initial Approval";
			}
			else if(st.equals("need_dtl_initial")){
				status="Need Further Details";
			}
			else if(st.equals("need_dtl_final" )){
				status="Need Further Details";
			}
			else if(st.equals("re_geninvoice")){
				status="Generate invoice";
			}
			else if(st.equals("re_invoiced")){
				status="Invoiced";
			}
			else if(st.equals("cancelled")){
				status="Cancelled";
			}
			else if(st.equals("blacklisted")){
				status="Blacklisted";
			}
			else if(st.equals("re_dirapproval2")){
				status="Pending Final Approval";
			}
			else if(st.equals("re_renew_visa")){
				status="Renew Visa";
			}
			
			else if(st.equals("cancelled")){
				status="Cancelled";
			}
			else if(st.equals("not_eligible")){
				status="Not Eligible";
			}
			else if(st.equals("Rejected")){
				status="Rejected";
		    }
			
			 cell.setCellValue(status);
			
			
			
		}else{
			cell.setCellValue("");
		}
		boolean is_special=false;
		if(renewal.getPaymentinfo()==null) {
			is_special=false;
		}else {
			is_special=true;
		}
		//boolean is_special=renewal.getPaymentinfo().isIs_special_fee();
		
		//visa fee
		
		cell=row.createCell(21);
		
		//BigDecimal b=applicant.getPaymentinfo().getTotal_amount();
		if(renewal.getPaymentinfo() != null){
			if(false!=is_special){
				cell.setCellValue("");

			}
			else{
				if("" !=renewal.getPaymentinfo().getTotal_amount().toString() && null !=renewal.getPaymentinfo().getTotal_amount().toString() && 0 !=renewal.getPaymentinfo().getTotal_amount().intValue()){
					double total= renewal.getPaymentinfo().getTotal_amount().doubleValue();
					System.out.println("visa amount"+total);
					cell.setCellValue(total);
				
				}
			}
		
		}else{
			cell.setCellValue("");
		}
		
		//processing fee
		cell=row.createCell(22);
		if(renewal.getPaymentinfo() != null){
			if(false!=is_special){
				cell.setCellValue("");

			}
			else{
				if(null !=renewal.getPaymentinfo().getProcessing_fee() && "" != renewal.getPaymentinfo().getProcessing_fee().toString() && 0 !=renewal.getPaymentinfo().getProcessing_fee().intValue()){
					double total1= renewal.getPaymentinfo().getProcessing_fee().doubleValue();
					System.out.println("process fee amount"+total1);
					cell.setCellValue(total1);
				}
			}
		
		
		}else{
			cell.setCellValue("");
		}
		
		
		//special fee
		
		
				cell=row.createCell(23);
				if(renewal.getPaymentinfo() != null){
				
				if(null !=renewal.getPaymentinfo().getSpecial_fee() && "" != renewal.getPaymentinfo().getSpecial_fee().toString() && 0 !=renewal.getPaymentinfo().getSpecial_fee().intValue()){
					double total1= renewal.getPaymentinfo().getSpecial_fee().doubleValue();
					System.out.println("process fee amount"+total1);
					cell.setCellValue(total1);
				}
				}else{
					cell.setCellValue("");
				}
		
		
		//Invoice number
		//System.out.println("inv"+applicant.getPaymentinfo().getInvoice_no());
		cell=row.createCell(24);
		if(renewal.getPaymentinfo() != null){
			System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
			if("" !=renewal.getPaymentinfo().getInvoice_no() && null != renewal.getPaymentinfo().getInvoice_no() ){
				cell.setCellValue(renewal.getPaymentinfo().getInvoice_no());
			}else{
				cell.setCellValue("");
			}
		}else{
			cell.setCellValue("");
		}
		
		//renewed date
		
		cell=row.createCell(25);

		if(null !=renewal.getRenewed_date()){
			Date date=renewal.getRenewed_date();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}else{
			cell.setCellValue("");
		}
		
		//Time Taken
		cell=row.createCell(26);

		if(null !=renewal.getVisainfo().getIssued_date() && null !=renewal.getCreate_date()){
		      //  int diffInDays = (int) ((applicant.getVisainfo().getIssued_date().getTime() - applicant.getCreate_date().getTime()) / (1000 * 60 * 60 * 24));
			 long numberOfDays=  Days.daysBetween(
                     new LocalDate(renewal.getVisainfo().getIssued_date().getTime()), 
                     new LocalDate(renewal.getCreate_date().getTime())).getDays();
             Long dayss=Math.abs(numberOfDays);
             cell.setCellValue(dayss);
				}else
				{
			cell.setCellValue("");
		}
	}

	
	
	//REEVIDENCE EXCEL
	
	@Override
	public String prepareReevidenceExcel(List<ReevidenceInfo> rev, String excelPath) {
		// TODO Auto-generated method stub
		System.out.println("INSIDE RENEWAL");
		Workbook workbook = new HSSFWorkbook();
		Sheet sheet = workbook.createSheet("Visa Reevidence");
		int rowCount = 0;
		createReevidenceHeader(sheet);
		for (ReevidenceInfo reevidence : rev) {
			Row row = sheet.createRow(++rowCount);
			writeReevidenceBook(reevidence, row);
			
		}
		try{
			FileOutputStream outputStream = new FileOutputStream(excelPath);
			try {
				workbook.write(outputStream);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}catch(FileNotFoundException e){
			e.printStackTrace();
			System.out.println();
		}
		
		return excelPath;
		
		
	}
	
	
	
public void createReevidenceHeader(Sheet sheet){
		
		String[] headers = new String[] { "Passport Number",
											"Visa Number", 
											"Nationality",
											"SurName",
											"First Name",
											"Gender",
											"Date Of Birth",
											"Passport Issued Date",
											"Passport Expiry Date",
											"Visa type",
											"Classification",
											"Visa Category",
											"Duration",
											"Issued Date",
											"Expiry Date",
											"Request Submitted Date",
											"Name of Sponsor",
											"Name of Officer",
											"Remarks",
											"Status",
											"Visa Fee",
											"Invoice No",
											"Reevidenced date",
											"Time Taken"};
		CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
	    Font font = sheet.getWorkbook().createFont();
	    font.setBold(true);
	    font.setFontHeightInPoints((short) 10);
	    cellStyle.setFont(font);
	    Row row = sheet.createRow(0);
	    for (int rn=0; rn<headers.length; rn++) {
	    	   Cell cellTitle = row.createCell(rn);
	   	       cellTitle.setCellStyle(cellStyle);
	   	       cellTitle.setCellValue(headers[rn]);
	    	}
	}

public void writeReevidenceBook(ReevidenceInfo rev, Row row){
    
    Cell cell = row.createCell(0);
    PassportInfo passport = null;
	ApplicantInfo applicant=null;
	VisaInfo visa=null;
	String st="";
	String status="";
	String formatted;
		
        //old passport details
		if(null !=rev.getRe_passid()){
			Long passid=rev.getRe_passid();
			//cell.setCellValue(applicant.getPassport_info().getPassport_num());
			passport= renewalservice.getPassportDetailsbyId(passid);
		}
		
		
		
		if(null !=rev.getApplicant_id()){
			applicant=visaapplicationservice.getapplicant(rev.getApplicant_id());
			
		}
		
		if(null !=rev.getRe_visaid()){
			visa=visaapplicationservice.visadetails(rev.getRe_visaid());
		}



		if(null !=rev.getPassport_info().getPassport_num()){
			cell.setCellValue(rev.getPassport_info().getPassport_num());
			
		}else{
			cell.setCellValue("");
		}
		//Visa Number
		cell = row.createCell(1);
		if(null != visa.getVisa_number()){
			cell.setCellValue(visa.getVisa_number());
		}else{
			cell.setCellValue("");
		}
		//Nationality
		cell = row.createCell(2);
		if(null !=rev.getPassport_info().getNationality()){
			cell.setCellValue(rev.getPassport_info().getCountry_name());
		}else{
			cell.setCellValue("");
		}
		
		//SurName
		cell = row.createCell(3);
		if(null !=rev.getPassport_info().getSur_name()){
			cell.setCellValue(rev.getPassport_info().getSur_name());
		}else{
			cell.setCellValue("");
		}
		//First name 
		cell = row.createCell(4);
		if(null !=rev.getPassport_info().getFirst_name()){
			cell.setCellValue(rev.getPassport_info().getFirst_name());
		}else{
			cell.setCellValue("");
		}
		
		//First name 
		cell = row.createCell(5);
		if(null !=rev.getPassport_info().getGender()){
			cell.setCellValue(rev.getPassport_info().getGender());
		}else{
			cell.setCellValue("");
		}
		
		cell = row.createCell(6);
		if(null !=rev.getPassport_info().getDob()){
			cell.setCellValue(formatter1.format(rev.getPassport_info().getDob()));
		}else{
			cell.setCellValue("");
		}
		
		cell = row.createCell(7);
		if(null !=rev.getPassport_info().getPassport_issueddate()){
			cell.setCellValue(formatter1.format(rev.getPassport_info().getPassport_issueddate()));
		}else{
			cell.setCellValue("");
		}
		
		cell = row.createCell(8);
		if(null !=rev.getPassport_info().getPassport_expirydate()){
			cell.setCellValue(formatter1.format(rev.getPassport_info().getPassport_expirydate()));
		}else{
			cell.setCellValue("");
		}
		//Visa Type
		cell = row.createCell(9);
		if(null !=visa.getVisa_type()){
			cell.setCellValue(visa.getVisa_type());
		}else{
			cell.setCellValue("");
		}
		//Classification
		cell = row.createCell(10);
		if(null !=visa.getClassification()){
			cell.setCellValue(visa.getClassification());
		}else{
			cell.setCellValue("");
		}
		//category
		cell = row.createCell(11);
		if(null !=visa.getCategory()){
			String category=visaapplicationservice.getCategorybyName(visa.getCategory());
			System.out.println("CATEGORY IN VISA"+category);
		cell.setCellValue(category);
		}
		else{
			cell.setCellValue("");
		}
		
		//duration
		cell = row.createCell(12);
		if(null!=visa.getDuration()){
			String dur="";
			Long duration=visa.getDuration();
			Long type=visa.getDuration_type();
			System.out.println("DURATION IN VISA"+duration);
			if(duration==1){
				dur=duration+" Month";
			}
			else if(duration==12){
				dur=duration+" Months";
			}
			else if(duration > 12 && type ==0){
				System.out.println("iside > 12 and type 00000000000000000000");
				Long split=duration/12;
				System.out.println("split"+split);
				String string_temp = new Double(split).toString();
				String string_form = string_temp.substring(0,string_temp.indexOf('.'));
				System.out.println("splitted value"+string_form);
					dur=string_form+" Year" ;
			}
			else if(duration > 12 && type ==1){
				System.out.println("inside >12 and type 11111111111111111111");
				dur=duration+" Months";
			}
			else{
				dur=duration+" Months";
			}
			
		cell.setCellValue(dur);
		}else{
			cell.setCellValue("");
		}
		
		
		
		//Visa Issued Date
		cell = row.createCell(13);
		if(null !=visa.getIssued_date()){
			Date date=visa.getIssued_date();
			formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//Visa Expiry Date
		cell=row.createCell(14);
		if(null !=visa.getExpiry_date()){
			Date date=visa.getExpiry_date();
			formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//Request submitted Date
		cell=row.createCell(15);
		if(null !=rev.getCreate_date()){
			System.out.println("renewal date"+rev.getReevidence_requestdate().toString());
			Date date=rev.getCreate_date();
			formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}else{
			cell.setCellValue("");
		}
		
		//Sponsor Name
		cell=row.createCell(16);
		if(null !=rev.getApplicant_id()){
			
			if(applicant.getSponsor_name().equals("Other")){
				cell.setCellValue(applicant.getSponsor_other());
			}
			else{
				cell.setCellValue(applicant.getSponsor_name());
			}
			
		}
		else{
			cell.setCellValue("");
		}
		
		//Officer Name
		cell=row.createCell(17);
		if(null !=rev.getOfficer_name()){
			cell.setCellValue(rev.getOfficer_name());
		}else{
			cell.setCellValue("");
		}
		
		//Remarks
		
		cell=row.createCell(18);
		if(null !=rev.getRemarks()){
			cell.setCellValue(rev.getRemarks());
		}
		else{
			cell.setCellValue("");
		}
		
		//status
		
		cell=row.createCell(19);
		if(null !=rev.getStatus()){
			
            st=rev.getStatus();
			
			System.out.println(st);
			if(st.equals("renewed")){
				System.out.println("inside issued first");
				 status="Renewed";
			}
			else if(st.equals("check")){
				System.out.println("inside check");
				status="Check Eligibility";
			}
			else if(st.equals("pending_approval1")){
				status="Pending Initial Approval";
			}
			else if(st.equals("need_dtl_initial")){
				status="Need Further Details";
			}
			else if(st.equals("need_dtl_final" )){
				status="Need Further Details";
			}
			else if(st.equals("geninvoice")){
				status="Generate invoice";
			}
			else if(st.equals("invoiced")){
				status="Invoiced";
			}
			else if(st.equals("cancelled")){
				status="Cancelled";
			}
			else if(st.equals("blacklisted")){
				status="Blacklisted";
			}
			else if(st.equals("re_dirapproval2")){
				status="Pending Final Approval";
			}
			else if(st.equals("reevidence")){
				status="Issue Re-evidence";
			}
			
			else if(st.equals("cancelled")){
				status="Cancelled";
			}
			else if(st.equals("not_eligible")){
				status="Not Eligible";
			}
			else if(st.equals("Rejected")){
				status="Rejected";
		    }
			else if(st.equals("reevidenced")){
				status="Re-evidenced";
			}
			else if(st.equals("reevidence_check_eligibility")){
				status="Check Eligibility";
			}
			else if(st.equals("rev_need_dtl")){
				status="Need Further Details";
			}
			
			 cell.setCellValue(status);
			
		}else{
			cell.setCellValue("");
		}
		
		
	cell=row.createCell(20);
		
		//BigDecimal b=applicant.getPaymentinfo().getTotal_amount();
		if(rev.getPaymentinfo() != null){
		if("" !=rev.getPaymentinfo().getTotal_amount().toString() && null !=rev.getPaymentinfo().getTotal_amount().toString() && 0 !=rev.getPaymentinfo().getTotal_amount().intValue()){
			double total= rev.getPaymentinfo().getTotal_amount().doubleValue();
			System.out.println("visa amount"+total);
			cell.setCellValue(total);
		
		}
		}else{
			cell.setCellValue("");
		}
		
		//processing fee
		/*cell=row.createCell(17);
		if(rev.getPaymentinfo() != null){
		
		if(null !=rev.getPaymentinfo().getProcessing_fee() && "" != rev.getPaymentinfo().getProcessing_fee().toString() && 0 !=rev.getPaymentinfo().getProcessing_fee().intValue()){
			double total1= rev.getPaymentinfo().getProcessing_fee().doubleValue();
			System.out.println("process fee amount"+total1);
			cell.setCellValue(total1);
		}
		}else{
			cell.setCellValue("");
		}*/
		
		//Invoice number
		//System.out.println("inv"+applicant.getPaymentinfo().getInvoice_no());
		cell=row.createCell(21);
		if(rev.getPaymentinfo() != null){
			//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
			if("" !=rev.getPaymentinfo().getInvoice_no() && null != rev.getPaymentinfo().getInvoice_no() ){
				cell.setCellValue(rev.getPaymentinfo().getInvoice_no());
			}else{
				cell.setCellValue("");
			}
		}else{
			cell.setCellValue("");
		}
		
		
		//reevidenced date
		cell=row.createCell(22);
		if(null !=rev.getReevidenced_date()){
			Date date=rev.getReevidenced_date();
			formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}else{
			cell.setCellValue("");
		}
		
		//Time Taken
		cell=row.createCell(23);
		if(null !=rev.getReevidenced_date() && null !=rev.getCreate_date()){
		      //  int diffInDays = (int) ((applicant.getVisainfo().getIssued_date().getTime() - applicant.getCreate_date().getTime()) / (1000 * 60 * 60 * 24));
			 long numberOfDays=  Days.daysBetween(
                     new LocalDate(rev.getReevidenced_date().getTime()), 
                     new LocalDate(rev.getCreate_date().getTime())).getDays();
             Long dayss=Math.abs(numberOfDays);
             cell.setCellValue(dayss);
				}else
				{
			cell.setCellValue("");
		}
	
}
	

@Override
public ApplicantInfo getApplicantInfo(Date from, Date to) {
	// TODO Auto-generated method stub
	
	Session session = sessionFactory.getCurrentSession();
	
	return null;
}

@Override
public List<RenewalInfo> getRenewalInfos() {
	// TODO Auto-generated method stub
	return (List<RenewalInfo>) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class).addOrder(Order.desc("id")).list();
}

@Override
public List<ReevidenceInfo> getReevidenceInfos() {
	// TODO Auto-generated method stub
	return (List<ReevidenceInfo>) sessionFactory.getCurrentSession().createCriteria(ReevidenceInfo.class).addOrder(Order.desc("id")).list();
}


//BLACKLISTED EXCEL
@Override
public String prepareBlacklistedExcel(List<BlacklIstedInfo> black, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE RENEWAL");
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Blacklisted");
	int rowCount = 0;
	createBlacklistedHeader(sheet);
	for (BlacklIstedInfo blackinfo : black) {
		Row row = sheet.createRow(++rowCount);
		writeBlacklistedBook(blackinfo, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	}


//WRITE BLACKLISTED HEADER

public void createBlacklistedHeader(Sheet sheet){
	
	String[] headers = new String[] { "Passport Number",
										"Nationality",
										"SurName",
										"First Name",
										"Middle Name",
										"Gender",
										"Date Of Birth",
										"Blacklisted Date",
										"Reason",
										"Status",
										"Removel Date",
										"removal Reason"
										};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
    Font font = sheet.getWorkbook().createFont();
    font.setBold(true);
    font.setFontHeightInPoints((short) 10);
    cellStyle.setFont(font);
    Row row = sheet.createRow(0);
    for (int rn=0; rn<headers.length; rn++) {
    	   Cell cellTitle = row.createCell(rn);
   	       cellTitle.setCellStyle(cellStyle);
   	       cellTitle.setCellValue(headers[rn]);
    	}
}

//WRITE BLACKLISTED BOOK

public void writeBlacklistedBook(BlacklIstedInfo rev, Row row){

Cell cell = row.createCell(0);

   //passport num
	if(null !=rev.getPassport_num()){
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
		cell.setCellValue(rev.getPassport_num());
		
	}else{
		cell.setCellValue("");
	}
	//Nationality
	cell = row.createCell(1);
	if(null !=rev.getNationality()){
		cell.setCellValue(rev.getNationality());
	}else{
		cell.setCellValue("");
	}

	
	//SurName
	cell = row.createCell(2);
	if(null !=rev.getSurname()){
		cell.setCellValue(rev.getSurname());
	}else{
		cell.setCellValue("");
	}
	//First name 
	cell = row.createCell(3);
	if(null !=rev.getFirstName()){
		cell.setCellValue(rev.getFirstName());
	}else{
		cell.setCellValue("");
	}
	//Middle Name
	cell = row.createCell(4);
	if(null !=rev.getMiddleName()){
		cell.setCellValue(rev.getMiddleName());
	}else{
		cell.setCellValue("");
	}

	//GENder
		cell = row.createCell(5);
		if(null !=rev.getGender()){
			if(rev.getGender()!=null)
			cell.setCellValue(rev.getGender());
		}else{
			cell.setCellValue("");
		}
	
		//DOB
		cell = row.createCell(6);
		if(null !=rev.getDob()){
			
			Date date=rev.getDob();
	        String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
			
		}else{
			cell.setCellValue("");
		}
		
	//Blacklisted Date
	cell = row.createCell(7);
	if(null !=rev.getBlacklisted_date()){
		Date date=rev.getBlacklisted_date();
        String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	//Reason
	cell = row.createCell(8);
	if(null !=rev.getBlacklisted_reason()){
	cell.setCellValue(rev.getBlacklisted_reason());
	}
	else{
		cell.setCellValue("");
	}
	//Status
	cell = row.createCell(9);
	if(0 ==rev.getStatus()){
		cell.setCellValue("Blacklisted");
	}
	else if(1==rev.getStatus()){
		cell.setCellValue("Active");
	}else{
		cell.setCellValue("");
	}
	
	// removel date
	cell = row.createCell(10);
	if(null !=rev.getRemoval_date()){
		Date date=rev.getRemoval_date();
        String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	
	//removel Reason
		cell = row.createCell(11);
		if(null !=rev.getRemoval_reason()){
		cell.setCellValue(rev.getBlacklisted_reason());
		}else{
			cell.setCellValue("");
		}
	
	

}
//DEPORTED
@Override
public String prepareDeportedExcel(List<DeportedInfo> deport, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE Deportation prepareexcel");
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Deported");
	int rowCount = 0;
	createDeportedHeader(sheet);
	for (DeportedInfo deportinfo : deport) {
		Row row = sheet.createRow(++rowCount);
		writeDeportedtedBook(deportinfo, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	}



//WRITE DEPORTATION HEADER

public void createDeportedHeader(Sheet sheet){
 
	
	String[] headers = new String[] { "Passport Number",
										"Nationality",
										"SurName",
										"First Name",
										"Middle Name",
										"Gender",
										"Date Of Birth",
										"Deportation Letter Issued Date ",
										"Deportation Date",
										"Remarks",
										"Reason",
										"Status",
										"Removal Date",
										"Removal Reason"
										};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
  Font font = sheet.getWorkbook().createFont();
  font.setBold(true);
  font.setFontHeightInPoints((short) 10);
  cellStyle.setFont(font);
  Row row = sheet.createRow(0);
  for (int rn=0; rn<headers.length; rn++) {
  	   Cell cellTitle = row.createCell(rn);
 	       cellTitle.setCellStyle(cellStyle);
 	       cellTitle.setCellValue(headers[rn]);
  	}
}

//WRITE BLACKLISTED BOOK

public void writeDeportedtedBook(DeportedInfo rev, Row row){

Cell cell = row.createCell(0);

 //passport num
	if(null !=rev.getPassport_num()){
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
		cell.setCellValue(rev.getPassport_num());
		
	}else{
		cell.setCellValue("");
	}
	//Nationality
	cell = row.createCell(1);
	if(null !=rev.getNationality()){
		cell.setCellValue(rev.getNationality());
	}else{
		cell.setCellValue("");
	}

	
	//SurName
	cell = row.createCell(2);
	if(null !=rev.getSurname()){
		cell.setCellValue(rev.getSurname());
	}else{
		cell.setCellValue("");
	}
	//First name 
	cell = row.createCell(3);
	if(null !=rev.getFirstName()){
		cell.setCellValue(rev.getFirstName());
	}else{
		cell.setCellValue("");
	}
	//Middle Name
	cell = row.createCell(4);
	if(null !=rev.getMiddleName()){
		cell.setCellValue(rev.getMiddleName());
	}else{
		cell.setCellValue("");
	}
	PassportInfo pass=null;
	
PassportInfo pa= adminService.getPassportbyNum(rev.getPassport_num());
		pass=pa;
	
	//Gender
	if(pass!=null) {
		
	
	cell = row.createCell(5);
	if(null !=pass.getGender()){
		cell.setCellValue(pass.getGender());
	}else{
		cell.setCellValue("");
	}
	
	//DOB
	cell = row.createCell(6);
	if(null !=pass.getDob()){
		Date date=pass.getDob();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	}
	//Deportaion letter issued Date
	cell = row.createCell(7);
	if(null !=rev.getDeportletter_issueddate()){
		Date date=rev.getDeportletter_issueddate();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	//Deportaion Date
	cell = row.createCell(8);
	if(null !=rev.getDeportation_date()){
		Date date=rev.getDeportation_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	//Remarks
	cell = row.createCell(9);
	if(null !=rev.getRemarks()){
	    cell.setCellValue(rev.getRemarks());
	}
	else{
			cell.setCellValue("");
	}
	//Reason
	cell = row.createCell(10);
	if(null !=rev.getDeported_reason()){
	cell.setCellValue(rev.getDeported_reason());
	}
	else{
		cell.setCellValue("");
	}
	//Status
	cell = row.createCell(11);
	if(0 ==rev.getStatus()){
		cell.setCellValue("Deported");
	}
	else if(1==rev.getStatus()){
		cell.setCellValue("Active");
	}else{
		cell.setCellValue("");
	}
	// removel date
	cell = row.createCell(12);
	if(null !=rev.getRemoval_date()){
		Date date=rev.getRemoval_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	// removel reson
	cell = row.createCell(13);
	if(null !=rev.getRemoval_reason()){
	cell.setCellValue(rev.getRemoval_reason());
	}
	else{
		cell.setCellValue("");
	}
	

}

@Override
public String prepareTravelBanedExcel(List<TravelBanInfo> travel, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE Travelban prepareexcel");
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("TravelBaned");
	int rowCount = 0;
	createTravelBanedHeader(sheet);
	for (TravelBanInfo  travelbaninfo : travel) {
		Row row = sheet.createRow(++rowCount);
		writeDeportedtedBook(travelbaninfo, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	}


//WRITE TRAVELBAN HEADER

public void createTravelBanedHeader(Sheet sheet){

	

	String[] headers = new String[] { "Passport Number",
										"Nationality",
										"SurName",
										"First Name",
										"Middle Name",
										"Gender",
										"Date Of Birth",
										"Request received Date ",
										"TravelBaned Date",
										"Remarks",
										"Reason",
										"Status",
										};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
Font font = sheet.getWorkbook().createFont();
font.setBold(true);
font.setFontHeightInPoints((short) 10);
cellStyle.setFont(font);
Row row = sheet.createRow(0);
for (int rn=0; rn<headers.length; rn++) {
	   Cell cellTitle = row.createCell(rn);
	       cellTitle.setCellStyle(cellStyle);
	       cellTitle.setCellValue(headers[rn]);
	}
}

//WRITE BLACKLISTED BOOK

public void writeDeportedtedBook(TravelBanInfo rev, Row row){

Cell cell = row.createCell(0);

//passport num
	if(null !=rev.getPassport_num()){
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
		cell.setCellValue(rev.getPassport_num());
		
	}else{
		cell.setCellValue("");
	}
	//Nationality
	cell = row.createCell(1);
	if(null !=rev.getNationality()){
		cell.setCellValue(rev.getNationality());
	}else{
		cell.setCellValue("");
	}

	
	//SurName
	cell = row.createCell(2);
	if(null !=rev.getSurname()){
		cell.setCellValue(rev.getSurname());
	}else{
		cell.setCellValue("");
	}
	//First name 
	cell = row.createCell(3);
	if(null !=rev.getFirstName()){
		cell.setCellValue(rev.getFirstName());
	}else{
		cell.setCellValue("");
	}
	//Middle Name
	cell = row.createCell(4);
	if(null !=rev.getMiddleName()){
		cell.setCellValue(rev.getMiddleName());
	}else{
		cell.setCellValue("");
	}
	PassportInfo pa= adminService.getPassportbyNum(rev.getPassport_num());
	if(pa!=null) {
		
	
	cell = row.createCell(5);
	if(null !=pa.getGender()){
		cell.setCellValue(pa.getGender());
	}else{
		cell.setCellValue("");
	}
	
	cell = row.createCell(6);
	if(null !=pa.getDob()){
		Date date=pa.getDob();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	}
	//Travelban Requested Date
	cell = row.createCell(7);
	if(null !=rev.getBanrequested_date()){
		Date date=rev.getBanrequested_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	//Travelbaned Date
	cell = row.createCell(8);
	if(null !=rev.getBanned_date()){
		Date date=rev.getBanned_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	//Remarks
	cell = row.createCell(9);
	if(null !=rev.getRemarks()){
	    cell.setCellValue(rev.getRemarks());
	}
	else{
			cell.setCellValue("");
	}
	//Reason
	cell = row.createCell(10);
	if(null !=rev.getBanned_reason()){
	cell.setCellValue(rev.getBanned_reason());
	}
	else{
		cell.setCellValue("");
	}
	//Status
	cell = row.createCell(11);
	if(0 ==rev.getStatus()){
		cell.setCellValue("TravelBaned");
	}
	else if(1==rev.getStatus()){
		cell.setCellValue("Active");
	}else{
		cell.setCellValue("");
	}
	
	

}

//PREPARE CANCEL EXCEL 
@Override
public String prepareCancelledExcel(List<CancelInfo> cancel, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE CANCEL PREPARE EXCEL");
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Visa Cancelled");
	int rowCount = 0;
	createCancelledHeader(sheet);
	for (CancelInfo cancelinfo : cancel) {
		Row row = sheet.createRow(++rowCount);
		writeCancelBook(cancelinfo, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	
	
}
//CANCEL HEADER
public void createCancelledHeader(Sheet sheet){
	
	
	String[] headers = new String[] { "Passport Number",
										"Visa Number", 
										"Nationality",
										"SurName",
										"First Name",
										"Middle Name",
										"Gender",
										"Date Of Birth",
										"Visa type",
										"Classification",
										"Visa Category",
										"Duration",
										"Issued Date",
										"Expiry Date",
										"Request Submitted Date",
										"Name of Sponsor",
										"Visa Cancelled Date",
										"Remarks",
										"Status",
										};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
    Font font = sheet.getWorkbook().createFont();
    font.setBold(true);
    font.setFontHeightInPoints((short) 10);
    cellStyle.setFont(font);
    Row row = sheet.createRow(0);
    for (int rn=0; rn<headers.length; rn++) {
    	   Cell cellTitle = row.createCell(rn);
   	       cellTitle.setCellStyle(cellStyle);
   	       cellTitle.setCellValue(headers[rn]);
    	}
}


//WRITE CANCEL BOOK
public void writeCancelBook(CancelInfo rev, Row row){

Cell cell = row.createCell(0);
PassportInfo passport = null;
ApplicantInfo applicant=null;
VisaInfo visa=null;
String st="";
String status="";

	
  
	
	if(null !=rev.getApplicant_id()){
		applicant=visaapplicationservice.getapplicant(rev.getApplicant_id());
		
	}
	
	if(null !=rev.getPassport_id()){
		passport=renewalservice.getPassportDetailsbyId(rev.getPassport_id());
	}

	if(null !=rev.getVisa_id()){
		visa=visaapplicationservice.visadetails(rev.getVisa_id());
	}

	if(null !=passport.getPassport_num()){
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
		cell.setCellValue(passport.getPassport_num());
		
	}else{
		cell.setCellValue("");
	}
	//Visa Number
	cell = row.createCell(1);
	if(null != visa.getVisa_number()){
		cell.setCellValue(visa.getVisa_number());
	}else{
		cell.setCellValue("");
	}
	//Nationality
	cell = row.createCell(2);
	if(null !=passport.getCountry_name()){
		cell.setCellValue(passport.getCountry_name());
	}else{
		cell.setCellValue("");
	}
	
	//SurName
	cell = row.createCell(3);
	if(null !=passport.getSur_name()){
		cell.setCellValue(passport.getSur_name());
	}else{
		cell.setCellValue("");
	}
	//First name 
	cell = row.createCell(4);
	if(null !=passport.getFirst_name()){
		cell.setCellValue(passport.getFirst_name());
	}else{
		cell.setCellValue("");
	}
	//Middle name 
	cell = row.createCell(5);
	if(null !=passport.getMiddle_name()){
		cell.setCellValue(passport.getMiddle_name());
	}else{
		cell.setCellValue("");
	}
	
	//Gender
	cell = row.createCell(6);
	if(null !=passport.getGender()){
		cell.setCellValue(passport.getGender());
	}else{
		cell.setCellValue("");
	}
	
	cell=row.createCell(7);
	if(null !=passport.getDob()){
		Date date=passport.getDob();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}
	else{
		cell.setCellValue("");
	}
	//Visa Type
	cell = row.createCell(8);
	if(null !=visa.getVisa_type()){
		cell.setCellValue(visa.getVisa_type());
	}else{
		cell.setCellValue("");
	}
	//Classification
	cell = row.createCell(9);
	if(null !=visa.getClassification()){
		cell.setCellValue(visa.getClassification());
	}else{
		cell.setCellValue("");
	}
	
	
	//category
	cell = row.createCell(10);
	if(null !=visa.getCategory()){
		String category=visaapplicationservice.getCategorybyName(visa.getCategory());
		System.out.println("CATEGORY IN VISA"+category);
	cell.setCellValue(category);
	}
	else{
		cell.setCellValue("");
	}
	
	//duration
	cell = row.createCell(11);
	if(null!=visa.getDuration()){
		String dur="";
		Long duration=visa.getDuration();
		Long type=visa.getDuration_type();
		System.out.println("DURATION IN VISA"+duration);
		if(duration==1){
			dur=duration+" Month";
		}
		else if(duration==12){
			dur=duration+" Months";
		}
		else if(duration > 12 && type ==0){
			System.out.println("iside > 12 and type 00000000000000000000");
			Long split=duration/12;
			System.out.println("split"+split);
			String string_temp = new Double(split).toString();
			String string_form = string_temp.substring(0,string_temp.indexOf('.'));
			System.out.println("splitted value"+string_form);
				dur=string_form+" Year" ;
		}
		else if(duration > 12 && type ==1){
			System.out.println("inside >12 and type 11111111111111111111");
			dur=duration+" Months";
		}
		else{
			dur=duration+" Months";
		}
		
	cell.setCellValue(dur);
	}else{
		cell.setCellValue("");
	}
	
	
	//Visa Issued Date
	cell = row.createCell(12);
	if(null !=visa.getIssued_date()){
		Date date=visa.getIssued_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}
	else{
		cell.setCellValue("");
	}
	
	//Visa Expiry Date
	cell=row.createCell(13);
	if(null !=visa.getExpiry_date()){
		Date date=visa.getExpiry_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}
	else{
		cell.setCellValue("");
	}
	
	//Request submitted Date
	cell=row.createCell(14);
	if(null !=rev.getCancel_requestdate()){
		System.out.println("cancel request dateeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee"+rev.getCancel_requestdate().toString());
		Date date=rev.getCancel_requestdate();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	
	//Sponsor Name
	cell=row.createCell(15);
	if(null !=rev.getApplicant_id()){
		
		if(applicant.getSponsor_name().equals("Other")){
			cell.setCellValue(applicant.getSponsor_other());
		}
		else{
			cell.setCellValue(applicant.getSponsor_name());
		}
		
	}
	else{
		cell.setCellValue("");
	}
	
	//Cancelled date
	cell=row.createCell(16);
	if(null !=rev.getCancelled_date()){
		Date date=rev.getCancelled_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}else{
		cell.setCellValue("");
	}
	
	//Remarks
	
	cell=row.createCell(17);
	if(null !=rev.getRemarks()){
		cell.setCellValue(rev.getRemarks());
	}
	else{
		cell.setCellValue("");
	}
	
	//status
	
	cell=row.createCell(18);
	if(null !=rev.getStatus()){
		
        st=rev.getStatus();
		
		System.out.println(st);
		if(st.equals("pending_approval")){
			System.out.println("inside issued first");
			 status="Pending Approval";
		}
		else if(st.equals("Rejected")){
			System.out.println("inside check");
			status="Rejected";
		}
		else if(st.equals("cancelled")){
			status="Visa Cancelled";
		}
		else if(st.equals("need_dtl")){
			status="Need Further Details";
		}
		
		 cell.setCellValue(status);
		
	}else{
		cell.setCellValue("");
	}
	

}

@Override
public List<CancelInfo> getCancelInfos() {
	// TODO Auto-generated method stub
	return (List<CancelInfo>) sessionFactory.getCurrentSession().createCriteria(CancelInfo.class).addOrder(Order.desc("id")).list();
}

@Override
public List<ApplicantInfo> getApplicantInfosByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
	//return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class).add(Restrictions.between("issued_date", d1, d2)).addOrder(Order.desc("id")).list();
	
	Session session=sessionFactory.getCurrentSession();
	/*Criteria criteria = session.createCriteria(ApplicantInfo.class);
	criteria.setFetchMode("VisaInfo", FetchMode.JOIN).add(Restrictions.between("issued_date", d1, d2));
			*/
	System.out.println("DATE1:::"+d1);
	System.out.println("DATE2:::"+d2);

	String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	//String dateTime = sdf.format(argDate) + " " + argTime;
	
	//DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	/*SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
	String date1=formatter2.format(d1)+ " " + argTime1;
    String date2=formatter2.format(d2)+ " " + argTime2;
    System.out.println("DATE!::"+date1+"  DATE@::"+date2);*/
    
   
    Date dd1=d2;
    Date newDate = new Date(dd1.getTime() + TimeUnit.HOURS.toMillis(23) + TimeUnit.MINUTES.toMillis(59)+TimeUnit.SECONDS.toMillis(59)); // Adds 2 hours

    System.out.println("new value of d2:::"+newDate);

    
	Criteria criteria=session.createCriteria(ApplicantInfo.class)
			// .add(Restrictions.between("create_date", d1, newDate))
            .createCriteria("visainfo")
            .add(Restrictions.between("issued_date", d1, newDate));
	
	List list = criteria.list();
	return list;			
}

@Override
public List<RenewalInfo> getRenewalInfosByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
	Session session=sessionFactory.getCurrentSession();
	
Criteria criteria=session.createCriteria(RenewalInfo.class)
        .createCriteria("visainfo")
        .add(Restrictions.between("issued_date", d1, d2));

List list = criteria.list();
return list;	
}

@Override
public List<CancelInfo> getCanelInfosByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
	Session session=sessionFactory.getCurrentSession();
	
	Criteria criteria=session.createCriteria(CancelInfo.class)
	        .add(Restrictions.between("cancelled_date", d1, d2));

	List list = criteria.list();
	return list;	
}

@Override
public List<ReevidenceInfo> getReevidenceInfosByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
Session session=sessionFactory.getCurrentSession();
	
	Criteria criteria=session.createCriteria(ReevidenceInfo.class)
	        .add(Restrictions.between("reevidenced_date", d1, d2));

	List list = criteria.list();
	return list;	
}

@Override
public List<BlacklIstedInfo> getBlacklistedInfosByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
Session session=sessionFactory.getCurrentSession();
	
	Criteria criteria=session.createCriteria(BlacklIstedInfo.class)
	        .add(Restrictions.between("blacklisted_date", d1, d2));

	List list = criteria.list();
	return list;	
}

@Override
public List<DeportedInfo> getDeportedInfosByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
Session session=sessionFactory.getCurrentSession();
	
	Criteria criteria=session.createCriteria(DeportedInfo.class)
	        .add(Restrictions.between("deportation_date", d1, d2));

	List list = criteria.list();
	return list;	
}

@Override
public List<TravelBanInfo> getTravelbanInfosByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
Session session=sessionFactory.getCurrentSession();
	
	Criteria criteria=session.createCriteria(TravelBanInfo.class)
	        .add(Restrictions.between("banned_date", d1, d2));

	List list = criteria.list();
	return list;	}

@SuppressWarnings("unchecked")
@Override
public List<ApplicantInfo> listbydate_visa_payment(Date d1, Date d2) {
	// TODO Auto-generated method stub
Session session=sessionFactory.getCurrentSession();

 //   java.util.Date utilDate1 = d2;
 //   java.sql.Date sqlDate1 = new java.sql.Date(utilDate.getTime());

   // java.util.Date utilDate1 = d2;
    //java.sql.Date sqlDate1 = new java.sql.Date(utilDate.getTime());

 //   System.out.println("DATE CONVERTED"+sqlDate);


    String status="issued";
  
    
    return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class)
    		.addOrder(Order.desc("id"))
    		.add(Restrictions.eq("status", status))
    		.createCriteria("visainfo")
			.add(Restrictions.between("issued_date", d1, d2)).list();
}

@Override
public List<ApplicantInfo> getOverallNewApplicationByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub


	Session session=sessionFactory.getCurrentSession();
	/*Criteria criteria = session.createCriteria(ApplicantInfo.class);
	criteria.setFetchMode("VisaInfo", FetchMode.JOIN).add(Restrictions.between("issued_date", d1, d2));
			*/
	System.out.println("DATE1:::"+d1);
	System.out.println("DATE2:::"+d2);

	String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	//String dateTime = sdf.format(argDate) + " " + argTime;
	
	//DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	/*SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
	String date1=formatter2.format(d1)+ " " + argTime1;
    String date2=formatter2.format(d2)+ " " + argTime2;
    System.out.println("DATE!::"+date1+"  DATE@::"+date2);*/
    
   
    Date dd1=d2;
    Date newDate = new Date(dd1.getTime() + TimeUnit.HOURS.toMillis(23) + TimeUnit.MINUTES.toMillis(59)+TimeUnit.SECONDS.toMillis(59)); // Adds 2 hours

    System.out.println("new value of d2:::"+newDate);

    
	Criteria criteria=session.createCriteria(ApplicantInfo.class)
			.add(Restrictions.between("create_date", d1, newDate))
            .createCriteria("visainfo");
           // .add(Restrictions.between("issued_date", d1, newDate));
	
	List list = criteria.list();
	return list;
	
//	return (List<Object[]>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class,"app")
//			.addOrder(Order.desc("id"))
//    		.createCriteria("visainfo")
//			.add(Restrictions.between("issued_date", d1, d2))
//			.setProjection( Projections.projectionList()
//                    .add( Projections.property("app.id") )
//                    .add( Projections.property("app.visainfo.id"))).list();

}

@Override
public String prepareIssuancePaymentedExcel(List<ApplicantInfo> applicant, String excelPath) {
	// TODO Auto-generated method stub
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Payment Issuance");
	int rowCount = 0;
	createPaymentIssuanceHeader(sheet);
	for (ApplicantInfo applicants : applicant) {
		Row row = sheet.createRow(++rowCount);
		
		writePaymentIssuanceBook(applicants, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
}


public void createPaymentIssuanceHeader(Sheet sheet){
	
	String[] headers = new String[] { "Passport Number",
										"Visa Number", 
										"Nationality",
										"SurName",
										"First Name",
										"Gender",
										"Date Of Birth",
										"Visa type",
										"Classification",
										"Visa Category",
										"Duration",
										"Issued Date",
										"Expiry Date",
										"Visa Fee",
										"Processing Fee",
										"Special Fee",
										"Total Fee",
										"Invoice No"};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
    Font font = sheet.getWorkbook().createFont();
    font.setBold(true);
    font.setFontHeightInPoints((short) 10);
    cellStyle.setFont(font);
    Row row = sheet.createRow(0);
    int rn=0;
    for (rn=0; rn<headers.length; rn++) {
    	   Cell cellTitle = row.createCell(rn);
   	       cellTitle.setCellStyle(cellStyle);
   	       cellTitle.setCellValue(headers[rn]);
    	}
    
    /*Row rowGap=sheet.createRow(rn++);
    Row row1=sheet.createRow(rn++);
    Cell cellTotal=row1.createCell(0);
    cellTotal.setCellValue("Total Amount");
    
    Cell cell=row1.createCell(10);
    cell.setCellFormula("SUM(K2)");
    cell.setCellType(Cell.CELL_TYPE_FORMULA);
    */
    
}



public void writePaymentIssuanceBook(ApplicantInfo applicant, Row row){
    String status="";
    String st="";
    double dd;
    double total2;
     Cell cell = row.createCell(0);
	 SimpleDateFormat formatter1 = new SimpleDateFormat("dd-MMM-yyyy");
	
System.out.println("inside payment issuance book");





//Passport Number
		if(null !=applicant.getPassport_info().getPassport_num()){
			System.out.println("Passport Num-->"+applicant.getPassport_info().getPassport_num());
			cell.setCellValue(applicant.getPassport_info().getPassport_num());
		}else{
			cell.setCellValue("");
		}
		//Visa Number
		cell = row.createCell(1);
		if(null != applicant.getVisainfo().getVisa_number()){
			System.out.println("Visa Num--->"+applicant.getVisainfo().getVisa_number());
			cell.setCellValue(applicant.getVisainfo().getVisa_number());
		}else{
			cell.setCellValue("");
		}
		//Nationality
		cell = row.createCell(2);
		if(null !=applicant.getPassport_info().getNationality()){
			cell.setCellValue(applicant.getPassport_info().getCountry_name());
		}else{
			cell.setCellValue("");
		}
		
		//SurName
		cell = row.createCell(3);
		if(null !=applicant.getPassport_info().getSur_name()){
			cell.setCellValue(applicant.getPassport_info().getSur_name());
		}else{
			cell.setCellValue("");
		}
		//First name 
		cell = row.createCell(4);
		if(null !=applicant.getPassport_info().getFirst_name() && null !=applicant.getPassport_info().getMiddle_name()){
			cell.setCellValue(applicant.getPassport_info().getFirst_name() +" "+ applicant.getPassport_info().getMiddle_name());
		}else if(null !=applicant.getPassport_info().getFirst_name() && null ==applicant.getPassport_info().getMiddle_name() ){
			cell.setCellValue(applicant.getPassport_info().getFirst_name());
		}else{
			cell.setCellValue("");
		}
		//gender
		cell = row.createCell(5);
		if(null !=applicant.getPassport_info().getGender()){
			cell.setCellValue(applicant.getPassport_info().getGender());
		}else{
			cell.setCellValue("");
		}
		//DOB
		cell = row.createCell(6);
		if(null !=applicant.getPassport_info().getDob()){
			Date date=applicant.getPassport_info().getDob();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}else{
			cell.setCellValue("");
		}
		//Visa Type
		cell = row.createCell(7);
		if(null !=applicant.getVisainfo().getVisa_type()){
			cell.setCellValue(applicant.getVisainfo().getVisa_type());
		}else{
			cell.setCellValue("");
		}
		//Classification
		cell = row.createCell(8);
		if(null !=applicant.getVisainfo().getClassification()){
			cell.setCellValue(applicant.getVisainfo().getClassification());
		}else{
			cell.setCellValue("");
		}
		//category
		cell = row.createCell(9);
		if(null!=applicant.getVisainfo().getCategory()){
			String category=visaapplicationservice.getCategorybyName(applicant.getVisainfo().getCategory());
			System.out.println("CATEGORY IN VISA"+category);
		cell.setCellValue(category);
		}else{
			cell.setCellValue("");
		}
		
		//duration
		cell = row.createCell(10);
		if(null!=applicant.getVisainfo().getDuration()){
			String dur="";
			Long duration=applicant.getVisainfo().getDuration();
			Long type=applicant.getVisainfo().getDuration_type();
			System.out.println("DURATION IN VISA"+duration);
			if(duration==1){
				dur=duration+" Month";
			}
			else if(duration==12){
				dur=duration+" Months";
			}
			else if(duration > 12 && type ==0){
				System.out.println("iside > 12 and type 00000000000000000000");
				Long split=duration/12;
				System.out.println("split"+split);
				String string_temp = new Double(split).toString();
				String string_form = string_temp.substring(0,string_temp.indexOf('.'));
				System.out.println("splitted value"+string_form);
					dur=string_form+" Year" ;
			}
			else if(duration > 12 && type ==1){
				System.out.println("inside >12 and type 11111111111111111111");
				dur=duration+" Months";
			}
			else{
				dur=duration+" Months";
			}
			
		cell.setCellValue(dur);
		}else{
			cell.setCellValue("");
		}
		
		
		//Visa Issued Date
		cell = row.createCell(11);
		if(null !=applicant.getVisainfo().getIssued_date()){
			String issude_date=formatter1.format(applicant.getVisainfo().getIssued_date());
			System.out.println("CONVERTED DATE"+issude_date);
			Date date=applicant.getVisainfo().getIssued_date();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//Visa Expiry Date
		cell=row.createCell(12);
		if(null !=applicant.getVisainfo().getExpiry_date()){
			String expiry_date=formatter1.format(applicant.getVisainfo().getExpiry_date());
			System.out.println("CONVERTED DATE"+expiry_date);
			Date date=applicant.getVisainfo().getExpiry_date();
		    String formatted =formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//special fee
		
		boolean is_special=applicant.getPaymentinfo().isIs_special_fee();
		System.out.println(("VALUE OF IS SPECIAL::"+is_special));
		
	
		//visa fee
		
		cell=row.createCell(13);
		if(applicant.getPaymentinfo() != null){
			if(false!=is_special){
				cell.setCellValue("");
			}
			else
			{
				if("" !=applicant.getPaymentinfo().getTotal_amount().toString() && null !=applicant.getPaymentinfo().getTotal_amount().toString() && 0 !=applicant.getPaymentinfo().getTotal_amount().intValue()){
					double total= applicant.getPaymentinfo().getTotal_amount().doubleValue();
					System.out.println("visa amount"+total);
					cell.setCellValue(total);
				
				}
			}
			
		
		}else{
			cell.setCellValue("");
		}
		
		
		cell=row.createCell(14);
		//processing fee
		if(applicant.getPaymentinfo() != null){
			if(false!=is_special){
				cell.setCellValue("");
			}
			else{
				if(null !=applicant.getPaymentinfo().getProcessing_fee() && "" != applicant.getPaymentinfo().getProcessing_fee().toString() && 0 !=applicant.getPaymentinfo().getProcessing_fee().intValue()){
					double total1= applicant.getPaymentinfo().getProcessing_fee().doubleValue();
					System.out.println("process fee amount"+total1);
					
					cell.setCellValue(total1);
					
				}
			}
		
		}else{
			cell.setCellValue("");
		}
		
		//special fee
		
		cell=row.createCell(15);
		//processing fee
		if(applicant.getPaymentinfo() != null){
		if(null !=applicant.getPaymentinfo().getSpecial_fee() && "" != applicant.getPaymentinfo().getSpecial_fee().toString() && 0 !=applicant.getPaymentinfo().getSpecial_fee().intValue()){
			double total1= applicant.getPaymentinfo().getSpecial_fee().doubleValue();
			System.out.println("special fee amount"+total1);
			
			cell.setCellValue(total1);
			
		}
		}else{
			cell.setCellValue("");
		}
		
	
		
		
		
		cell=row.createCell(16);
		//Total  fee
		if(applicant.getPaymentinfo() != null){
			if(false!=is_special){
				if(null !=applicant.getPaymentinfo().getSpecial_fee() && "" != applicant.getPaymentinfo().getSpecial_fee().toString() && 0 !=applicant.getPaymentinfo().getSpecial_fee().intValue()){
					double total1= applicant.getPaymentinfo().getSpecial_fee().doubleValue();
					System.out.println("special fee amount"+total1);
					
					cell.setCellValue(total1);
					
				}
				
				}
				else{
					if(null !=applicant.getPaymentinfo().getProcessing_fee() && "" != applicant.getPaymentinfo().getProcessing_fee().toString() && 0 !=applicant.getPaymentinfo().getProcessing_fee().intValue()){
						double total1= applicant.getPaymentinfo().getProcessing_fee().doubleValue() + applicant.getPaymentinfo().getTotal_amount().doubleValue();
						
						System.out.println("process fee amount"+total1);
						cell.setCellValue(total1);
				}
			}
		/*if(null !=applicant.getPaymentinfo().getProcessing_fee() && "" != applicant.getPaymentinfo().getProcessing_fee().toString() && 0 !=applicant.getPaymentinfo().getProcessing_fee().intValue()){
			double total1= applicant.getPaymentinfo().getProcessing_fee().doubleValue() + applicant.getPaymentinfo().getTotal_amount().doubleValue();
			
			System.out.println("process fee amount"+total1);
			cell.setCellValue(total1);
		}*/
		}else{
			cell.setCellValue("");
		}
		
		
		
		//Invoice number
		//System.out.println("inv"+applicant.getPaymentinfo().getInvoice_no());
		cell=row.createCell(17);
		if(applicant.getPaymentinfo() != null){
			System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
			if("" !=applicant.getPaymentinfo().getInvoice_no() && null != applicant.getPaymentinfo().getInvoice_no() ){
				cell.setCellValue(applicant.getPaymentinfo().getInvoice_no());
			}else{
				cell.setCellValue("");
			}
		}else{
			cell.setCellValue("");
		}
	
		
	
		
		


}

@SuppressWarnings("unchecked")
@Override
public List<ApplicantInfo> active_processed_visa(Date d1, Date d2) {
	// TODO Auto-generated method stub
	java.util.Date utilDate = d1;
    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
    
    java.util.Date utilDate1 = d2;
    java.sql.Date sqlDate1 = new java.sql.Date(utilDate.getTime());
	
    System.out.println("DATE CONVERTED"+sqlDate);
	

    String status="issued";
  
    
    return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class)
    		.addOrder(Order.desc("id"))
    		.add(Restrictions.eq("status", status))
    		.createCriteria("visainfo")
    		.add(Restrictions.eq("is_expired", 0))
			.add(Restrictions.between("issued_date", d1, d2)).list();
}

@SuppressWarnings("unchecked")
@Override
public List<RenewalInfo> renewal_fee_report(Date d1, Date d2) {
	// TODO Auto-generated method stub
	java.util.Date utilDate = d1;
    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
    
    java.util.Date utilDate1 = d2;
    java.sql.Date sqlDate1 = new java.sql.Date(utilDate.getTime());
	
    System.out.println("DATE CONVERTED"+sqlDate);
	

    String status="renewed";
  
    
    return (List<RenewalInfo>) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class)
    		.addOrder(Order.desc("id"))
    		.add(Restrictions.eq("status", status))
    		.createCriteria("visainfo")
			.add(Restrictions.between("issued_date", d1, d2)).list();
}

@SuppressWarnings("unchecked")
@Override
public List<ReevidenceInfo> reevidencefee_fee_report(Date d1, Date d2) {
	// TODO Auto-generated method stub
	java.util.Date utilDate = d1;
    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
    
    java.util.Date utilDate1 = d2;
    java.sql.Date sqlDate1 = new java.sql.Date(utilDate.getTime());
	
    System.out.println("DATE CONVERTED"+sqlDate);
	

    String status="reevidenced";
  
    
    return (List<ReevidenceInfo>) sessionFactory.getCurrentSession().createCriteria(ReevidenceInfo.class)
    		.addOrder(Order.desc("id"))
    		.add(Restrictions.eq("status", status))
			.add(Restrictions.between("reevidenced_date", d1, d2)).list();
}


//RENEWAL PAYMENT
@Override
public String prepareRenewalPaymentedExcel(List<RenewalInfo> renewal, String excelPath) {
	// TODO Auto-generated method stub
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Payment Renewal");
	int rowCount = 0;
	createPaymentIssuanceHeader(sheet);
	for (RenewalInfo renewals : renewal) {
		Row row = sheet.createRow(++rowCount);
		writePaymentRenewalBook(renewals, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
}


// WRITING RENEWAL PAYMENT BOOK


public void writePaymentRenewalBook(RenewalInfo renewal, Row row){
	Cell cell = row.createCell(0);
	PassportInfo passport = null;
	ApplicantInfo applicant=null;
    String st="";
	String status="";
	//VisaTypeInfo visatype=null;

	/*Visa type, Visa classification, Visa Category,
	Visa Issued Date, Visa Expiry Date, Visa Fee, Processing Fee, Total Fee*/
   	
	SimpleDateFormat formatter1 = new SimpleDateFormat("dd-MMM-yyyy");

	
	if(null !=renewal.getPassport_id()){
		Long passid=renewal.getPassport_id();
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		passport= renewalservice.getPassportDetailsbyId(passid);
	}
	
	if(null !=renewal.getApplicant_id()){
		applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
		
	}
	
	//passport number
	if(null !=passport.getPassport_num()){
		Long passid=renewal.getPassport_id();
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
		cell.setCellValue(passport.getPassport_num());
		
	}else{
		cell.setCellValue("");
	}
	//Visa Number
	cell = row.createCell(1);
	if(null != renewal.getVisainfo().getVisa_number()){
		cell.setCellValue(renewal.getVisainfo().getVisa_number());
	}else{
		cell.setCellValue("");
	}
	//Nationality
	cell = row.createCell(2);
	if(null !=passport.getNationality()){
		cell.setCellValue(passport.getCountry_name());
	}else{
		cell.setCellValue("");
	}
	
	//SurName
	cell = row.createCell(3);
	if(null !=passport.getSur_name()){
		cell.setCellValue(passport.getSur_name());
	}else{
		cell.setCellValue("");
	}
	//First name 
	cell = row.createCell(4);
	if(null !=passport.getFirst_name() && null !=passport.getMiddle_name()){
		cell.setCellValue(passport.getFirst_name() +" "+passport.getMiddle_name());
	}else if(null !=passport.getFirst_name() && null ==passport.getMiddle_name() ){
		cell.setCellValue(passport.getFirst_name());
	}else{
		cell.setCellValue("");
	}
	//Gender
	cell = row.createCell(5);
	if(null !=passport.getGender()){
		cell.setCellValue(passport.getGender());
	}else{
		cell.setCellValue("");
	}
	
	//DOB
	cell = row.createCell(6);
	if(null !=passport.getDob()){
		 Date date=passport.getDob();
	        String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());	
	}else{
		cell.setCellValue("");
	}
	
	//Visa Type
	cell = row.createCell(7);
	if(null !=renewal.getVisainfo().getVisa_type()){
		cell.setCellValue(renewal.getVisainfo().getVisa_type());
	}else{
		cell.setCellValue("");
	}
	//Classification
	cell = row.createCell(8);
	if(null !=renewal.getVisainfo().getClassification()){
		cell.setCellValue(renewal.getVisainfo().getClassification());
	}else{
		cell.setCellValue("");
	}
	
	//category
	cell = row.createCell(9);
	if(null !=renewal.getVisainfo().getCategory()){
		
		String category=visaapplicationservice.getCategorybyName(renewal.getVisainfo().getCategory());
		System.out.println("CATEGORY IN VISA"+category);
	cell.setCellValue(category);
	}else{
		cell.setCellValue("");
	}
	
	//duration
			cell = row.createCell(10);
			if(null!=renewal.getVisainfo().getDuration()){
				String dur="";
				Long duration=renewal.getVisainfo().getDuration();
				Long type=renewal.getVisainfo().getDuration_type();
				System.out.println("DURATION IN VISA"+duration);
				if(duration==1){
					dur=duration+" Month";
				}
				else if(duration==12){
					dur=duration+" Months";
				}
				else if(duration > 12 && type ==0){
					System.out.println("iside > 12 and type 00000000000000000000");
					Long split=duration/12;
					System.out.println("split"+split);
					String string_temp = new Double(split).toString();
					String string_form = string_temp.substring(0,string_temp.indexOf('.'));
					System.out.println("splitted value"+string_form);
						dur=string_form+" Year" ;
				}
				else if(duration > 12 && type ==1){
					System.out.println("inside >12 and type 11111111111111111111");
					dur=duration+" Months";
				}
				else{
					dur=duration+" Months";
				}
				
			cell.setCellValue(dur);
			}else{
				cell.setCellValue("");
			}
			
			
	
	
	//Visa Issued Date
	cell = row.createCell(11);
	if(null !=renewal.getVisainfo().getIssued_date()){
		//String issued_date=formatter1.format(applicant.getCreate_date().toString());
        Date date=renewal.getVisainfo().getIssued_date();
        String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
		System.out.println("Arun DAte =="+formatted.toString());
	}
	else{
		cell.setCellValue("");
	}
	
	//Visa Expiry Date
	cell=row.createCell(12);
	if(null !=renewal.getVisainfo().getExpiry_date()){
		String expiry_date=formatter1.format(renewal.getVisainfo().getExpiry_date());
		Date date=renewal.getVisainfo().getExpiry_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}
	else{
		cell.setCellValue("");
	}
	
	
	//visa fee
	
	cell=row.createCell(13);
	
	//BigDecimal b=applicant.getPaymentinfo().getTotal_amount();
	if(null !=renewal.getPaymentinfo()){
	if("" !=renewal.getPaymentinfo().getTotal_amount().toString() && null !=renewal.getPaymentinfo().getTotal_amount().toString() && 0 !=renewal.getPaymentinfo().getTotal_amount().intValue()){
		double total= renewal.getPaymentinfo().getTotal_amount().doubleValue();
		System.out.println("visa amount"+total);
		cell.setCellValue(total);
	
	}
	}else{
		cell.setCellValue("");
	}
	
	//processing fee
	cell=row.createCell(14);
	if(null  !=  renewal.getPaymentinfo()){
	
	if(null !=renewal.getPaymentinfo().getProcessing_fee() && "" != renewal.getPaymentinfo().getProcessing_fee().toString() && 0 !=renewal.getPaymentinfo().getProcessing_fee().intValue()){
		double total1= renewal.getPaymentinfo().getProcessing_fee().doubleValue();
		System.out.println("process fee amount"+total1);
		cell.setCellValue(total1);
	}
	}else{
		cell.setCellValue("");
	}
	
	//Total  fee
	cell=row.createCell(15);
	if(applicant.getPaymentinfo() != null){
	   if(null !=renewal.getPaymentinfo().getProcessing_fee() && "" != renewal.getPaymentinfo().getProcessing_fee().toString() && 0 !=renewal.getPaymentinfo().getProcessing_fee().intValue()
			   && "" !=renewal.getPaymentinfo().getTotal_amount().toString() && null !=renewal.getPaymentinfo().getTotal_amount().toString() && 0 !=renewal.getPaymentinfo().getTotal_amount().intValue()){
			double total1= renewal.getPaymentinfo().getProcessing_fee().doubleValue() + renewal.getPaymentinfo().getTotal_amount().doubleValue();
			System.out.println("process fee amount"+total1);
			cell.setCellValue(total1);
		}
		}else{
				cell.setCellValue("");
			}
			
	
	//Invoice number
	//System.out.println("inv"+applicant.getPaymentinfo().getInvoice_no());
	cell=row.createCell(16);
	if(null  !=  renewal.getPaymentinfo()){
		System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
		if("" !=renewal.getPaymentinfo().getInvoice_no() && null != renewal.getPaymentinfo().getInvoice_no() ){
			cell.setCellValue(renewal.getPaymentinfo().getInvoice_no());
		}else{
			cell.setCellValue("");
		}
	}else{
		cell.setCellValue("");
	}
	

}

@Override
public String prepareReevidencePaymentedExcel(List<ReevidenceInfo> reevidence, String excelPath) {
	// TODO Auto-generated method stub
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Payment Reevidence");
	int rowCount = 0;
	createPaymentIssuanceHeader(sheet);
	for (ReevidenceInfo rev : reevidence) {
		Row row = sheet.createRow(++rowCount);
		writePaymentReevidenceBook(rev, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
}


public void writePaymentReevidenceBook(ReevidenceInfo rev, Row row){
Cell cell = row.createCell(0);
PassportInfo passport = null;
ApplicantInfo applicant=null;
VisaInfo visa=null;
String st="";
String status="";
double total2;

	
    //old passport details
	if(null !=rev.getRe_passid()){
		Long passid=rev.getRe_passid();
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		passport= renewalservice.getPassportDetailsbyId(passid);
	}
	
	
	
	if(null !=rev.getApplicant_id()){
		applicant=visaapplicationservice.getapplicant(rev.getApplicant_id());
		
	}
	
	if(null !=rev.getRe_visaid()){
		visa=visaapplicationservice.visadetails(rev.getRe_visaid());
	}


//Passport number
	if(null !=rev.getPassport_info().getPassport_num()){
		//cell.setCellValue(applicant.getPassport_info().getPassport_num());
		//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
		cell.setCellValue(rev.getPassport_info().getPassport_num());
		
	}else{
		cell.setCellValue("");
	}
	//Visa Number
	cell = row.createCell(1);
	if(null != visa.getVisa_number()){
		cell.setCellValue(visa.getVisa_number());
	}else{
		cell.setCellValue("");
	}
	//Nationality
	cell = row.createCell(2);
	if(null !=rev.getPassport_info().getNationality()){
		cell.setCellValue(rev.getPassport_info().getCountry_name());
	}else{
		cell.setCellValue("");
	}
	
	//SurName
	cell = row.createCell(3);
	if(null !=rev.getPassport_info().getSur_name()){
		cell.setCellValue(rev.getPassport_info().getSur_name());
	}else{
		cell.setCellValue("");
	}
	//First name 
	cell = row.createCell(4);
	if(null !=rev.getPassport_info().getFirst_name() && null !=rev.getPassport_info().getMiddle_name()){
		cell.setCellValue(rev.getPassport_info().getFirst_name() +" "+rev.getPassport_info().getMiddle_name());
	}else if(null !=rev.getPassport_info().getFirst_name() && null ==rev.getPassport_info().getMiddle_name() ){
		cell.setCellValue(rev.getPassport_info().getFirst_name());
	}else{
		cell.setCellValue("");
	}
	//Gender
		cell = row.createCell(5);
		if(null !=rev.getPassport_info().getGender()){
			cell.setCellValue(rev.getPassport_info().getGender());
		}else{
			cell.setCellValue("");
		}
		//DOB
		cell = row.createCell(6);
		if(null !=rev.getPassport_info().getDob()){
			Date date=rev.getPassport_info().getDob();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}else{
			cell.setCellValue("");
		}
	//Visa Type
	cell = row.createCell(7);
	if(null !=visa.getVisa_type()){
		cell.setCellValue(visa.getVisa_type());
	}else{
		cell.setCellValue("");
	}
	//Classification
	cell = row.createCell(8);
	if(null !=visa.getClassification()){
		cell.setCellValue(visa.getClassification());
	}else{
		cell.setCellValue("");
	}
	//category
	cell = row.createCell(9);
	if(null !=visa.getCategory()){
		String category=visaapplicationservice.getCategorybyName(visa.getCategory());
		System.out.println("CATEGORY IN VISA"+category);
	cell.setCellValue(category);
	}
	else{
		cell.setCellValue("");
	}
	
	
	//duration
	cell = row.createCell(10);
	if(null!=visa.getDuration()){
		String dur="";
		Long duration=visa.getDuration();
		Long type=visa.getDuration_type();
		System.out.println("DURATION IN VISA"+duration);
		if(duration==1){
			dur=duration+" Month";
		}
		else if(duration==12){
			dur=duration+" Months";
		}
		else if(duration > 12 && type ==0){
			System.out.println("iside > 12 and type 00000000000000000000");
			Long split=duration/12;
			System.out.println("split"+split);
			String string_temp = new Double(split).toString();
			String string_form = string_temp.substring(0,string_temp.indexOf('.'));
			System.out.println("splitted value"+string_form);
				dur=string_form+" Year" ;
		}
		else if(duration > 12 && type ==1){
			System.out.println("inside >12 and type 11111111111111111111");
			dur=duration+" Months";
		}
		else{
			dur=duration+" Months";
		}
		
	cell.setCellValue(dur);
	}else{
		cell.setCellValue("");
	}
	
	
	
	//Visa Issued Date
	cell = row.createCell(11);
	if(null !=visa.getIssued_date()){
		Date date=visa.getIssued_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}
	else{
		cell.setCellValue("");
	}
	
	//Visa Expiry Date
	cell=row.createCell(12);
	if(null !=visa.getExpiry_date()){
		Date date=visa.getExpiry_date();
		String formatted=formatter1.format(date);
		cell.setCellValue(formatted.toString());
	}
	else{
		cell.setCellValue("");
	}
	
     //Visa fee
    cell=row.createCell(13);
	//BigDecimal b=applicant.getPaymentinfo().getTotal_amount();
	if(rev.getPaymentinfo() != null){
	if("" !=rev.getPaymentinfo().getTotal_amount().toString() && null !=rev.getPaymentinfo().getTotal_amount().toString() && 0 !=rev.getPaymentinfo().getTotal_amount().intValue()){
		double total= rev.getPaymentinfo().getTotal_amount().doubleValue();
		System.out.println("visa amount"+total);
		cell.setCellValue(total);
	
	}
	}else{
		cell.setCellValue("");
	}
	
	//processing fee
	cell=row.createCell(14);
	if(null !=rev.getPaymentinfo()){
	
	if(null !=rev.getPaymentinfo().getProcessing_fee() && "" != rev.getPaymentinfo().getProcessing_fee().toString() && 0 !=rev.getPaymentinfo().getProcessing_fee().intValue()){
		double total1= rev.getPaymentinfo().getProcessing_fee().doubleValue();
		System.out.println("process fee amount"+total1);
		cell.setCellValue(total1);
	}
	}else{
		cell.setCellValue("");
	}
	
	//Total  fee
		cell=row.createCell(15);
		if(null != rev.getPaymentinfo()){
		   if("" != rev.getPaymentinfo().getTotal_amount().toString() && 0 !=rev.getPaymentinfo().getTotal_amount().intValue()){
				  double total1= rev.getPaymentinfo().getTotal_amount().doubleValue();
				  System.out.println("process fee amount"+total1);
				cell.setCellValue(total1);
			}
			}else{
					cell.setCellValue("");
				}
	//Invoice number
	//System.out.println("inv"+applicant.getPaymentinfo().getInvoice_no());
	cell=row.createCell(16);
	if(rev.getPaymentinfo() != null){
		//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
		if("" !=rev.getPaymentinfo().getInvoice_no() && null != rev.getPaymentinfo().getInvoice_no() ){
			cell.setCellValue(rev.getPaymentinfo().getInvoice_no());
		}else{
			cell.setCellValue("");
		}
	}else{
		cell.setCellValue("");
	}
	
	
	


}
//only flight
@SuppressWarnings("unchecked")
@Override
public List<PassengerInfo> getAllArrivalsbydateFlight(String flightno) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE FLIGHT ONLY");
	Date da1=new Date();
	java.sql.Date date = new java.sql.Date(Calendar.getInstance().getTime().getTime());		
	DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");

	String current_date=formatter2.format(da1);
	String dd=formatter1.format(da1);
	System.out.println("current1"+dd);
	System.out.println("current"+current_date);
	Date today = Calendar.getInstance().getTime();        
	String reportDate = df.format(today);
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.eq("flight_num", flightno))
			   .add(Restrictions.like("created_date", "%"+current_date+"%"));
		        
	 	return criteria.list();	
	 	  
}

@Override
public String prepareArrivalByFlightExcel(List<PassengerInfo> arrivalbyflight, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE RENEWAL");
	
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Arrival BY-FLIGHT");
	int rowCount = 0;
	createArrivalHeader(sheet);
	for (PassengerInfo arivalflight : arrivalbyflight) {
		Row row = sheet.createRow(++rowCount);
		writeArrivalBook(arivalflight, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	
	
}

public void createArrivalHeader(Sheet sheet){
	
	
	
	String[] headers = new String[] { "Passport Number",
										"Visa Number", 
										"Nationality",
										"SurName",
										"First Name",
										"Middle Name",
										"Gender",
										"Date Of Birth (dd/mm/yyyy)",
										"Issued Date (dd/mm/yyyy)",
										"Expiry Date (dd/mm/yyyy)",
										"Arrival/Departure Date (dd/mm/yyyy)",
										"Arrival/Departure Time",
										"Flight Code",
										"Flight Name",
										"Immigration Clearance Status",
										"Name of officer",
										"Remarks",
										"Incoming/Outgoing",
										"Hold Type",
										"Document",
										"Reason",
										"Name of Sponsor",
										"Visa type",
										"Classification",
										"Visa Category",
										"Duration"
										};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
    Font font = sheet.getWorkbook().createFont();
    font.setBold(true);
    font.setFontHeightInPoints((short) 10);
    cellStyle.setFont(font);
    Row row = sheet.createRow(0);
    int rn=0;
    for (rn=0; rn<headers.length; rn++) {
    	   Cell cellTitle = row.createCell(rn);
   	       cellTitle.setCellStyle(cellStyle);
   	       cellTitle.setCellValue(headers[rn]);
    	}
    
   
    
}


public void writeArrivalBook(PassengerInfo rev, Row row){
	
	System.out.println("INSIDE ARRIVAL WORKBOOK");
	Cell cell = row.createCell(0);
	PassportInfo passport = null;
	ApplicantInfo applicant=null;
	VisaInfo visa=null;
	String st="";
	String status="";
	String sponsor="";
	String other="";
	double total2;
	List<String> sponsor1= new ArrayList<String>();
	List<String> other1= new ArrayList<String>();
System.out.println("Visa details in passenger rpt:"+rev.getVisa_id());
		
	    //old passport details
		if(null !=rev.getPassport_id()){
			Long passid=rev.getPassport_id();
			//cell.setCellValue(applicant.getPassport_info().getPassport_num());
			passport= renewalservice.getPassportDetailsbyId(passid);
			sponsor1=getsponsorBypassId(passid);
			other1=getsponsorotherBypassId(passid);
			System.out.println("sponor"+sponsor1.toString());
			for (String string : sponsor1) {
				System.out.println("sponor in"+string);
				sponsor=string;
				
				
			}
			
			
			
		}
		System.out.println("out sponsor"+sponsor);
		if(null !=sponsor && sponsor.equals("other")){
			for (String string1 : other1) {
				System.out.println("other"+string1);
				sponsor=string1;
			}
			System.out.println("inside other");
		}
		
	
		if(null !=rev.getVisa_id()){
			visa=visaapplicationservice.visadetails(rev.getVisa_id());
		}
		
		
		


	//Passport number
		if(null !=passport.getPassport_num()){
			//cell.setCellValue(applicant.getPassport_info().getPassport_num());
			//PassportInfo passporrt= renewalservice.getPassportDetailsbyId(passid);
			cell.setCellValue(passport.getPassport_num());
			
		}else{
			cell.setCellValue("");
		}
		//Visa Number
		cell = row.createCell(1);
		if(null !=visa){
		if(null != visa.getVisa_number()){
			
			System.out.println("visa.getVisa_number()::::"+visa.getVisa_number());
			cell.setCellValue(visa.getVisa_number());
		}else{
			cell.setCellValue("");
		}
		}
		//Nationality
		cell = row.createCell(2);
		if(null !=passport.getNationality()){
			cell.setCellValue(passport.getCountry_name());
		}else{
			cell.setCellValue("");
		}
		
		//SurName
		cell = row.createCell(3);
		if(null !=passport.getSur_name()){
			cell.setCellValue(passport.getSur_name());
		}else{
			cell.setCellValue("");
		}
		//First name 
		cell = row.createCell(4);
		if(null !=passport.getFirst_name()){
			cell.setCellValue(passport.getFirst_name());
		}else{
			cell.setCellValue("");
		}
		
//		OWN Comment Jeen*************************
//		if(null !=passport.getFirst_name() && null !=passport.getMiddle_name()){
//			cell.setCellValue(passport.getFirst_name() +" "+passport.getMiddle_name());
//		}else if(null !=passport.getFirst_name() && null ==passport.getMiddle_name() ){
//			cell.setCellValue(passport.getFirst_name());
//		}else{
//			cell.setCellValue("");
//		}
		//Middle name 
				cell = row.createCell(5);
				if(null !=passport.getMiddle_name()){
					cell.setCellValue(passport.getMiddle_name());
				}else{
					cell.setCellValue("");
				}
		
		//Gender
		cell = row.createCell(6);
		if(null !=passport.getGender()){
			cell.setCellValue(passport.getGender());
		}else{
			cell.setCellValue("");
		}
		
		//DOB
		cell = row.createCell(7);
		if(null !=passport.getDob()){
			Date date=passport.getDob();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}else{
			cell.setCellValue("");
		}
		
		
				
				
				//Arrival/Departure Date
				cell=row.createCell(10);
				if(null !=rev.getCreated_date()){
					Date startDate;
					String date=rev.getCreated_date();
					System.out.println("original date"+date);
					String[] t=date.split(" ");
					String d=t[0];
					String dd=t[1];
					System.out.println("one"+d+"two"+dd);
					DateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy"); 
					DateFormat format = new SimpleDateFormat("yyyy-MM-dd");

					try {
						 startDate = (Date)format.parse(d);
						 String finaldate=formatter.format(startDate);
						 System.out.println("final dte"+finaldate);
						 System.out.println("formatted date is"+startDate);
						 cell.setCellValue(finaldate);
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} 
					
				
				}else{
					cell.setCellValue("");
				}
				
				
				//Arrival/Departure time
					
					
//					Own Comment Jeen**********************
//					if(null !=rev.getCreated_date())
//					{
//						
//						
//					}
//					else
//					{
//						
//					}
					

				cell=row.createCell(11);
					if(null !=rev.getCreated_date()){
						String date=rev.getCreated_date();
						Date startDate;
						String[] t= date.split(" ");
						String d=t[0];
						String dd=t[1];
						DateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy"); 
						DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
						DateFormat format1 = new SimpleDateFormat("HH:mm");

						try {
							 //DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm");
							// String time=format1.format(dd);
							// System.out.println("NEW FORMATTED DATE"+format1.format(dd));
							 startDate = (Date)format.parse(d);
							 String finaldate=formatter.format(startDate);
							 cell.setCellValue(dd);
						} catch (ParseException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
						
						//String formatted=formatter1.format(date);
					
					}else{
						cell.setCellValue("");
					}
					
					
				//Flight No
				cell=row.createCell(12);
				if(null !=rev.getFlight_num()){
					//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
						cell.setCellValue(rev.getFlight_num());
					}else{
						cell.setCellValue("");
					}
				
				//Flight Name
				cell=row.createCell(13);
				if(null !=rev.getFlight_name()){
					//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
						cell.setCellValue(rev.getFlight_name());
					}else{
						cell.setCellValue("");
					}
				
				//Immigration Clearance Status
				cell=row.createCell(14);
				if(null !=rev.getStatus()){
					//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
						cell.setCellValue(rev.getStatus());
					}else{
						cell.setCellValue("");
					}
				
				//Name of officer
				cell=row.createCell(15);
				if(null !=rev.getChecking_officer()){
					//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
						cell.setCellValue(rev.getChecking_officer());
					}else{
						cell.setCellValue("");
					}
				
				
				//Remarks
						cell=row.createCell(16);
						if(null !=rev.getRemark()){
							//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
								cell.setCellValue(rev.getRemark());
							}else{
								cell.setCellValue("");
							}
//						//Hold Type
//						cell=row.createCell(16);
//						if(null !=rev.getReason()){
//							//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
//								cell.setCellValue(rev.getReason());
//							}else{
//								cell.setCellValue("");
//							}
						
						//Document
//						cell=row.createCell(19);
//						if(null !=rev.getReason()){
//							//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
//								cell.setCellValue(rev.getReason());
//							}else{
//								cell.setCellValue("");
//							}
						
						
						
						//Incoming/outgoing
						cell=row.createCell(17);
						if(0==rev.getType()){
							//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
								cell.setCellValue("Incoming");
							}else if(1==rev.getType()){
								cell.setCellValue("Outgoing");
								
							}
							else{
								cell.setCellValue("");
							}
						
						//Reason
						cell=row.createCell(20);
						if(null !=rev.getReason()){
								cell.setCellValue(rev.getReason());
							}else{
								cell.setCellValue("");
							}
				
				
				  //Name of Sponspor
			    cell=row.createCell(21);
				//BigDecimal b=applicant.getPaymentinfo().getTotal_amount();
			    if(null !=sponsor){
					
						cell.setCellValue(sponsor);
				}
				else{
					cell.setCellValue("");
				}
		
		//Visa Type
		
		if(null !=visa){
		cell = row.createCell(22);
		if(null !=visa.getVisa_type()){
			cell.setCellValue(visa.getVisa_type());
		}else{
			cell.setCellValue("");
		}
		//Classification
		cell = row.createCell(23);
		if(null !=visa.getClassification()){
			cell.setCellValue(visa.getClassification());
		}else{
			cell.setCellValue("");
		}
		//category
		cell = row.createCell(24);
		if(null !=visa.getCategory()){
			String category=visaapplicationservice.getCategorybyName(visa.getCategory());
			System.out.println("CATEGORY IN VISA"+category);
		cell.setCellValue(category);
		}
		else{
			cell.setCellValue("");
		}
		
		//duration
		cell = row.createCell(25);
		if(null!=visa.getDuration()){
			String dur="";
			Long duration=visa.getDuration();
			Long type=visa.getDuration_type();
			System.out.println("DURATION IN VISA"+duration);
			if(duration==1){
				dur=duration+" Month";
			}
			else if(duration==12){
				dur=duration+" Months";
			}
			else if(duration > 12 && type ==0){
				System.out.println("iside > 12 and type 00000000000000000000");
				Long split=duration/12;
				System.out.println("split"+split);
				String string_temp = new Double(split).toString();
				String string_form = string_temp.substring(0,string_temp.indexOf('.'));
				System.out.println("splitted value"+string_form);
					dur=string_form+" Year" ;
			}
			else if(duration > 12 && type ==1){
				System.out.println("inside >12 and type 11111111111111111111");
				dur=duration+" Months";
			}
			else{
				dur=duration+" Months";
			}
			
		cell.setCellValue(dur);
		}else{
			cell.setCellValue("");
		}
		
		//Visa Issued Date
		cell = row.createCell(8);
		if(null !=visa.getIssued_date()){
			Date date=visa.getIssued_date();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//Visa Expiry Date
		cell=row.createCell(9);
		if(null !=visa.getExpiry_date()){
			Date date=visa.getExpiry_date();
			String formatted=formatter1.format(date);
			cell.setCellValue(formatted.toString());
		}
		else{
			cell.setCellValue("");
		}
		
		
		
		}
	   
		
		
					
				

		
}

@Override
public List<String> getsponsorBypassId(Long id) {
	// TODO Auto-generated method stub
	Session session=sessionFactory.getCurrentSession();
	
	Criteria cr=session.createCriteria(ApplicantInfo.class)
	.setProjection(Projections.property("sponsor_name"))
	.createCriteria("passport_info")
	.add(Restrictions.eq("id", id));
	
	
	 return cr.list();
	/*List<ApplicantInfo> app=cr.list();
	return (ApplicantInfo) app;*/
	
}

@Override
public ArrayList<ArrivalHelper> getAllArrivalsbydateFlight1(String flightno) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE FLIGHT ONLY");
	Date da1=new Date();
	//java.sql.Date date = new java.sql.Date(Calendar.getInstance().getTime().getTime());		
	//System.out.println("DATE IN FLIGHT"+date);
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.eq("flight_num", da1));
	 	        
	 	
	 	return (ArrayList<ArrivalHelper>) criteria.list();	
}

@Override
public ArrayList<PassengerInfo> getAllArrivalsbydate(Date d1, Date d2, String fn) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE all");
	System.out.println("DAte in arrival to:"+d1);
	System.out.println("DAte in arrival from:"+d2);
	String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	//String dateTime = sdf.format(argDate) + " " + argTime;
	
	DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
    String date1=formatter2.format(d1)+ " " + argTime1;
    String date2=formatter2.format(d2)+ " " + argTime2;
    System.out.println("DATE!::"+date1+"DATE@::"+date2);
    
	Date today = Calendar.getInstance().getTime();        
	String reportDate = df.format(today);
	
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.eq("flight_num", fn))
			   .add(Restrictions.ge("created_date",date1))
			   .add(Restrictions.le("created_date", date2));
			  // .add(Restrictions.between("created_date", date1, date2));
	   
	 	return (ArrayList<PassengerInfo>) criteria.list();	
	
	//Date da1 =d1;Date da2 =d2;
	/*System.out.println("DAte in arrival to:"+da1);
	System.out.println("DAte in arrival from:"+da2);
	Session session=sessionFactory.openSession();
	//String sql2="SELECT DISTINCT app.id as app_id,visa.issued_date, app.status,visa.visa_number,pass.nationality,app.create_date,pass.passport_num,pass.first_name,pass.sur_name,pass.middle_name,app.officer_name FROM applicant_info app, passport_info pass, visa_info visa, in_passengers inpass WHERE app.passport_id=pass.id AND app.visa_id = visa.id AND app.status IS NOT NULL AND app.status IN('issued') AND visa.issued_date BETWEEN :d1 AND :d2 ";
	String sql2="SELECT DISTINCT pass.passport_num,visa.visa_number,pass.nationality,pass.sur_name,"
			+ "pass.first_name,visa.visa_type,visa.classification,visa.category,visa.duration,"
			+ "visa.issued_date,visa.expiry_date,app.sponsor_name,app.arrival_date,app.departure_date,"
			+ "inp.flight_num,inp.status,inp.checking_officer,inp.reason,inp.type from passport_info pass,"
			+ " visa_info visa, applicant_info app, in_passengers inp  where pass.id=inp.passport_id AND "
			+ "visa.id=inp.visa_id AND inp.passport_id=app.passport_id AND inp.create_date BETWEEN :d1 AND :d2";
	
	SQLQuery query=session.createSQLQuery(sql2);
	System.out.println("cancel list"+query.toString());
	query.setParameter("d1",da1);
	query.setParameter("d2",da2);
	query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
	return (ArrayList<PassengerInfo>) query.list();*/
	 	  
}

@Override
public ArrayList<PassengerInfo> getAllArrivalsbydate(Date d1, Date d2) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE all");
	DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
   // String date1=formatter2.format(d1);
   // String date2=formatter2.format(d2);
    
    
    String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	//String dateTime = sdf.format(argDate) + " " + argTime;
	
	
    String date1=formatter2.format(d1)+ " " + argTime1;
    String date2=formatter2.format(d2)+ " " + argTime2;
    System.out.println("DATE!::"+date1+"DATE@::"+date2);
    
	Date today = Calendar.getInstance().getTime();        
	String reportDate = df.format(today);
	
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.eq("type", 0))
			   .add(Restrictions.between("created_date", date1, date2));
	   	
	  	
	   
	 	return (ArrayList<PassengerInfo>) criteria.list();	
	 	  
}

@Override
public List<PassengerInfo> getAllDeparturebydateFlight(String flightno) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE FLIGHT ONLY");
	Date da1=new Date();
	java.sql.Date date = new java.sql.Date(Calendar.getInstance().getTime().getTime());		
	DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");

	String current_date=formatter2.format(da1);
	String dd=formatter1.format(da1);
	System.out.println("current1"+dd);
	System.out.println("current"+current_date);
	Date today = Calendar.getInstance().getTime();        
	String reportDate = df.format(today);
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.eq("flight_num", flightno))
			   .add(Restrictions.eq("type", 1))
			   .add(Restrictions.like("created_date", "%"+current_date+"%"));
		        
	 	return criteria.list();	
}

@Override
public ArrayList<PassengerInfo> getAllDeparturebbydate(Date d1, Date d2, String fn) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public ArrayList<PassengerInfo> getAllDeparturebbydate(Date d1, Date d2) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE all");
	DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
   // String date1=formatter2.format(d1);
   // String date2=formatter2.format(d2);
    String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	//String dateTime = sdf.format(argDate) + " " + argTime;
	 String date1=formatter2.format(d1)+ " " + argTime1;
	 String date2=formatter2.format(d2)+ " " + argTime2;
	 System.out.println("DATE!::"+date1+"DATE@::"+date2);
	 
	Date today = Calendar.getInstance().getTime();        
	String reportDate = df.format(today);
	
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.eq("type", 1))
			   .add(Restrictions.between("created_date", date1, date2));
	   	
	  	
	   
	 	return (ArrayList<PassengerInfo>) criteria.list();	
}

@SuppressWarnings("unchecked")
@Override
public List<String> getsponsorotherBypassId(Long id) {
	// TODO Auto-generated method stub
Session session=sessionFactory.getCurrentSession();
	
	Criteria cr=session.createCriteria(ApplicantInfo.class)
	.setProjection(Projections.property("sponsor_other"))
	.createCriteria("passport_info")
	.add(Restrictions.eq("id", id));
	
	
	 return cr.list();
}

@Override

public List<OverStayedInfo> getOverStayedInfoByDate(Date d1, Date d2) {
	// TODO Auto-generated method stub
	System.out.println("Value of d1:"+d1);
	System.out.println("value of d2:"+d2);
	//visaapplicationservice.checkOverStayed();
	Session session=sessionFactory.getCurrentSession();
	Criteria cr=session.createCriteria(OverStayedInfo.class)
			.add(Restrictions.between("createDate", d1, d2));
	List list = cr.list();
	return list;
}

@Override
public String prepareOverstayerExcel(List<OverStayedInfo> overstayer, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("inside prepare overstayer excel");
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Overstayer");
	int rowCount = 0;
	createOverstayerHeader(sheet);
	for (OverStayedInfo overstay : overstayer) {
		Row row = sheet.createRow(++rowCount);
		writeOverstayerBook(overstay, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	
}
public void createOverstayerHeader(Sheet sheet){
	
	String[] headers = new String[] { "Passport Number",
										"Visa Number", 
										"Nationality",
										"SurName",
										"First Name",
										"Gender",
										"Date Of Birth",
										"Visa type",
										"Classification",
										"Visa Category",
										"Issued Date",
										"Expiry Date",
										"Name of Sponsor",
										"Arrival Date",
										"No. of days overstayed"};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
    Font font = sheet.getWorkbook().createFont();
    font.setBold(true);
    font.setFontHeightInPoints((short) 10);
    cellStyle.setFont(font);
    Row row = sheet.createRow(0);
    for (int rn=0; rn<headers.length; rn++) {
    	   Cell cellTitle = row.createCell(rn);
   	       cellTitle.setCellStyle(cellStyle);
   	       cellTitle.setCellValue(headers[rn]);
    	}
}

public void writeOverstayerBook(OverStayedInfo overstayer, Row row){
	      
	      
	       double dd;
	       double total;
	       
	        Cell cell = row.createCell(0);
	        PassportInfo passport = null;
		   // ApplicantInfo applicant=null;
		    VisaInfo visa=null;
		    String sponsor="";
		    Date arrivaldate=null;
		    Date currentdate=new Date();
		    System.out.println("current date in overstayed:"+currentdate);
		   
			
			List<String> sponsor1= new ArrayList<String>();
			List<String> other1= new ArrayList<String>();

		    if(null !=overstayer.getPassport_id()){
				passport=renewalservice.getPassportDetailsbyId(overstayer.getPassport_id());
			}

			if(null !=overstayer.getVisa_id()){
				visa=visaapplicationservice.visadetails(overstayer.getVisa_id());
			}
			
			 //old passport details
			if(null !=overstayer.getPassport_id()){
				Long passid=overstayer.getPassport_id();
				
				passport= renewalservice.getPassportDetailsbyId(passid);
				sponsor1=getsponsorBypassId(passid);
				other1=getsponsorotherBypassId(passid);
				List<Date> arrival=getarrivaldate(passid);
				System.out.println("sponor"+sponsor1.toString());
				System.out.println("arrival date in overstayer:"+arrival);
				for (String string : sponsor1) {
					System.out.println("sponor in"+string);
					sponsor=string;
				
				}
				for(Date date:arrival){
					System.out.println("arrival date in for each:"+date);
					arrivaldate=date;
				}
			
			}
			System.out.println("out sponsor"+sponsor);
			if(null !=sponsor && sponsor.equals("other")){
				for (String string1 : other1) {
					System.out.println("other"+string1);
					sponsor=string1;
				}
				System.out.println("inside other");
			}
			
			System.out.println("arrivl date value outside fore each:"+arrivaldate);
			
			System.out.println("passport id in excel:"+overstayer.getPassport_id());
			System.out.println("visa id in excel:"+overstayer.getVisa_id());
			//Passport number
			if(null !=passport.getPassport_num()){
				
				cell.setCellValue(passport.getPassport_num());
				
			}else{
				cell.setCellValue("");
			}
			//Visa Number
			cell = row.createCell(1);
			if(null !=visa){
			if(null != visa.getVisa_number()){
				cell.setCellValue(visa.getVisa_number());
			}else{
				cell.setCellValue("");
			}
			}
			//Nationality
			cell = row.createCell(2);
			if(null !=passport.getNationality()){
				cell.setCellValue(passport.getCountry_name());
			}else{
				cell.setCellValue("");
			}
			
			//SurName
			cell = row.createCell(3);
			if(null !=passport.getSur_name()){
				cell.setCellValue(passport.getSur_name());
			}else{
				cell.setCellValue("");
			}
			//First name 
			cell = row.createCell(4);
			if(null !=passport.getFirst_name() && null !=passport.getMiddle_name()){
				cell.setCellValue(passport.getFirst_name() +" "+passport.getMiddle_name());
			}else if(null !=passport.getFirst_name() && null ==passport.getMiddle_name() ){
				cell.setCellValue(passport.getFirst_name());
			}else{
				cell.setCellValue("");
			}
			
			//Gender
			cell = row.createCell(5);
			if(null !=passport.getGender()){
				cell.setCellValue(passport.getGender());
			}else{
				cell.setCellValue("");
			}
			
			//
			cell = row.createCell(6);
			if(null !=passport.getDob()){
				Date date=passport.getDob();
				String formatted=formatter1.format(date);
				cell.setCellValue(formatted.toString());
				
			}else{
				cell.setCellValue("");
			}
			//Visa Type
			
			if(null !=visa){
			cell = row.createCell(7);
			if(null !=visa.getVisa_type()){
				cell.setCellValue(visa.getVisa_type());
			}else{
				cell.setCellValue("");
			}
			//Classification
			cell = row.createCell(8);
			if(null !=visa.getClassification()){
				cell.setCellValue(visa.getClassification());
			}else{
				cell.setCellValue("");
			}
			//category
			cell = row.createCell(9);
			if(null !=visa.getCategory()){
				String category=visaapplicationservice.getCategorybyName(visa.getCategory());
				System.out.println("CATEGORY IN VISA"+category);
			cell.setCellValue(category);
			}
			else{
				cell.setCellValue("");
			}
			//Visa Issued Date
			cell = row.createCell(10);
			if(null !=visa.getIssued_date()){
				Date date=visa.getIssued_date();
				String formatted=formatter1.format(date);
				cell.setCellValue(formatted.toString());
			}
			else{
				cell.setCellValue("");
			}
			
			//Visa Expiry Date
			cell=row.createCell(11);
			if(null !=visa.getExpiry_date()){
				Date date=visa.getExpiry_date();
				String formatted=formatter1.format(date);
				cell.setCellValue(formatted.toString());
			}
			else{
				cell.setCellValue("");
			}
			}
		     //Name of Sponspor
		    cell=row.createCell(12);
			
		    if(null !=sponsor){
				
					cell.setCellValue(sponsor);
			}
			else{
				cell.setCellValue("");
			}
			
			//Arrival/Departure Date
		    
		  //Arrival Date
			cell=row.createCell(13);
			if(null !=arrivaldate){
				Date date=arrivaldate;
				String formatted=formatter1.format(date);
				cell.setCellValue(formatted.toString());
			}else{
				cell.setCellValue("");
			}
		  //No. of days overstayed
			
			cell=row.createCell(14);
			if(null !=visa.getExpiry_date()){
				    //System.out.println("");
	                long numberOfDays=  Days.daysBetween(
	                        new LocalDate(visa.getExpiry_date().getTime()), 
	                        new LocalDate(currentdate.getTime())).getDays();
	                Long dayss=Math.abs(numberOfDays);
	                cell.setCellValue(dayss);
					}else
					{
				cell.setCellValue("");
			}
		 
	
		
}

@Override
public List<Date> getarrivaldate(Long id) {
	// TODO Auto-generated method stub
Session session=sessionFactory.getCurrentSession();
	
	Criteria cr=session.createCriteria(ApplicantInfo.class)
	.setProjection(Projections.property("arrival_date"))
	.createCriteria("passport_info")
	.add(Restrictions.eq("id", id));
	
	
	 return cr.list();
	
}

public List<VisaInfo> getExpiredVisas(){
	System.out.println("Now is :"+new Date()); Date now = new Date();
    String nowString = df.format(now);
    Date currentdate=null;
	try {
		currentdate = df.parse(nowString);
	} catch (ParseException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
    // convert date to calendar
    Calendar c = Calendar.getInstance(); 
    c.setTime(currentdate); 
    c.add(Calendar.DATE, 14);
    Date dt = c.getTime();
    System.out.println("Days + 14 is :"+dt);
    String potentialDate = df.format(dt);
    
    System.out.println("Now is: "+ nowString);
	Session session =  sessionFactory.getCurrentSession();
	Query q = session.createQuery("from VisaInfo where  expiry_date  > :date AND expiry_date < :potentialDate");
	//q.setDate("date", nowString);
	q.setDate("date", new Date());
	q.setDate("potentialDate", dt);
	
	//q.setString("date", new Date());
	List<VisaInfo> visainfo = q.list();
	return visainfo;
}

public List<OverStayedInfo> checkPotentialOverStayed(){
	System.out.println("INSIDE NEW POTTENTIAL");
	List<VisaInfo> expiredVisas = getExpiredVisas();
	List<OverStayedInfo> potentialOverstayers = new ArrayList<OverStayedInfo>();
	for(VisaInfo expVisaInfo : expiredVisas){
		Long passport_id = passportNumbyVisa(expVisaInfo.getId());
		boolean departed = isDeparted(passport_id);
		//System.out.println("Is Departed is :"+departed);
		if(!departed){
			//boolean existsAlready = checkOverstayexists(passport_id, expVisaInfo.getId());
			//System.out.println("Already Exists "+existsAlready);
			//if(!existsAlready){
				System.out.println("Overstayed");
				OverStayedInfo overstayed = new OverStayedInfo();
				overstayed.setPassport_id(passport_id);
				overstayed.setVisa_id(expVisaInfo.getId());
				overstayed.setStatus(0);
				overstayed.setCreateDate(new Date());
				potentialOverstayers.add(overstayed);
			//}
		}
		//break;
	}
	return potentialOverstayers;
}

public Long passportNumbyVisa(Long visaId){
	Session session = sessionFactory.getCurrentSession();
	Query query = session.createSQLQuery("SELECT passport_id as pid from applicant_info WHERE visa_id = "+visaId+" UNION Select passport_id as pid from visa_renewals where visa_id ="+visaId+"");
	Integer passport_id = (Integer) query.uniqueResult();
	return Long.valueOf(passport_id);
	
}

public boolean isDeparted(Long passport_id){
	boolean Departed = false;
	Session session = sessionFactory.getCurrentSession();
	Criteria cr = session.createCriteria(inOut.class);
	cr.add(Restrictions.eq("passport_id", passport_id));
	cr.add(Restrictions.eq("status", 0));
	inOut inoutInfo = (inOut) cr.setMaxResults(1).uniqueResult();
	if(inoutInfo != null){
		Departed = true;
	}
	return Departed;
	
}

public boolean checkOverstayexists(Long passport_id , Long visa_id){
	boolean exists = false;
	Session session = sessionFactory.getCurrentSession();
	Criteria cr = session.createCriteria(OverStayedInfo.class);
	cr.add(Restrictions.eq("passport_id", passport_id));
	cr.add(Restrictions.eq("visa_id", visa_id));
	cr.add(Restrictions.eq("status", 0));
	OverStayedInfo overstyed = (OverStayedInfo) cr.setMaxResults(1).uniqueResult();
	if (overstyed != null) {
		exists = true;
	}
	return exists;
	
}

@Override
public String preparePotentialOverstayerExcel(List<OverStayedInfo> overstayer, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE POTTENTIAL EXCEL CREATION");
	//List<OverStayedInfo> listpotential = checkPotentialOverStayed(); 
	System.out.println("inside prepare potential overstayer excel");
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Overstayer");
	int rowCount = 0;
	createPotentialOverstayerHeader(sheet);
	for (OverStayedInfo overstay : overstayer) {
		Row row = sheet.createRow(++rowCount);
		/*VisaInfo visa_info  =visaapplicationservice.visadetails(overstay.getVisa_id());
		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
		Date date = new Date();
		String todayDateasString = dateFormat.format(date);
		Date todayDate  = null;
		try {
		todayDate = dateFormat.parse(todayDateasString);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Date expiryDate = visa_info.getExpiry_date();
		long diffDays = daysBetween(todayDate, expiryDate);
		if(diffDays < 14){*/
		
		writePotentialOverstayerBook(overstay, row);
		//}
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	
}


public void createPotentialOverstayerHeader(Sheet sheet){
	
	String[] headers = new String[] { "Passport Number",
										"Visa Number", 
										"Nationality",
										"SurName",
										"First Name",
										"Gender",
										"Date Of Birth",
										"Visa type",
										"Classification",
										"Visa Category",
										"Issued Date",
										"Expiry Date",
										"Name of Sponsor",
										"Name of Officer",
										"Remarks",
										"No. of days remaining for visa expiry"};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
    Font font = sheet.getWorkbook().createFont();
    font.setBold(true);
    font.setFontHeightInPoints((short) 10);
    cellStyle.setFont(font);
    Row row = sheet.createRow(0);
    for (int rn=0; rn<headers.length; rn++) {
    	   Cell cellTitle = row.createCell(rn);
   	       cellTitle.setCellStyle(cellStyle);
   	       cellTitle.setCellValue(headers[rn]);
    	}
}

public void writePotentialOverstayerBook(OverStayedInfo overstayer, Row row){
	      
	      
	       double dd;
	       double total;
	       
	        Cell cell = row.createCell(0);
	        PassportInfo passport = null;
		   // ApplicantInfo applicant=null;
		    VisaInfo visa=null;
		    String sponsor="";
		    Date arrivaldate=null;
		    Date currentdate=new Date();
		    System.out.println("current date in overstayed:"+currentdate);
		   
			
			List<String> sponsor1= new ArrayList<String>();
			List<String> other1= new ArrayList<String>();

		    if(null !=overstayer.getPassport_id()){
				passport=renewalservice.getPassportDetailsbyId(overstayer.getPassport_id());
			}

			if(null !=overstayer.getVisa_id()){
				visa=visaapplicationservice.visadetails(overstayer.getVisa_id());
			}
			
			 //old passport details
			if(null !=overstayer.getPassport_id()){
				Long passid=overstayer.getPassport_id();
				
				passport= renewalservice.getPassportDetailsbyId(passid);
				sponsor1=getsponsorBypassId(passid);
				other1=getsponsorotherBypassId(passid);
				List<Date> arrival=getarrivaldate(passid);
				System.out.println("sponor"+sponsor1.toString());
				System.out.println("arrival date in overstayer:"+arrival);
				for (String string : sponsor1) {
					System.out.println("sponor in"+string);
					sponsor=string;
				
				}
				for(Date date:arrival){
					System.out.println("arrival date in for each:"+date);
					arrivaldate=date;
				}
			
			}
			System.out.println("out sponsor"+sponsor);
			if(null !=sponsor && sponsor.equals("other")){
				for (String string1 : other1) {
					System.out.println("other"+string1);
					sponsor=string1;
				}
				System.out.println("inside other");
			}
			
			System.out.println("arrivl date value outside fore each:"+arrivaldate);
			
			System.out.println("passport id in excel:"+overstayer.getPassport_id());
			System.out.println("visa id in excel:"+overstayer.getVisa_id());
			//Passport number
			if(null !=passport.getPassport_num()){
				
				cell.setCellValue(passport.getPassport_num());
				
			}else{
				cell.setCellValue("");
			}
			//Visa Number
			cell = row.createCell(1);
			if(null !=visa){
			if(null != visa.getVisa_number()){
				cell.setCellValue(visa.getVisa_number());
			}else{
				cell.setCellValue("");
			}
			}
			//Nationality
			cell = row.createCell(2);
			if(null !=passport.getNationality()){
				cell.setCellValue(passport.getCountry_name());
			}else{
				cell.setCellValue("");
			}
			
			//SurName
			cell = row.createCell(3);
			if(null !=passport.getSur_name()){
				cell.setCellValue(passport.getSur_name());
			}else{
				cell.setCellValue("");
			}
			//First name 
			cell = row.createCell(4);
			if(null !=passport.getFirst_name() && null !=passport.getMiddle_name()){
				cell.setCellValue(passport.getFirst_name() +" "+passport.getMiddle_name());
			}else if(null !=passport.getFirst_name() && null ==passport.getMiddle_name() ){
				cell.setCellValue(passport.getFirst_name());
			}else{
				cell.setCellValue("");
			}
			//Visa Type
			
			cell = row.createCell(5);
			if(null !=passport.getGender()){
				
				cell.setCellValue(passport.getGender());
			}else{
				cell.setCellValue("");
			}
			
			cell = row.createCell(6);
			if(null !=passport.getDob() ){
				Date date=passport.getDob();
				String formatted=formatter1.format(date);
				cell.setCellValue(formatted.toString());
			}else{
				cell.setCellValue("");
			}
			
			if(null !=visa){
			cell = row.createCell(7);
			if(null !=visa.getVisa_type()){
				cell.setCellValue(visa.getVisa_type());
			}else{
				cell.setCellValue("");
			}
			//Classification
			cell = row.createCell(8);
			if(null !=visa.getClassification()){
				cell.setCellValue(visa.getClassification());
			}else{
				cell.setCellValue("");
			}
			//category
			cell = row.createCell(9);
			if(null !=visa.getCategory()){
				String category=visaapplicationservice.getCategorybyName(visa.getCategory());
				System.out.println("CATEGORY IN VISA"+category);
			cell.setCellValue(category);
			}
			else{
				cell.setCellValue("");
			}
			//Visa Issued Date
			cell = row.createCell(10);
			if(null !=visa.getIssued_date()){
				Date date=visa.getIssued_date();
				String formatted=formatter1.format(date);
				cell.setCellValue(formatted.toString());
			}
			else{
				cell.setCellValue("");
			}
			
			//Visa Expiry Date
			cell=row.createCell(11);
			if(null !=visa.getExpiry_date()){
				Date date=visa.getExpiry_date();
				String formatted=formatter1.format(date);
				cell.setCellValue(formatted.toString());
			}
			else{
				cell.setCellValue("");
			}
			}
		     //Name of Sponspor
		    cell=row.createCell(12);
			
		    if(null !=sponsor){
				
					cell.setCellValue(sponsor);
			}
			else{
				cell.setCellValue("");
			}
			
			//Arrival/Departure Date
		    
		  //Arrival Date
			cell=row.createCell(13);
		
				cell.setCellValue(visa.getIssued_officer());
		  //No. of days for visa expiry
			
			cell=row.createCell(14);
				cell.setCellValue("");
			
			cell = row.createCell(15);
			if(null !=visa.getExpiry_date()){
			    //System.out.println("");
                long numberOfDays=  Days.daysBetween(
                        new LocalDate(visa.getExpiry_date().getTime()), 
                        new LocalDate(currentdate.getTime())).getDays();
                Long dayss=Math.abs(numberOfDays);
                cell.setCellValue(dayss);
				}else
				{
			cell.setCellValue("");
				}
			
		 
}

public ArrayList<PassengerInfo> getAllArrivalandDeparturebydate(Date d1, Date d2) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE all arrival and depart");
	DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
    //String date1=formatter2.format(d1);
   // String date2=formatter2.format(d2);
    	
    String argTime1 = "00:00:00";
   	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
   	//String dateTime = sdf.format(argDate) + " " + argTime;
   	 String date1=formatter2.format(d1)+ " " + argTime1;
   	 String date2=formatter2.format(d2)+ " " + argTime2;
   	 System.out.println("DATE!::"+date1+"DATE@::"+date2);
    
    
	/*Date today = Calendar.getInstance().getTime();        
	String reportDate = df.format(today);
	*/
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.between("created_date", date1, date2));
	   	
	  	
	   
	 	return (ArrayList<PassengerInfo>) criteria.list();	
}

@Override
public List<PassengerInfo> getAllArrivalandDeparturebyCurrentdate() {
	// TODO Auto-generated method stub
	System.out.println("INSIDE FLIGHT ONLY");
	Date da1=new Date();
	java.sql.Date date = new java.sql.Date(Calendar.getInstance().getTime().getTime());		
	DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");

	String current_date=formatter2.format(da1);
	String dd=formatter1.format(da1);
	System.out.println("current1"+dd);
	System.out.println("current"+current_date);
	Date today = Calendar.getInstance().getTime();        
	String reportDate = df.format(today);
	   Session session = sessionFactory.getCurrentSession();  
	   Criteria criteria=session.createCriteria(PassengerInfo.class)
			   .add(Restrictions.like("created_date", "%"+current_date+"%"));
		        
	 	return criteria.list();	
}





@Override
public String prepareAllArrivalDepartureExcel(List<PassengerInfo> arrivalbyflight, String excelPath) {
	// TODO Auto-generated method stub
	System.out.println("INSIDE ARRIVAL DEP EXCEL");
	
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Arrival AND Departure");
	int rowCount = 0;
	createArrivalHeader(sheet);
	for (PassengerInfo arivalflight : arrivalbyflight) {
		Row row = sheet.createRow(++rowCount);
		writeArrivalBook(arivalflight, row);
		
	}
	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	return excelPath;
	
	
}

@Override
public List<Map<String, Object>> getOverallReportByDateNewApp(Date d1, Date d2) {
	// TODO Auto-generated method stub

	Session session=sessionFactory.getCurrentSession();

	String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	
   // System.out.println("HAii Arun");
   //Error
    Date dd1=d2;
   // Date newDate = new Date(dd1.getTime() + TimeUnit.HOURS.toMillis(23) + TimeUnit.MINUTES.toMillis(59)+TimeUnit.SECONDS.toMillis(59)); // Adds 2 hours
    String SQL_QUERY="SELECT renl.create_date,pi.passport_num,pi.first_name,pi.middle_name,pi.sur_name,vi.visa_number,pi.nationality,pi.country_name,\n" + 
    		"vi.category,vi.classification,vi.visa_type,vi.duration,vi.duration_type,vi.issued_date,vi.expiry_date,vi.request_date\n" + 
    		",vi.issued_officer,renl.sponsor_name,renl.remarks,renl.remark_details,renl.status\n" + 
    		",renl.sponsor_other,renl.officer_name,vi.is_expired\n" + 
    		",payi.total_amount,payi.special_fee,payi.invoice_no,renl.payment_id as pid,\n" + 
    		"payi.is_special_fee,payi.processing_fee,renl.arrival_date,pi.passport_issueddate,pi.passport_expirydate,pi.gender,pi.dob \n" + 
    		"FROM applicant_info as renl \n" + 
    		"inner join passport_info as pi on renl.passport_id=pi.id\n" + 
    		"inner join  visa_info as vi on vi.id=renl.visa_id\n" + 
    		"inner join payment_info as payi on payi.id=renl.payment_id\n" + 
    		"where renl.create_date between ? and ? ;";
    
   
	System.out.println(SQL_QUERY);
	SQLQuery query = session.createSQLQuery(SQL_QUERY);
	query.setParameter(0,d1);
	query.setParameter(1,d2);
	System.out.println("Inside Dao Impl"+query);
	query.setResultTransformer(AliasToEntityMapResultTransformer.INSTANCE);
	@SuppressWarnings("unchecked")
	List<Map<String,Object>> aliasToValueMapList= query.list();
	
	return aliasToValueMapList;

}
@Override
public List<Map<String,Object>> getOverallNewApplicationByDateRenew(Date d1, Date d2) {
	Session session=sessionFactory.getCurrentSession();

	System.out.println("DATE1:::"+d1);
	System.out.println("DATE2:::"+d2);

	String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	
    
   
    Date dd1=d2;
    Date newDate = new Date(dd1.getTime() + TimeUnit.HOURS.toMillis(23) + TimeUnit.MINUTES.toMillis(59)+TimeUnit.SECONDS.toMillis(59)); // Adds 2 hours
    String SQL_QUERY="SELECT renl.create_date,pi.passport_num,pi.first_name,pi.middle_name,pi.sur_name,vi.visa_number,pi.nationality,pi.country_name,\n" + 
    		"vi.category,vi.classification,vi.visa_type,vi.duration,vi.duration_type,vi.issued_date,vi.expiry_date,vi.request_date\n" + 
    		",vi.issued_officer,renl.sponsor_name,renl.remarks,renl.remark_details,renl.status\n" + 
    		",renl.sponsor_other,renl.officer_name,vi.is_expired\n" + 
    		",payi.total_amount,payi.special_fee,payi.invoice_no,renl.payment_id as pid,\n" + 
    		"payi.is_special_fee,payi.processing_fee,pi.gender,pi.passport_issueddate,pi.passport_expirydate,pi.dob \n" + 
    		"FROM visa_renewals as renl \n" + 
    		"inner join passport_info as pi on renl.passport_id=pi.id\n" + 
    		"inner join  visa_info as vi on vi.id=renl.visa_id\n" + 
    		"inner join payment_info as payi on payi.id=renl.payment_id\n" + 
    		"where renl.create_date between ? and ? ;";
    
    System.out.println("Inside Dao Impl");
	
//	String SQL_QUERY =  "SELECT * FROM"
//							+" ( SELECT VI.id, VI.issued_date, VI.visa_type, VI.expiry_date, VI.visa_number, VI.is_expired,VI.is_cancelled,VI.is_entered, VI.category,VI.duration,AI.status as applicantstatus,"
//							+" case when VC.id is null then '' else VC.status end as visacancelstatus,"
//							+" case when VR.id is null then VI.expiry_date else VR.renewed_date  end as enddate,"
//							+" case when VR.id is null then 'nil' else VR.status end as visarenewalstatus"
//							+" FROM visa_info VI"
//							+" inner join applicant_info AI on AI.visa_id=VI.id and AI.status='issued'"
//							+" inner join passport_info PI on PI.id=AI.passport_id"
//							+" left outer join visa_cancel VC on VC.visa_id=VI.id"
//							+" left outer join visa_renewals VR on VR.visa_id=VI.id"
//							+" where PI.passport_num=? and PI.nationality=? "
//							+" ) as sqlquery "
//							+" ORDER BY id DESC" 
//							+" LIMIT 1";
	System.out.println(SQL_QUERY);
	SQLQuery query = session.createSQLQuery(SQL_QUERY);
	query.setParameter(0,d1);
	query.setParameter(1,newDate);
	query.setResultTransformer(AliasToEntityMapResultTransformer.INSTANCE);
	@SuppressWarnings("unchecked")
	List<Map<String,Object>> aliasToValueMapList= query.list();
	
	
	/*if(aliasToValueMapList.size() > 0){
		return aliasToValueMapList.get(0);
	}else{
		return null;
	}*/
	//System.out.println("HAIIII--->"+ aliasToValueMapList);
	
	return aliasToValueMapList;

}

@Override
public String prepareOverallRenewReportExcel(List<Map<String,Object>> renewalInfo, String excelPath) {
	Workbook workbook = new HSSFWorkbook();
	Sheet sheet = workbook.createSheet("Visa Issuance");
	int rowCount = 0;
	createOverallReportHeader(sheet);
	for(int i=0;i<renewalInfo.size();i++) {
		Row row = sheet.createRow(++rowCount);
		writeOveralReportBook(renewalInfo.get(i), row);
		//	System.out.println(	renewalInfo.get(i).get("status"));
	}
	
		

	try{
		FileOutputStream outputStream = new FileOutputStream(excelPath);
		try {
			workbook.write(outputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}catch(FileNotFoundException e){
		e.printStackTrace();
		System.out.println();
	}
	
	
	return excelPath;
}


public void createOverallReportHeader(Sheet sheet){
	
	String[] headers = new String[] { "Passport Number",
										"Visa Number", 
										"Nationality Code",
										"Nationality",
										"SurName",
										"Middle Name",
										"First Name",
										"Gender",
										"Date Of Birth",
										"Passport Issue Date",
										"Passport Expiry  Date",
										"Visa type",
										"Classification",
										"Visa Category",
										"Arrival Date",
										"Duration",
										"Issued Date",
										"Expiry Date",
										"Request Submitted Date",
										"Name of Sponsor",
										"Name of Officer",
										"Remarks",
										"Status",
										"Active Status",
										"Visa Fee",
										"Processing Fee",
										"Special Fee",
										"Invoice Number",
										"Time Taken",
										"Create Date",
										"Apply Date",
										"Check Eligibility Date",
										"Pending Initial Approval Date",
										"Generate Invoice Date",
										"Invoiced",
										"Pending Final Approval Date",
										"Issue Visa Date",
										
										"Remark Details"};
	CellStyle cellStyle = sheet.getWorkbook().createCellStyle();
    Font font = sheet.getWorkbook().createFont();
    font.setBold(true);
    font.setFontHeightInPoints((short) 10);
    cellStyle.setFont(font);
    Row row = sheet.createRow(0);
    for (int rn=0; rn<headers.length; rn++) {
    	   Cell cellTitle = row.createCell(rn);
   	       cellTitle.setCellStyle(cellStyle);
   	       cellTitle.setCellValue(headers[rn]);
    	}
}

 public void writeOveralReportBook(Map<String,Object> renwalDetails, Row row){
    String status="";
    String st="";
    double dd;
    double total;
   
     Cell cell = row.createCell(0);
    
     	//	Passport Number
		if(null != renwalDetails.get("passport_num")){
			cell.setCellValue(renwalDetails.get("passport_num").toString());
		}else{
			cell.setCellValue("");
		}
		//Visa Number
		cell = row.createCell(1);
		if(null != renwalDetails.get("visa_number")){
			cell.setCellValue(renwalDetails.get("visa_number").toString());
		}else{
			cell.setCellValue("");
		}
		// Nationality
		cell = row.createCell(2);
		if(null !=renwalDetails.get("nationality")){
			cell.setCellValue(renwalDetails.get("nationality").toString());
		}else{
			cell.setCellValue("");
		}

		cell = row.createCell(3);
		if(null !=renwalDetails.get("country_name")){
			cell.setCellValue(renwalDetails.get("country_name").toString());
		}else{
			cell.setCellValue("");
		}
		
		//SurName
		cell = row.createCell(4);
		if(null !=renwalDetails.get("sur_name")){
			cell.setCellValue(renwalDetails.get("sur_name").toString());
		}else{
			cell.setCellValue("");
		}
		
		//Midle name
				cell = row.createCell(5);
				if(null !=renwalDetails.get("middle_name")){
					cell.setCellValue(renwalDetails.get("middle_name").toString());
				}else{
					cell.setCellValue("");
				}
		//First name  
		cell = row.createCell(6);
		if(null !=renwalDetails.get("first_name")){
			cell.setCellValue(renwalDetails.get("first_name").toString());
		}else{
			cell.setCellValue("");
		}
		
		//gender 
				cell = row.createCell(7);
				if(null !=renwalDetails.get("gender")){
					cell.setCellValue(renwalDetails.get("gender").toString());
				}else{
					cell.setCellValue("");
				}
				DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
			
		// dob
				cell = row.createCell(8);
				if(null !=renwalDetails.get("dob")){
					Date date=null;
					try {
						date = (Date)formatter.parse(renwalDetails.get("dob").toString());
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					String formated=formatter1.format(date);
					cell.setCellValue(formated.toString());
				//	cell.setCellValue(renwalDetails.get("passport_issueddate").toString());
				}else{
					cell.setCellValue("");
				}
				
				//pass issue date 
				cell = row.createCell(9);
				if(null !=renwalDetails.get("passport_issueddate")){
					Date date=null;
					try {
						date = (Date)formatter.parse(renwalDetails.get("passport_issueddate").toString());
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					String formated=formatter1.format(date);
					cell.setCellValue(formated.toString());
				//	cell.setCellValue(renwalDetails.get("passport_issueddate").toString());
				}else{
					cell.setCellValue("");
				}
				//pass expire date 
				cell = row.createCell(10);
				if(null !=renwalDetails.get("passport_expirydate")){
					Date date=null;
					try {
						date = (Date)formatter.parse(renwalDetails.get("passport_expirydate").toString());
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					String formated=formatter1.format(date);
					cell.setCellValue(formated.toString());
					
					//cell.setCellValue(renwalDetails.get("passport_expirydate").toString());
				}else{
					cell.setCellValue("");
				}
				
		//Visa Type  
		cell = row.createCell(11);
		if(null !=renwalDetails.get("visa_type")){
			cell.setCellValue(renwalDetails.get("visa_type").toString());
		}else{
			cell.setCellValue("");
		}
		//Classification
		cell = row.createCell(12);
		if(null !=renwalDetails.get("classification")){
			cell.setCellValue(renwalDetails.get("classification").toString());
		}else{
			cell.setCellValue("");
		}
		//category  
		cell = row.createCell(13);
		if(null!=renwalDetails.get("category")){
			String category=visaapplicationservice.getCategorybyName(Long.parseLong(renwalDetails.get("category").toString()));
			//System.out.println("CATEGORY IN VISA"+category);
		cell.setCellValue(category);
		}else{
			cell.setCellValue("");
		}
		
		cell=row.createCell(14);
		if(null !=renwalDetails.get("arrival_date")){
		//	DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
			String arival_date=renwalDetails.get("arrival_date").toString();
			Date date=null;
			try {
				date = (Date)formatter.parse(renwalDetails.get("arrival_date").toString());
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//System.out.println("CONVERTED DATE"+arival_date);
			String formated=formatter1.format(date);
			cell.setCellValue(formated.toString());
			//cell.setCellValue(applicant.getVisainfo().getExpiry_date().toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//duration
		cell = row.createCell(15);
		if(null!=renwalDetails.get("duration")){
			String dur="";
			Long duration=Long.parseLong(renwalDetails.get("duration").toString());
			Long type=Long.parseLong(renwalDetails.get("duration_type").toString());
			//System.out.println("DURATION IN VISA"+duration);
			if(duration==1){
				dur=duration+" Month";
			}
			else if(duration==12){
				dur=duration+" Months";
			}
			else if(duration > 12 && type ==0){
				//System.out.println("iside > 12 and type 00000000000000000000");
				Long split=duration/12;
				//System.out.println("split"+split);
				String string_temp = new Double(split).toString();
				String string_form = string_temp.substring(0,string_temp.indexOf('.'));
				//System.out.println("splitted value"+string_form);
					dur=string_form+" Year" ;
			}
			else if(duration > 12 && type ==1){
				//System.out.println("inside >12 and type 11111111111111111111");
				dur=duration+" Months";
			}
			else{
				dur=duration+" Months";
			}
			
		cell.setCellValue(dur);
		}else{
			cell.setCellValue("");
		}
		
		
	//	DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
		

		//Visa Issued Date
		cell = row.createCell(16);
		if(null !=renwalDetails.get("issued_date")){
			String issude_date;
		//	System.out.println("CONVERTED DATE"+issude_date);
			Date date=null;
			try {
				issude_date=renwalDetails.get("issued_date").toString();
				date = (Date)formatter.parse(renwalDetails.get("issued_date").toString());
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			String formated=formatter1.format(date);
			//System.out.println("FORMATED DATE"+formated);
			//System.out.println("SETTING DATE"+formated.toString());
			cell.setCellValue(formated.toString());
			//cell.setCellValue(applicant.getVisainfo().getIssued_date().toString());
		}
		else{
			cell.setCellValue("");
		}
		
		//Visa Expiry Date
		cell=row.createCell(17);
		if(null !=renwalDetails.get("expiry_date")){
			String expiry_date=renwalDetails.get("expiry_date").toString();
			Date date=null;
			try {
				date = (Date)formatter.parse(renwalDetails.get("expiry_date").toString());
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//System.out.println("CONVERTED DATE"+expiry_date);
			String formated=formatter1.format(date);
			cell.setCellValue(formated.toString());
			//cell.setCellValue(applicant.getVisainfo().getExpiry_date().toString());
		}
		else{
			cell.setCellValue("");
		}
	
		//Request submitted Date
		cell=row.createCell(18);
		if(null !=renwalDetails.get("create_date")){
			
			String create_date=renwalDetails.get("create_date").toString();
			//System.out.println("CONVERTED DATE "+create_date);
			Date date=null;
			try {
				date = (Date)formatter.parse(renwalDetails.get("create_date").toString());
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			String formated=formatter1.format(date);
			cell.setCellValue(formated.toString());
			
			//cell.setCellValue(applicant.getCreate_date().toString());
		}else{
			cell.setCellValue("");
		}
		
		//Sponsor Name
		cell=row.createCell(19);
		if(null !=renwalDetails.get("sponsor_name")){ 
			
			if(renwalDetails.get("sponsor_name").equals("Other")){
				cell.setCellValue(renwalDetails.get("sponsor_other").toString());   
			}
			else{
				cell.setCellValue(renwalDetails.get("sponsor_name").toString());
			}
			
		}
		else{
			cell.setCellValue("");
		}
		
		//Officer Name
		cell=row.createCell(20);  
		if(null !=renwalDetails.get("officer_name")){
			cell.setCellValue(renwalDetails.get("officer_name").toString());
		}else{
			cell.setCellValue("");
		}
		
		
	
		//Remarks
		
		cell=row.createCell(21);
		if(null !=renwalDetails.get("remarks")){
			//System.out.println("remarks"+renwalDetails.get("remarks"));
			cell.setCellValue(renwalDetails.get("remarks").toString());
		}
		else{
			cell.setCellValue("");
		}
		//status
		
		cell=row.createCell(22);
		if(null !=renwalDetails.get("status")){
			//cell.setCellValue(applicant.getStatus());
			System.out.println("inside status-1");
			st=renwalDetails.get("status").toString();
		
			System.out.println(st);
			if(st.equals("issued")){
//				System.out.println("inside issued first");
				 status="Issued";
			}
			else if(st.equals("renewed")){
//				System.out.println("inside renewed");
				status="Renewed";
			}
			
			else if(st.equals("check") || st.equals("re_check") ){       //re_invoiced    re_dirapproval2
//				System.out.println("inside check");
				status="Check Eligibility";
			}
			else if(st.equals("pending_approval1" ) || st.equals("re_pending_approval1")){
				status="Pending Initial Approval";
			}
			else if(st.equals("need_dtl_initial") || st.equals("re_need_dtl_initial")){
				status="Need Further Details";
			}
			else if(st.equals("need_dtl_final" ) || st.equals("re_need_dtl_final")){
				status="Need Further Details";
			}
			else if(st.equals("geninvoice") || st.equals("re_geninvoice")){
				status="Generate invoice";
			}
			else if(st.equals("invoiced") || st.equals("re_invoiced")){
				status="Invoiced";
			}
			else if(st.equals("cancelled") || st.equals("re_cancelled") ){
				status="Cancelled";
			}
			else if(st.equals("blacklisted") || st.equals("re_blacklisted")){
				status="Blacklisted";
			}
			else if(st.equals("pending_approval2") || st.equals("re_pending_approval2")){
				status="Pending Final Approval";
			}
			else if(st.equals("re_dirapproval2")){    
//				System.out.println("inside re_dirapproval2");
				status="Director Approval-2";
			}
			else if(st.equals("re_dirapproval1")){    
				status="Director Approval-1";
			}
			else if(st.equals("issue_visa")){
				status="Issue visa";
			}
			
			else if(st.equals("cancelled")){
				status="Cancelled";
			}
			else if(st.equals("not_eligible")){
				status="Not Eligible";
			}
			else if(st.equals("Rejected")){
				status="Rejected";
		    }
			else  {
				System.out.println("BBBB ::"+st);  //re_dirapproval1
				
			}
			
			 cell.setCellValue(status);
		}
		    else{
		    	System.out.println("AAAA");
		    	
			cell.setCellValue("TestDemo");
		    }
		
		cell=row.createCell(23);
//		System.out.println("$$$$$$$$$$"+renwalDetails.get("is_expired").toString());
		if(renwalDetails.get("is_expired").equals(0)){
			cell.setCellValue("Active");
		}else{
			cell.setCellValue("Expired");
		}
		
		
		//special fee
		
		//boolean is_special=applicant.getPaymentinfo().isIs_special_fee();
		
		
		
		
		//visa fee
		
		cell=row.createCell(24);
		
		//BigDecimal b=applicant.getPaymentinfo().getTotal_amount();
		if(null !=renwalDetails.get("pid")){
			if(renwalDetails.get("is_special_fee").equals(0)){ 
				cell.setCellValue("");
			}
			else
			{
				if(!renwalDetails.get("total_amount").toString().equals("") && !renwalDetails.get("total_amount").equals(null) && !renwalDetails.get("total_amount").toString().equals("0")){
					double total1= Double.parseDouble(renwalDetails.get("total_amount").toString());
//					System.out.println("visa amount"+total1);
					cell.setCellValue(total1);
				
				}
			}
		
		}else{
			cell.setCellValue("");
		}
		
		//processing fee
		cell=row.createCell(25);
		if(null !=renwalDetails.get("pid")&& renwalDetails.get("processing_fee")!=null){
		
	 
			if(!renwalDetails.get("processing_fee").toString().equals("") && renwalDetails.get("processing_fee")!=null && !renwalDetails.get("processing_fee").toString().equals("0")){
				double total1= Double.parseDouble(renwalDetails.get("processing_fee").toString());
//				System.out.println("process fee amount"+total1);
				cell.setCellValue(total1);
			
		}else {
			cell.setCellValue("");
		}
		
		}else{
			cell.setCellValue("");
		}
		
		//special fee
		cell=row.createCell(26);
		if(null !=renwalDetails.get("pid")&&renwalDetails.get("special_fee")!=null){
		if(!renwalDetails.get("special_fee").toString().equals("") && renwalDetails.get("special_fee")!=null && !renwalDetails.get("special_fee").toString().equals("0")){
			double total1= Double.parseDouble(renwalDetails.get("special_fee").toString());
//	//System.out.printlntem.out.println("process fee amount"+total1);
			cell.setCellValue(total1);
		}
		}else{
			cell.setCellValue("");
		}
		
		
		
		//Invoice number
		////System.out.println("inv"+applicant.getPaymentinfo().getInvoice_no());
		cell=row.createCell(27);
		if(null !=renwalDetails.get("pid")){      
		//	//System.out.println("payment Id is :"+applicant.getPaymentinfo().getId());
			if(renwalDetails.get("invoice_no") !=null && !renwalDetails.get("invoice_no").toString().equals("")){
				cell.setCellValue(renwalDetails.get("invoice_no").toString());
			}else{
				cell.setCellValue("");
			}
		}else{
			cell.setCellValue("");
		}
		if(null !=renwalDetails.get("invoice_no") && !renwalDetails.get("invoice_no").toString().equals("")){
			cell.setCellValue(renwalDetails.get("invoice_no").toString());
		}else{
			cell.setCellValue("");
		}
		
		//Time Taken
		
		cell=row.createCell(28);
		if(null !=renwalDetails.get("issued_date") && null !=renwalDetails.get("create_date")){
			    ////System.out.println("");
			//System.out.println("I####"+renwalDetails.get("issued_date").toString());
			//System.out.println("C####"+renwalDetails.get("create_date").toString());
			org.joda.time.format.DateTimeFormatter format = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss.s");
			LocalDate issue_date = new LocalDate().parse(renwalDetails.get("issued_date").toString(),format);
			LocalDate create_date=new LocalDate().parse(renwalDetails.get("create_date").toString(),format);
			
			
			long numberOfDays=  Days.daysBetween(
					issue_date,
					create_date).getDays();
            		// LocalDate.parse(renwalDetails.get("issued_date").toString()),
            		// LocalDate.parse(renwalDetails.get("create_date").toString())).getDays();
                    //new LocalDate(renwalDetails.get("issued_date").toString()).getTime(), 
                    //new LocalDate(renwalDetails.get("create_date").getTime())).getDays();
             Long dayss=Math.abs(numberOfDays);
             cell.setCellValue(dayss);
				}else
				{
			cell.setCellValue("");
		}
		cell=row.createCell(29);
		if(null !=renwalDetails.get("create_date")){
			String expiry_date=renwalDetails.get("create_date").toString();
			Date date=null;
			try {
				date = (Date)formatter.parse(renwalDetails.get("create_date").toString());
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//System.out.println("CONVERTED DATE"+expiry_date);
			String formated=formatter1.format(date);
			cell.setCellValue(formated.toString());
			//cell.setCellValue(applicant.getVisainfo().getExpiry_date().toString());
		}
		else{
			cell.setCellValue("");
		}
	
		if(null !=renwalDetails.get("remark_details")) {
			ArrayList<LinkedHashMap<String, String>> 	data =	this.remarkToMap(renwalDetails.get("remark_details").toString());
			for(LinkedHashMap<String, String> entry :data) {
				//System.out.println("Status:::::::::::::"+entry.get("Status"));
			if(null!=entry.get("Status")) {
				String satus=entry.get("Status").replaceAll("[\\n\\r\\t\' ']+", "");
				
				if(satus.equalsIgnoreCase("ApplyNew") ||satus.equalsIgnoreCase("ApplyRenewal")) {
					cell=row.createCell(30);
					cell.setCellValue(entry.get("date"));
					//System.out.println("Date########"+entry.get("date"));
				}
				else if(satus.equalsIgnoreCase("CheckEligibility")) {
					cell=row.createCell(31);
					cell.setCellValue(entry.get("date"));
					//System.out.println("Date########"+entry.get("date"));
				}
				else if(satus.equalsIgnoreCase("PendingInitialApproval")) {
					cell=row.createCell(32);
					cell.setCellValue(entry.get("date"));
					//System.out.println("Date########"+entry.get("date"));
				}
				else if(satus.equalsIgnoreCase("GenerateInvoice")) {
					cell=row.createCell(33);
					cell.setCellValue(entry.get("date"));
					//System.out.println("Date########"+entry.get("date"));
				}
				else if(satus.equalsIgnoreCase("Invoiced")) {
					cell=row.createCell(34);
					cell.setCellValue(entry.get("date"));
					//System.out.println("Date########"+entry.get("date"));
				}
				else if(satus.equalsIgnoreCase("PendingFinalApproval")) {
					cell=row.createCell(35);
					cell.setCellValue(entry.get("date"));
					//System.out.println("Date########"+entry.get("date"));
				}
				else if(satus.equalsIgnoreCase("IssueVisa")||satus.equalsIgnoreCase("IssueRenewal")) {
					cell=row.createCell(36);
					cell.setCellValue(entry.get("date"));
					//System.out.println("Date########"+entry.get("date"));
				}

			}

			}
		}
	
		cell=row.createCell(37);
		if(null !=renwalDetails.get("remark_details")) {
			cell.setCellValue(renwalDetails.get("remark_details").toString());
		}
		else {
			cell.setCellValue("");
		}

}

 public ArrayList<LinkedHashMap<String, String>> remarkToMap(String Remark) {
		ArrayList<LinkedHashMap<String, String>> lisataData= new ArrayList<LinkedHashMap<String, String>>();
		LinkedHashMap<String, String> 	data=null;
		
		try {
		String array[]= Remark.toString().split("\\r?\\n"); 
		//System.out.println("Arrayleghth:::"+array.length);
	 for(int i = array.length-1; i >= 0; i--) {
		 if(array[i].toString().contains("Officer:")) {
		 data=new LinkedHashMap<String, String>();
		 //array[i]="Officer:"+array[i];
		 array[i]= array[i].replaceAll(",Status", "-Status");
		 if(i==array.length-1) {
			 array[i]= array[i].replaceAll("Date:", "- Date: ");
		 }
         //System.out.println("Str["+i+"]:"+array[i]);
         String arry2[]=array[i].toString().split("-");
         for (int j=0; j < arry2.length; j++) {
	            //System.out.println("String["+j+"]:"+arry2[j]);
	            String array3[]= StringUtils.split(arry2[j], ":"); 
	            if(array3!=null) {
	            //System.out.println("###>>"+ array3[0]+" : "+array3[1] );
	            data.put(array3[0].toString(), array3[1].toString());
	            if(array3[0].equals(" Date")) {
	           String date[]= 	array3[1].toString().split(",");
	    //System.out.println("input date::::::::::"+date[1].toString());
		org.joda.time.format.DateTimeFormatter format8 = DateTimeFormat.forPattern(" MMM dd yyyy");
		LocalDate datee=new LocalDate().parse(date[1].toString(),format8);

		DateTimeFormatter formatterout = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
		  Date dateee = java.sql.Date.valueOf(datee.toString());
		//System.out.println("AAAAAAAAAAAAAAA"+datee);
		data.put("date", new SimpleDateFormat("dd-MMM-yyyy").format(dateee).toString());
	            }
	            }
         }
         lisataData.add(data);
     }
 }}catch (Exception e) {
		System.out.println(">>>>>>>>>>>>>"+e.getMessage());}
	return lisataData;
 }
 
@Override
public List<RenewalInfo> getApplicantInfosByCountry(Date d1, Date d2) {
	// TODO Auto-generated method stub
	//return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class).add(Restrictions.between("issued_date", d1, d2)).addOrder(Order.desc("id")).list();
	
	Session session=sessionFactory.getCurrentSession();
	/*Criteria criteria = session.createCriteria(ApplicantInfo.class);
	criteria.setFetchMode("VisaInfo", FetchMode.JOIN).add(Restrictions.between("issued_date", d1, d2));
			*/
	System.out.println("DATE1:::"+d1);
	System.out.println("DATE2:::"+d2);

	String argTime1 = "00:00:00";
	String argTime2 = "23:59:59"; //9 AM - 24 hour format :- Set your time.
	//String dateTime = sdf.format(argDate) + " " + argTime;
	
	//DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
	/*SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
	String date1=formatter2.format(d1)+ " " + argTime1;
    String date2=formatter2.format(d2)+ " " + argTime2;
    System.out.println("DATE!::"+date1+"  DATE@::"+date2);*/
    
   
    Date dd1=d2;
    Date newDate = new Date(dd1.getTime() + TimeUnit.HOURS.toMillis(23) + TimeUnit.MINUTES.toMillis(59)+TimeUnit.SECONDS.toMillis(59)); // Adds 2 hours

    System.out.println("new value of d2:::"+newDate);
    Long[] ids=new Long[11];
    ids[0]=(long) 22;
    ids[1]=(long) 23;
    ids[2]=(long) 24;
    ids[3]=(long) 25;
    ids[4]=(long) 26;
    ids[5]=(long) 27;
    ids[6]=(long) 28;
    ids[7]=(long) 29;
    ids[8]=(long) 30;
    ids[9]=(long) 31;
    ids[10]=(long) 32;
    
    Object[] c=new Object[1];
    c[0]="USA";
    
	Criteria cr1=session.createCriteria(RenewalInfo.class);
	Criteria cr3=  cr1.createCriteria("passport_id").add(Restrictions.in("nationality",c));
			// .add(Restrictions.between("create_date", d1, newDate))
	Criteria cr2=cr1.createCriteria("visainfo")
            .add(Restrictions.between("issued_date", d1, newDate))
            .add(Restrictions.in("category", ids));
	
	
	List<RenewalInfo> list = cr1.list();
	return list;			
}


 

}
