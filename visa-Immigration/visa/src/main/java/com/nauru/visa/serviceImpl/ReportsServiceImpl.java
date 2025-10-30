package com.nauru.visa.serviceImpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.visa.dao.ReportsDao;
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
import com.nauru.visa.service.ReportsService;

@Service("ReportsService")
public class ReportsServiceImpl implements ReportsService {
	
	@Autowired
	public ReportsDao reportsDao;

	@Override
	public String prepareIssuanceExcel(List<ApplicantInfo> applicants,
			String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareIssuanceExcel(applicants, excelPath);
	}

	@Override
	public String prepareRenewalExcel(List<RenewalInfo> renewal, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareRenewalExcel(renewal, excelPath);
	}

	@Override
	public String prepareReevidenceExcel(List<ReevidenceInfo> rev, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareReevidenceExcel(rev, excelPath);
	}

	@Override
	public List<RenewalInfo> getRenewalInfos() {
		// TODO Auto-generated method stub
		return reportsDao.getRenewalInfos();
	}

	@Override
	public List<ReevidenceInfo> getReevidenceInfos() {
		// TODO Auto-generated method stub
		return reportsDao.getReevidenceInfos();
	}

	@Override
	public String prepareBlacklistedExcel(List<BlacklIstedInfo> black, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareBlacklistedExcel(black, excelPath);
	}

	@Override
	public String prepareDeportedExcel(List<DeportedInfo> deport, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareDeportedExcel(deport, excelPath);
	}

	@Override
	public String prepareTravelBanedExcel(List<TravelBanInfo> travel, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareTravelBanedExcel(travel, excelPath);
	}

	@Override
	public String prepareCancelledExcel(List<CancelInfo> cancel, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareCancelledExcel(cancel, excelPath);
	}

	@Override
	public List<CancelInfo> getCancelInfos() {
		// TODO Auto-generated method stub
		return reportsDao.getCancelInfos();
	}

	@Override
	public List<ApplicantInfo> getApplicantInfosByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getApplicantInfosByDate(d1, d2);
	}

	@Override
	public List<RenewalInfo> getRenewalInfosByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getRenewalInfosByDate(d1, d2);
	}

	@Override
	public List<CancelInfo> getCanelInfosByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getCanelInfosByDate(d1, d2);
	}

	@Override
	public List<ReevidenceInfo> getReevidenceInfosByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getReevidenceInfosByDate(d1, d2);
	}

	@Override
	public List<BlacklIstedInfo> getBlacklistedInfosByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getBlacklistedInfosByDate(d1, d2);
	}

	@Override
	public List<DeportedInfo> getDeportedInfosByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getDeportedInfosByDate(d1, d2);
	}

	@Override
	public List<TravelBanInfo> getTravelbanInfosByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getTravelbanInfosByDate(d1, d2);
	}

	@Override
	public List<ApplicantInfo> listbydate_visa_payment(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.listbydate_visa_payment(d1, d2);
	}

	@Override
	public String prepareIssuancePaymentedExcel(List<ApplicantInfo> applicant, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareIssuancePaymentedExcel(applicant, excelPath);
	}

	@Override
	public List<ApplicantInfo> active_processed_visa(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.active_processed_visa(d1, d2);
	}

	@Override
	public List<RenewalInfo> renewal_fee_report(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.renewal_fee_report(d1, d2);
	}

	@Override
	public List<ReevidenceInfo> reevidencefee_fee_report(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.reevidencefee_fee_report(d1, d2);
	}

	@Override
	public String prepareRenewalPaymentedExcel(List<RenewalInfo> renewal, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareRenewalPaymentedExcel(renewal, excelPath);
	}

	@Override
	public String prepareReevidencePaymentedExcel(List<ReevidenceInfo> reevidence, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareReevidencePaymentedExcel(reevidence, excelPath);
	}

	@Override
	public List<PassengerInfo> getAllArrivalsbydateFlight(String flightno) {
		// TODO Auto-generated method stub
		return reportsDao.getAllArrivalsbydateFlight(flightno);
	}

	@Override
	public List<String> getsponsorBypassId(Long id) {
		// TODO Auto-generated method stub
		return reportsDao.getsponsorBypassId(id);
	}

	@Override
	public String prepareArrivalByFlightExcel(List<PassengerInfo> arrivalbyflight, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareArrivalByFlightExcel(arrivalbyflight, excelPath);
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivalsbydateFlight1(String flightno) {
		// TODO Auto-generated method stub
		return reportsDao.getAllArrivalsbydateFlight1(flightno);
	}

	@Override
	public ArrayList<PassengerInfo> getAllArrivalsbydate(Date d1, Date d2, String fn) {
		// TODO Auto-generated method stub
		return reportsDao.getAllArrivalsbydate(d1, d2, fn);
	}

	@Override
	public ArrayList<PassengerInfo> getAllArrivalsbydate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getAllArrivalsbydate(d1, d2);
	}

	@Override
	public ArrayList<PassengerInfo> getAllDeparturebbydate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getAllDeparturebbydate(d1, d2);
	}

	@Override
	public List<String> getsponsorotherBypassId(Long id) {
		// TODO Auto-generated method stub
		return reportsDao.getsponsorotherBypassId(id);
	}

	@Override

	public List<OverStayedInfo> getOverStayedInfoByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getOverStayedInfoByDate(d1, d2);
	}

	@Override
	public String prepareOverstayerExcel(List<OverStayedInfo> overstayer, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareOverstayerExcel(overstayer, excelPath);
	}

	@Override
	public List<Date> getarrivaldate(Long id) {
		// TODO Auto-generated method stub
		return reportsDao.getarrivaldate(id);
	}

	@Override
	public String preparePotentialOverstayerExcel(List<OverStayedInfo> overstayer, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.preparePotentialOverstayerExcel(overstayer, excelPath);
	}

	public ArrayList<PassengerInfo> getAllArrivalandDeparturebydate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getAllArrivalandDeparturebydate(d1, d2);
	}

	@Override
	public List<PassengerInfo> getAllArrivalandDeparturebyCurrentdate() {
		// TODO Auto-generated method stub
		return reportsDao.getAllArrivalandDeparturebyCurrentdate();
	}

	@Override
	public String prepareAllArrivalDepartureExcel(List<PassengerInfo> arrivalbyflight, String excelPath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareAllArrivalDepartureExcel(arrivalbyflight, excelPath);

	}

	@Override
	public List<OverStayedInfo> checkPotentialOverStayed() {
		// TODO Auto-generated method stub
		return reportsDao.checkPotentialOverStayed();
	}

	@Override
	public List<ApplicantInfo> getOverallReportByDate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getOverallNewApplicationByDate(d1, d2) ;
	}

	@Override
	public List<Map<String,Object>> getOverallReportByDateRenew(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getOverallNewApplicationByDateRenew(d1, d2);
	}

	@Override
	public String prepareOverallRenewReportExcel(List<Map<String,Object>> renewalInfo, String excelpath) {
		// TODO Auto-generated method stub
		return reportsDao.prepareOverallRenewReportExcel(renewalInfo, excelpath);
	}

	@Override
	public List<Map<String, Object>> getOverallReportByDateNewApp(Date d1, Date d2) {
		// TODO Auto-generated method stub
		return reportsDao.getOverallReportByDateNewApp(d1, d2);
	}
	@Override
	public List<RenewalInfo> getApplicantInfosByCountry(Date d1, Date d2){
		return reportsDao.getApplicantInfosByCountry(d1, d2);
	}

	
	
	
}
