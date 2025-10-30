package com.nauru.visa.dao;

import java.util.Date;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;

@Transactional
public interface VisaRenewalDao {
	
	public void saveVisaRenewal(RenewalInfo renewal);
	public Long saveVisabyId(RenewalInfo renewal);
	
	public List<RenewalInfo> listRenewals();
	public RenewalInfo renewal(Long id);
	public PaymentInfo getpayment(Long id);
	public void updateVisaRenewal(RenewalInfo renewalInfo);
	public void updateVisaRenewalstatus(Long id);
	public List<ApplicantInfo>getRenewalViewhist(String passport);
	public List<ApplicantInfo> getRenewalPassdetails(String passport);
	public List<RenewalInfo> listofRenewals();
	public List<RenewalInfo> listofRenewals2();
	public List<RenewalInfo> getRenewalInfos_bystatus(String status);
	
	public List<RenewalInfo> getRenewalInfos_byofficer(String officer);
	
	public List<RenewalInfo> getRenewalInfos_byofficer_and_status(String status,String officer);

	
	public List<DocumentsInfo> getAllDocumentsRenewal(Long id);
	
	public Long saveReevidencebyId(PassportInfo pass);
	
	public PassportInfo getPassportDetailsbyId(Long id);
	
	public void updatePassport(PassportInfo pass);
	

	
//report
	
	
	
	public List<RenewalInfo> listofRenewalsbydate(Integer offset, Integer maxResults,Date d1,Date d2);
	
	public String prepareInvoiceTemplateRenewal(String template, ApplicantInfo app, RenewalInfo renewal);

	public VisaTypeInfo getvisatypebyId(Long id);
	

	//re-evidensing
	
	    public Long saveReevidenceInfobyId(ReevidenceInfo rev);
		public void updateReevidenceInfo(ReevidenceInfo rev);
		public ReevidenceInfo getReeveidenceDetailsById(Long id);

		public List<DocumentsInfo> getAllDocumentsReevidence(Long id);


		public PassportInfo setReevidenceId(String passno);
		public List<ReevidenceInfo> listofReevidence();
		
		//reevidencing
		
		public List<ReevidenceInfo> listofReevidence(String status);
		
		public List<ReevidenceInfo> listofReevidence_by_officer_and_status(String officer,String status);

		public List listofReevidenceByofficer(String officer);
		public Integer getpaymentId(Long id);
		public String prepareReVisaLetter(Long id, String template);
		
		public boolean Isrenewal(Long app_id);
		
		public Long getRenewalIdbyApplicant(Long app_id);
		
		public  VisaInfo visadetails(Long visaid);
		
		public List<ApplicantInfo> getVisaDetailsbyOldPass(String passport_id);
		
		public Long getCountofInvoicedinRenewed2(String visatype,String classification);
		
		public Long getCountofInvoicedinReevidence(String visatype,String classification);
		
		
		public Long countpagination();
		public Long countpagination_officer_and_status(String status,String Officer);

		

		

		
		
		//renewal search
		
		public List<RenewalInfo> getRenewalSearchResult(String searchValue, String filterBy);
		public List<ReevidenceInfo> getReevidenceSearchResult(String searchValue, String filterBy);

		//Delete receiplt
		public boolean deleteReceipt(Long id);
		
		public boolean deletedoc(Long id);
		public Users getDirectorUser(Long dir_id);
		
		public List<RenewalInfo> getRenewalInProgress(Long visaid);
}
