package com.nauru.visa.service;

import java.util.Date;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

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

@Transactional
public interface VisaApplicationService {

	// public void saveVisaApplication(ApplicantInfo applicant);
	public Long saveVisaApplication(ApplicantInfo applicant);

	public List<ApplicantInfo> getApplicantInfos();

	public List<ApplicantInfo> getApplicantInfos_bystatus(List<ApplicantInfo> applicant, String status);

	public List<ApplicantInfo> getApplicantSearchResult(String searchValue, String filterBy);

	/* public List<ApplicantInfo> getApplicantInfos_bystatus(String status); */

	public ApplicantInfo getapplicant(Long id);

	public Long updateApplicant(ApplicantInfo applicant);

	public List<ApplicantInfo> sortByRole(List<ApplicantInfo> applicant, String role_name);

	public List<ApplicantInfo> getViewhist(String passport);

	public List<ApplicantInfo> getViewhist(String passport, Long revid);

	public List<ApplicantInfo> getdetails(String passport);

	public String visaTypeName(Long id);

	public List<ApplicantInfo> search(String visano);

	public List<DocumentsInfo> getAllDocuments(Long id);

	public void saveDocuments(List<DocumentsInfo> documents);

	public boolean deleteDocuments(Long id);

	public boolean deleteReceipt(Long id);

	public void updateStatus(Long id);

	public List<ApplicantInfo> getApplicantInfos_byofficer(String officer);

	public boolean checkpassexit(String pass);

	public List<ApplicantInfo> getPassdetails(Long id);

	public List<Long> getdetailsofReevidencing(String pass);

	public List<PassportInfo> getDetailsofPassport(String pass);

	public PassportInfo getRevidofPass(String pass);

	public List<ApplicantInfo> ggetdetailsofpassById(Long id);

	public List<ApplicantInfo> getViewHistory(String pass);

	public List<VisaTypeInfo> DistinctVisaType();

	public List<VisaTypeInfo> getVisaType(String visa_type);

	public List<VisaTypeInfo> getVisaType(String visa_type, String classification);

	public String getCategorybyName(Long id);

	public VisaTypeInfo getvisatypebyId(Long id);

	// pagination
	public List<ApplicantInfo> listpagination(Integer offset, Integer maxResults);

	public Long countpagination();

	public List<ApplicantInfo> getApplicantInfos_bystatus_pagination(String status, Integer offset, Integer maxResults);

	public List<ApplicantInfo> getApplicantInfos_byofficer_pagination(String officer, Integer offset,
			Integer maxResults);

	public List<ApplicantInfo> getApplicantInfos_byofficerAndStaus_pagination(String officer, String status,
			Integer offset, Integer maxResults);

	public Long count_of_status(String status);

	public Long count_of_officer_and_status(String status, String officer);

	// report

	public List<ApplicantInfo> listbydate(Integer offset, Integer maxResults, Date d1, Date d2);

	public List<ApplicantInfo> listbydate_visa_payment(Integer offset, Integer maxResults, Date d1, Date d2);

	public List<PassportInfo> listbydate_blacklist(Integer offset, Integer maxResults, Date d1, Date d2);

	// rejected
	public List<PassportInfo> listbydate_reject(Integer offset, Integer maxResults, Date d1, Date d2);

	public List<PassportInfo> listbydate_reject(Integer offset, Integer maxResults, Date d1, Date d2, String flight_no);

	public List<PassportInfo> listbydate_reject_num(Integer offset, Integer maxResults, String flight_no);

	public TemplatesInfo getTemplatebyName(String template_name);

	public String prepareVisaLetter(String template, Long passport_id, Long visa_id, String visa_no, String issued_date,
			String expiry_date, String sponsor);

	public String prepareInvoiceTemplate(String template, ApplicantInfo app, String in_type);

	public TemplatesInfo getTemplatebyId(Long id);

	public String prepareReevidenceInvoiceTemplate(String template, ReevidenceInfo reev, ApplicantInfo appp);

	public Long updateVisaInfo(VisaInfo visa);

	// renewal letter
	public String prepareRenewalVisaLetter(String template, Long passport_id, Long visa_id, String issued_date,
			String expiry_date);

	public List<Flight_info> getallFlightsIncoming();

	public List<Flight_info> getallFlightsOutcoming();

	// previous visa details
	public long getPreviousPassId(String passno);

	public Integer getpaymentId(Long id);

	public Long SavePassport(PassportInfo passport);

	public Long getVisaIdByappid(Long appid);

	public List<ReevidenceInfo> listbydate_reevidence_payment(Integer offset, Integer maxResults, Date d1, Date d2);

	public void setApplicantExpired();

	public Long count_of_officer(String officer);

	public List<ApplicantInfo> getView_Reevidence_Passport_History(
			@RequestParam(value = "passport_num") String passport);

	public VisaInfo visadetails(Long visaid);

	public List<PassportInfo> getPassportHistory(String passport_num);

	public String renewPrepareVisaLetter(String template, Long passport_id, Long visa_id, Long applicant_id,
			String issued_date, String expiry_date, String visa_num);

	public Long getCancelIdByVisaid(Long visa_id);

	public Integer getReevidencepaymentId(Long id);

	public Long getCountofIssuedVisa(String visatype, String classification);

	public Long getCountofRenewedVisa(String visatype, String classification);

	public Long getCountofInvoicedinIssued();

	public Long getCountofInvoicedinIssued2(String visatype, String classification);

	public Long getCountofInvoicedinRenewed2(String visatype, String classification);

	public List<ApplicantInfo> CheckActiveVisa(String passno);

	public boolean checkVisanoExists(String visano);

	public boolean checkInvoiceExists(String invoiceNo);

	public int updateSequences(String visaType, String classification, String sequenceType);

	public int isInvoicedIssuance(Long id);

	public int isInvoicedRenewal(Long id);

	public int isInvoicedReevidence(Long id);

	public void checkOverStayed();

	public List<ApplicantInfo> getInProgressVisa(Long passid);

	public List<RenewalInfo> getInProgressRenewVisa(Long passid);

	public List<CancelInfo> getInProgressCancelVisa(Long passid);

	public List<ReevidenceInfo> getInProgressReevidanceVisa(Long passid);

	public RenewalInfo getRenewalbyApplicantId(Long id);

	public void saveExistingVisaLetterIssuance();

	public void saveExistingVisaLetterRenewal();

	public RenewalInfo setSponsorToRenewal();

	public void saveExistingReevidenceLetter();

	public List<PaymentInfo> setinvoice();

	public void updatePaymentinfo(PaymentInfo pay);

	public List<RenewalInfo> CheckstatusOfRenewal(int id);

	public List<CancelInfo> CheckstatusOfCancel(int id);

	public List<ReevidenceInfo> CheckstatusOfReevidence(int id);

	public void SetExpiredVisa();

	public String getLastInvoiceNumberByTypeAndClassification(String visa_type, String classification);

}
