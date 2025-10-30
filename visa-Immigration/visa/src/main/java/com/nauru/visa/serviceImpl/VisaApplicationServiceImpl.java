package com.nauru.visa.serviceImpl;

import java.lang.reflect.Array;
import java.util.Date;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.sym.Name;
import com.nauru.visa.dao.VisaApplicationDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.VisaApplicationService;

@Service("VisaApplicationService")
@Transactional
public class VisaApplicationServiceImpl implements VisaApplicationService {

	@Autowired
	private VisaApplicationDao visaapplicationdao;

	public void setVisaapplicationdao(VisaApplicationDao visaapplicationdao) {
		this.visaapplicationdao = visaapplicationdao;
	}

	@Override
	@Transactional
	public Long saveVisaApplication(ApplicantInfo applicant) {
		// TODO Auto-generated method stub
		return visaapplicationdao.saveVisaApplication(applicant);
	}

	@Override
	public List<ApplicantInfo> getApplicantInfos() {
		// TODO Auto-generated method stub
		return visaapplicationdao.getApplicantInfos();
	}

	@Override
	/*
	 * public List<ApplicantInfo> getApplicantInfos_bystatus(List<ApplicantInfo>
	 * applicant, String status)
	 */
	public List<ApplicantInfo> getApplicantInfos_bystatus(List<ApplicantInfo> applicant, String status) {

		// TODO Auto-generated method stub
		// String[] status1 =
		// {"issued","pending_approval1","renewal","check","geninvoice","invoiced","pending_approval2","need_dtl_initial","need_dtl_final","issue_visa","cancelled","disapproved"};
		List<ApplicantInfo> apps = new ArrayList<ApplicantInfo>();

		for (ApplicantInfo applicantInfo : applicant) {
			// System.out.println(applicantInfo.getEmail());
			if (status.trim().equals("issued")) {
				System.out.println("inside if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("need_dtl_final")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("invoiced")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("pending_approval1")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("renewal")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("check")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("geninvoice")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("pending_approval2")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("need_dtl_initial")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("issue_visa")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("cancelled")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("disapproved")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else if (status.trim().equals("Rejected")) {
				System.out.println("inside else if:" + status);
				if (Arrays.asList(status).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);

				}
			}

			else {
				apps.add(applicantInfo);
			}

		}
		return apps;
	}
	/*
	 * @Override public List<ApplicantInfo> getApplicantInfos_bystatus(String
	 * status) { // TODO Auto-generated method stub return
	 * visaapplicationdao.getApplicantInfos_bystatus(status); }
	 */

	@Override
	public ApplicantInfo getapplicant(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getApplicant(id);
	}

	@Override
	public Long updateApplicant(ApplicantInfo applicant) {
		// TODO Auto-generated method stub

		return visaapplicationdao.updateApplicant(applicant);

	}

	@Override
	public List<ApplicantInfo> sortByRole(List<ApplicantInfo> applicant, String role_name) {
		// TODO Auto-generated method stub
		String[] director = { "pending_approval2", "pending_approval1", "renewal" };
		List<ApplicantInfo> apps = new ArrayList<ApplicantInfo>();

		for (ApplicantInfo applicantInfo : applicant) {
			// System.out.println(applicantInfo.getEmail());
			if (role_name.equals("director")) {
				if (Arrays.asList(director).contains(applicantInfo.getStatus())) {
					apps.add(applicantInfo);
				}

			}

			if (role_name.equals("clerk")) {
				if (Arrays.asList(director).contains(applicantInfo.getStatus())) {
					// apps.add(applicantInfo);
				} else {
					apps.add(applicantInfo);
				}

			}

		}
		return apps;
	}

	@Override
	public List<ApplicantInfo> getViewhist(String passport, Long revid) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getViewhist(passport, revid);
	}

	@Override
	public List<ApplicantInfo> getdetails(String passport) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getdetails(passport);
	}

	@Override
	public List<ApplicantInfo> search(String visano) {
		// TODO Auto-generated method stub
		return visaapplicationdao.search(visano);
	}

	@Override
	public String visaTypeName(Long id) {
		// TODO Auto-generated method stub
		/*********************************************
		 * The above function retuns the visa Type Name by id;
		 * 
		 */
		String name;
		if (id == 1) {

			name = "Business";

		} else if (id == 2) {
			name = "Education";

		} else if (id == 3) {

			name = "Residence";

		} else if (id == 4) {

			name = "Visit";
		} else {

			name = "Others";

		}
		return name;
	}

	public List<DocumentsInfo> getAllDocuments(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getAllDocuments(id);
	}

	@Override
	public void saveDocuments(List<DocumentsInfo> documents) {
		// TODO Auto-generated method stub
		visaapplicationdao.saveDocuments(documents);

	}

	@Override
	public boolean deleteDocuments(Long id) {
		// TODO Auto-generated method stub

		return visaapplicationdao.deleteDocuments(id);

	}

	@Override
	public void updateStatus(Long id) {
		// TODO Auto-generated method

		visaapplicationdao.updateStatus(id);

	}

	@Override
	public List<ApplicantInfo> getApplicantInfos_byofficer(String officer) {
		// TODO Auto-generated method stub
		List<ApplicantInfo> apps = new ArrayList<ApplicantInfo>();

		/*
		 * ApplicantInfo applicant= (ApplicantInfo)
		 * visaapplicationdao.getApplicantInfos_byofficer(officer); apps.add(applicant);
		 */

		return visaapplicationdao.getApplicantInfos_byofficer(officer);

	}

	@Override
	public boolean checkpassexit(String pass) {
		// TODO Auto-generated method stub
		return visaapplicationdao.CheckPassportNoExit(pass);
	}

	@Override
	public List<ApplicantInfo> getPassdetails(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getdetailsofpass(id);
	}

	@Override
	public List<Long> getdetailsofReevidencing(String pass) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getdetailsofReevidencing(pass);
	}

	@Override
	public List<PassportInfo> getDetailsofPassport(String pass) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getDetailsofPassport(pass);
	}

	@Override
	public PassportInfo getRevidofPass(String pass) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getRevidofPass(pass);
	}

	@Override
	public List<ApplicantInfo> getViewhist(String passport) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getViewhist(passport);
	}

	@Override
	public List<ApplicantInfo> ggetdetailsofpassById(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getdetailsofpassById(id);
	}

	@Override
	public List<ApplicantInfo> getViewHistory(String pass) {

		// TODO Auto-generated method stub

		return visaapplicationdao.getViewHistory(pass);

	}

	@Override
	public List<VisaTypeInfo> DistinctVisaType() {
		// TODO Auto-generated method stub
		return visaapplicationdao.DistinctVisaType();
	}

	@Override
	public List<VisaTypeInfo> getVisaType(String visa_type, String classification) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getVisaType(visa_type, classification);
	}

	@Override
	public String getCategorybyName(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getCategorybyName(id);
	}

	@Override
	public VisaTypeInfo getvisatypebyId(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getvisatypebyId(id);
	}

	@Override
	public List<ApplicantInfo> listpagination(Integer offset, Integer maxResults) {
		return visaapplicationdao.list(offset, maxResults);
	}

	@Override
	public Long countpagination() {
		return visaapplicationdao.count();
	}

	@Override
	public List<ApplicantInfo> getApplicantInfos_bystatus_pagination(String status, Integer offset,
			Integer maxResults) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getApplicantInfos_bystatus_pagination(status, offset, maxResults);
	}

	@Override
	public Long count_of_status(String status) {
		// TODO Auto-generated method stub
		return visaapplicationdao.count_of_status(status);
	}

	@Override
	public List<ApplicantInfo> listbydate(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		return visaapplicationdao.listbydate(offset, maxResults, d1, d2);
	}

	@Override
	public TemplatesInfo getTemplatebyName(String template_name) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getTemplatebyName(template_name);
	}

	@Override
	public String prepareVisaLetter(String template, Long passport_id, Long visa_id, String visa_no, String issued_date,
			String expiry_date, String sponsor) {
		// TODO Auto-generated method stub
		return visaapplicationdao.prepareVisaLetter(template, passport_id, visa_id, visa_no, issued_date, expiry_date,
				sponsor);
	}

	@Override
	public List<ApplicantInfo> listbydate_visa_payment(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		return visaapplicationdao.listbydate_visa_payment(offset, maxResults, d1, d2);
	}

	@Override
	public List<PassportInfo> listbydate_blacklist(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		return visaapplicationdao.listbydate_blacklist(offset, maxResults, d1, d2);
	}

	@Override
	public String prepareInvoiceTemplate(String template, ApplicantInfo app, String in_type) {
		// TODO Auto-generated method stub
		return visaapplicationdao.prepareInvoiceTemplate(template, app, in_type);
	}

	@Override
	public Long updateVisaInfo(VisaInfo visa) {
		// TODO Auto-generated method stub
		return visaapplicationdao.updateVisaInfo(visa);
	}

	@Override
	public String prepareRenewalVisaLetter(String template, Long passport_id, Long visa_id, String issued_date,
			String expiry_date) {
		// TODO Auto-generated method stub
		return visaapplicationdao.prepareRenewalVisaLetter(template, passport_id, visa_id, issued_date, expiry_date);
	}

	@Override
	public List<PassportInfo> listbydate_reject(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		return visaapplicationdao.listbydate_reject(offset, maxResults, d1, d2);
	}

	@Override
	public List<PassportInfo> listbydate_reject(Integer offset, Integer maxResults, Date d1, Date d2,
			String flight_no) {
		// TODO Auto-generated method stub
		return visaapplicationdao.listbydate_reject(offset, maxResults, d1, d2, flight_no);
	}

	@Override
	public List<PassportInfo> listbydate_reject_num(Integer offset, Integer maxResults, String flight_no) {
		// TODO Auto-generated method stub
		return visaapplicationdao.listbydate_reject_num(offset, maxResults, flight_no);
	}

	@Override
	public List<Flight_info> getallFlightsIncoming() {
		// TODO Auto-generated method stub
		return visaapplicationdao.getallFlightsIncoming();
	}

	@Override
	public List<Flight_info> getallFlightsOutcoming() {
		// TODO Auto-generated method stub
		return visaapplicationdao.getallFlightsOutcoming();
	}

	@Override
	public long getPreviousPassId(String passno) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getPreviousPassId(passno);
	}

	@Override
	public String prepareReevidenceInvoiceTemplate(String template, ReevidenceInfo reev, ApplicantInfo appp) {
		// TODO Auto-generated method stub
		return visaapplicationdao.prepareReevidenceInvoiceTemplate(template, reev, appp);
	}

	@Override
	public Integer getpaymentId(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getpaymentId(id);
	}

	@Override
	public TemplatesInfo getTemplatebyId(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getTemplatebyId(id);
	}

	/*
	 * @Override public List<Long> getdetailsofReevidencing(String pass) { // TODO
	 * Auto-generated method stub
	 * 
	 * return visaapplicationdao.getdetailsofReevidencing(pass); }
	 * 
	 */

	@Override
	public Long SavePassport(PassportInfo passport) {
		// TODO Auto-generated method stub
		return visaapplicationdao.SavePassport(passport);
	}

	@Override
	public List<VisaTypeInfo> getVisaType(String visa_type) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getVisaclassification(visa_type);
	}

	@Override
	public Long getVisaIdByappid(Long appid) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getVisaIdByappid(appid);
	}

	@Override
	public List<ReevidenceInfo> listbydate_reevidence_payment(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		return visaapplicationdao.listbydate_reevidence_payment(offset, maxResults, d1, d2);
	}

	@Override
	public void setApplicantExpired() {
		// TODO Auto-generated method stub
		visaapplicationdao.setApplicantExpired();

	}

	@Override
	public List<ApplicantInfo> getApplicantInfos_byofficer_pagination(String officer, Integer offset,
			Integer maxResults) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getApplicantInfos_byofficer_pagination(officer, offset, maxResults);
	}

	@Override
	public Long count_of_officer(String officer) {
		// TODO Auto-generated method stub
		return visaapplicationdao.count_of_officer(officer);
	}

	@Override
	public List<ApplicantInfo> getView_Reevidence_Passport_History(String passport) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getView_Reevidence_Passport_History(passport);
	}

	@Override
	public VisaInfo visadetails(Long visaid) {
		// TODO Auto-generated method stub
		return visaapplicationdao.visadetails(visaid);
	}

	@Override
	public List<PassportInfo> getPassportHistory(String passport_num) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getPassportHistory(passport_num);
	}

	@Override
	public String renewPrepareVisaLetter(String template, Long passport_id, Long visa_id, Long applicant_id,
			String issued_date, String expiry_date, String visa_num) {
		// TODO Auto-generated method stub
		return visaapplicationdao.renewPrepareVisaLetter(template, passport_id, visa_id, applicant_id, issued_date,
				expiry_date, visa_num);
	}

	@Override
	public Long getCancelIdByVisaid(Long visa_id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getCancelIdByVisaid(visa_id);
	}

	@Override
	public Integer getReevidencepaymentId(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getReevidencepaymentId(id);
	}

	@Override
	public Long getCountofIssuedVisa(String visatype, String classification) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getCountofIssuedVisa(visatype, classification);
	}

	@Override
	public Long getCountofRenewedVisa(String visatype, String classification) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getCountofRenewedVisa(visatype, classification);
	}

	@Override
	public Long getCountofInvoicedinIssued() {
		// TODO Auto-generated method stub
		return visaapplicationdao.getCountofInvoicedinIssued();
	}

	@Override
	public Long getCountofInvoicedinIssued2(String visatype, String classification) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getCountofInvoicedinIssued2(visatype, classification);
	}

	@Override
	public Long getCountofInvoicedinRenewed2(String visatype, String classification) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getCountofInvoicedinRenewed2(visatype, classification);
	}

	@Override
	public List<ApplicantInfo> CheckActiveVisa(String passno) {
		// TODO Auto-generated method stub
		return visaapplicationdao.CheckActiveVisa(passno);
	}

	@Override
	public boolean checkVisanoExists(String visano) {
		// TODO Auto-generated method stub

		return visaapplicationdao.checkVisanoExists(visano);
	}

	@Override
	public int updateSequences(String visaType, String classification, String sequenceType) {
		// TODO Auto-generated method stub
		return visaapplicationdao.updateSequences(visaType, classification, sequenceType);
	}

	@Override
	public boolean checkInvoiceExists(String invoiceNo) {
		// TODO Auto-generated method stub
		return visaapplicationdao.checkInvoiceExists(invoiceNo);
	}

	@Override
	public int isInvoicedIssuance(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.isInvoicedIssuance(id);
	}

	@Override
	public int isInvoicedRenewal(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.isInvoicedRenewal(id);
	}

	@Override
	public int isInvoicedReevidence(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.isInvoicedReevidence(id);
	}

	@Override
	public List<ApplicantInfo> getApplicantSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getApplicantSearchResult(searchValue, filterBy);
	}

	@Override
	public boolean deleteReceipt(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.deleteReceipt(id);
	}

	@Override
	public void checkOverStayed() {
		// TODO Auto-generated method stub
		visaapplicationdao.checkOverStayed();

	}

	@Override
	public List<ApplicantInfo> getInProgressVisa(Long passid) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getInProgressVisa(passid);
	}

	@Override
	public List<ApplicantInfo> getApplicantInfos_byofficerAndStaus_pagination(String officer, String status,
			Integer offset, Integer maxResults) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getApplicantInfos_byofficerAndStaus_pagination(officer, status, offset, maxResults);
	}

	@Override
	public Long count_of_officer_and_status(String status, String officer) {
		// TODO Auto-generated method stub
		return visaapplicationdao.count_of_officer_and_status(status, officer);
	}

	@Override
	public RenewalInfo getRenewalbyApplicantId(Long id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getRenewalbyApplicantId(id);
	}

	@Override
	public void saveExistingVisaLetterIssuance() {
		// TODO Auto-generated method stub
		visaapplicationdao.saveExistingVisaLetterIssuance();

	}

	@Override
	public RenewalInfo setSponsorToRenewal() {
		// TODO Auto-generated method stub
		return visaapplicationdao.setSponsorToRenewal();
	}

	@Override
	public void saveExistingReevidenceLetter() {
		// TODO Auto-generated method stub
		visaapplicationdao.saveExistingReevidenceLetter();

	}

	@Override
	public List<PaymentInfo> setinvoice() {
		// TODO Auto-generated method stub
		return visaapplicationdao.setinvoice();
	}

	@Override
	public void updatePaymentinfo(PaymentInfo pay) {
		// TODO Auto-generated method stub
		visaapplicationdao.updatePaymentinfo(pay);

	}

	@Override
	public void saveExistingVisaLetterRenewal() {
		// TODO Auto-generated method stub
		visaapplicationdao.saveExistingVisaLetterRenewal();
	}

	@Override
	public List<RenewalInfo> CheckstatusOfRenewal(int id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.CheckstatusOfRenewal(id);

	}

	@Override
	public List<CancelInfo> CheckstatusOfCancel(int id) {
		// TODO Auto-generated method stub

		return visaapplicationdao.CheckstatusOfCancel(id);

	}

	@Override
	public List<ReevidenceInfo> CheckstatusOfReevidence(int id) {
		// TODO Auto-generated method stub
		return visaapplicationdao.CheckstatusOfReevidence(id);
	}

	@Override
	public void SetExpiredVisa() {
		// TODO Auto-generated method stub
		visaapplicationdao.SetExpiredVisa();

	}

	@Override
	public List<RenewalInfo> getInProgressRenewVisa(Long passid) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getInProgressRenewVisa(passid);
	}

	@Override
	public List<CancelInfo> getInProgressCancelVisa(Long passid) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getInProgressCancelVisa(passid);
	}

	@Override
	public List<ReevidenceInfo> getInProgressReevidanceVisa(Long passid) {
		// TODO Auto-generated method stub
		return visaapplicationdao.getInProgressReevidanceVisa(passid);
	}

	@Override
	public String getLastInvoiceNumberByTypeAndClassification(String visa_type, String classification) {
		// TODO Auto-generated method stub
		return null;
	}

}
