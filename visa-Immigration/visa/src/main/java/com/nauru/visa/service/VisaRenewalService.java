package com.nauru.visa.service;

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

@Transactional
public interface VisaRenewalService {
	
	public void saveVisaRenewal(RenewalInfo renewal);
	public Long saveVisabyId(RenewalInfo renewal);
	public List<RenewalInfo> listRenewals();
	public RenewalInfo renewal(Long id);
	public PaymentInfo getpayment(Long id);
	public void updateVisaRenewal(RenewalInfo renewalInfo);
	
	public List<ApplicantInfo>getRenewalViewhist(String passport);
	public List<ApplicantInfo> getRenewalPassdetails(String passport);
	public List<RenewalInfo> sortByRole(List<RenewalInfo> renewal , String role_name);
	public List<RenewalInfo> listofRenewals();
	public List<RenewalInfo> listofRenewals2();
	public List<RenewalInfo> getRenewalInfos_bystatus( String status);
	
	public List<RenewalInfo> getRenewalInfos_byofficer( String officer);
	
	public List<RenewalInfo> getRenewalInfos_byofficer_and_status(String status,String officer);

	
	public String renewalTypeName(Long id);
	public void updateVisaRenewalstatus(Long id);
	
	public List<DocumentsInfo> getAllDocumentsRenewal(Long id);

	public Long saveReevidencebyId(PassportInfo pass);
	
	public PassportInfo getPassportDetailsbyId(Long id);
	
	
	public void updatePassport(PassportInfo pass);
	

	
	
	/*public List<RenewalInfo> getRenewalInfos_bystatus(List<RenewalInfo> applicant, String status);*/

	//REPORT
	
	public List<RenewalInfo> listofRenewalsbydate(Integer offset, Integer maxResults,Date d1,Date d2);
	public String prepareInvoiceTemplateRenewal(String template, ApplicantInfo app, RenewalInfo renewal);

	//reveidencing
	
	    public Long saveReevidenceInfobyId(ReevidenceInfo rev);
		public void updateReevidenceInfo(ReevidenceInfo rev);
		public ReevidenceInfo getReeveidenceDetailsById(Long id);

		public List<DocumentsInfo> getAllDocumentsReevidence(Long id);

		public PassportInfo setReevidenceId(String passno);
		
		public List<ReevidenceInfo> listofReevidence();
/*rev*/ 	public List<ReevidenceInfo> listofReevidence(String status);

public List<ReevidenceInfo> listofReevidence_by_officer_and_status(String officer, String status);

public List listofReevidenceByofficer(String officer);

public Integer getpaymentId(Long id);
public String prepareReVisaLetter(Long id, String template);

public boolean Isrenewal(Long app_id);

public Long getRenewalIdbyApplicant(Long app_id);

public  VisaInfo visadetails(Long visaid);

public List<ApplicantInfo> getVisaDetailsbyOldPass(String passport_id);

public Long getCountofInvoicedinReevidence(String visatype, String classification);

public Long countpagination();
public Long countpagination_officer_and_status(String status,String Officer);



//renewal search list
public List<RenewalInfo> getRenewalSearchResult(String searchValue, String filterBy);
public List<ReevidenceInfo> getReevidenceSearchResult(String searchValue, String filterBy);




/*public String GetstatusbyId(Long passid, Long visaid);
*/

//delete receipt
public boolean deleteReceipt(Long id);
public Users getDirectorUser(Long dir_id);
	
public boolean deletedoc(Long id);

public List<RenewalInfo> getRenewalInProgress(Long visaid);





}
