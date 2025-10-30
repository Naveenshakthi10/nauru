package com.nauru.visa.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.ArrivalHelper;
import com.nauru.visa.models.BlacklIstedInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DeportedInfo;
import com.nauru.visa.models.OverStayedInfo;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.TravelBanInfo;

@Transactional
public interface ReportsService {
	
	public String prepareIssuanceExcel(List<ApplicantInfo> applicants, String excelPath);
	
	public String prepareRenewalExcel(List<RenewalInfo> renewal, String excelPath);
	
	public String prepareReevidenceExcel(List<ReevidenceInfo> rev , String excelPath);
	
	public String prepareBlacklistedExcel(List<BlacklIstedInfo> black,String excelPath);
	
	public String prepareDeportedExcel(List<DeportedInfo> deport,String excelPath);
	
	public String prepareTravelBanedExcel(List<TravelBanInfo> travel,String excelPath);
	
	public String prepareCancelledExcel(List<CancelInfo> cancel,String excelPath);
	
	public String prepareIssuancePaymentedExcel(List<ApplicantInfo> applicant , String excelPath);

    public String prepareRenewalPaymentedExcel(List<RenewalInfo> renewal , String excelPath);
	
	public String prepareReevidencePaymentedExcel(List<ReevidenceInfo> reevidence , String excelPath);

	public String 	prepareArrivalByFlightExcel(List<PassengerInfo> arrivalbyflight , String excelPath);

	public String prepareAllArrivalDepartureExcel(List<PassengerInfo> arrivalbyflight, String excelPath);

	public String prepareOverallRenewReportExcel(List<Map<String,Object>> renewalInfo,String excelpath);
	
	public List<RenewalInfo> getRenewalInfos();
	
	public List<ReevidenceInfo> getReevidenceInfos();
	
	public List<CancelInfo> getCancelInfos();
	//report by date
	public List<ApplicantInfo> getApplicantInfosByDate(Date d1,Date d2);
	
	public List<ApplicantInfo> getOverallReportByDate(Date d1,Date d2);
	
	public List<Map<String,Object>> getOverallReportByDateRenew(Date d1,Date d2);
	
	public List<Map<String,Object>> getOverallReportByDateNewApp(Date d1,Date d2);
	
	public List<RenewalInfo> getRenewalInfosByDate(Date d1,Date d2);
	
	public List<CancelInfo> getCanelInfosByDate(Date d1, Date d2);
	
    public List<ReevidenceInfo> getReevidenceInfosByDate(Date d1,Date d2);
	
	public List<BlacklIstedInfo> getBlacklistedInfosByDate(Date d1,Date d2);
	
	public List<DeportedInfo> getDeportedInfosByDate(Date d1,Date d2);
	
	public List<TravelBanInfo> getTravelbanInfosByDate(Date d1,Date d2);
	
	public List<ApplicantInfo> listbydate_visa_payment(Date d1,Date d2);
	
    public List<RenewalInfo> renewal_fee_report(Date d1,Date d2);
	
	public List<ReevidenceInfo> reevidencefee_fee_report(Date d1,Date d2);
	
	public List<ApplicantInfo> active_processed_visa(Date d1,Date d2);
	

	//only flight
	public List<PassengerInfo> getAllArrivalsbydateFlight(String flightno);
	
	//d1,d2,flight
	public ArrayList<PassengerInfo> getAllArrivalsbydate(Date d1,Date d2,String fn);

	
	public ArrayList<ArrivalHelper> getAllArrivalsbydateFlight1(String flightno);
	
	public ArrayList<PassengerInfo> getAllArrivalsbydate(Date d1, Date d2);
	
	//outgoing
	public ArrayList<PassengerInfo> getAllDeparturebbydate(Date d1,Date d2);

	
	//all arrival and departure with date
	public ArrayList<PassengerInfo> getAllArrivalandDeparturebydate(Date d1,Date d2);
		
	//all arrival and departure current date
	public List<PassengerInfo> getAllArrivalandDeparturebyCurrentdate();

	public List<String> getsponsorBypassId(Long id);
	
	public List<String> getsponsorotherBypassId(Long id);
	
	
	//Overstayer
	public List<OverStayedInfo> getOverStayedInfoByDate(Date d1,Date d2);
	public String prepareOverstayerExcel(List<OverStayedInfo> overstayer , String excelPath);
	public List<Date> getarrivaldate(Long id);
	
	//Potential Overstayer
	public String preparePotentialOverstayerExcel(List<OverStayedInfo> overstayer , String excelPath);
	
	public List<OverStayedInfo> checkPotentialOverStayed();
	public List<RenewalInfo> getApplicantInfosByCountry(Date d1, Date d2);
	


	









	

}
