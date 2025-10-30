package com.nauru.visa.serviceImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.velocity.runtime.directive.Foreach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.dao.VisaRenewalDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.service.VisaRenewalService;

@Service("VisaRenewalService")
@Transactional
public class VisaRenewalServiceImpl implements VisaRenewalService {
	
	@Autowired
	private VisaRenewalDao visarenewaldao;
	
	 public void setVisarenewaldao(VisaRenewalDao visarenewaldao) {
		this.visarenewaldao = visarenewaldao;
	}

	@Override
	@Transactional
	public void saveVisaRenewal(RenewalInfo renewal) {
		// TODO Auto-generated method stub
		
		visarenewaldao.saveVisaRenewal(renewal);
		
	}

	@Override
	public List<RenewalInfo> listRenewals() {
		// TODO Auto-generated method stub
		return visarenewaldao.listRenewals();
	}

	@Override
	public List<RenewalInfo> listofRenewals2() {
		// TODO Auto-generated method stub
		return visarenewaldao.listofRenewals2();
	}
	
	
	
	@Override
	public RenewalInfo renewal(Long id) {
		// TODO Auto-generated method stub
		return visarenewaldao.renewal(id);
	}
	
	@Override
	public PaymentInfo getpayment(Long id) {
		// TODO Auto-generated method stub
		return visarenewaldao.getpayment(id);
	}

	@Override
	public void updateVisaRenewal(RenewalInfo renewalInfo) {
		// TODO Auto-generated method stub
		
		visarenewaldao.updateVisaRenewal(renewalInfo);
		
	}

	@Override
	public List<ApplicantInfo> getRenewalViewhist(String passport) {
		// TODO Auto-generated method stub
		
		return visarenewaldao.getRenewalViewhist(passport);
		
	}

	@Override
	public List<ApplicantInfo> getRenewalPassdetails(String passport) {
		// TODO Auto-generated method stub
		return visarenewaldao.getRenewalPassdetails(passport);
	}

	@Override
	public List<RenewalInfo> sortByRole(List<RenewalInfo> renewal, String role_name) {
		// TODO Auto-generated method stub
		String[] director = {"re_dirproval1","re_dirapproval2","re_geninvoice"};
		List<RenewalInfo> apps = new ArrayList<RenewalInfo>();
		
		for (RenewalInfo renewalInfo : renewal) {
			//System.out.println(applicantInfo.getEmail());
			if(role_name.equals("director")){
				if(Arrays.asList(director).contains(renewalInfo.getStatus())){
					apps.add(renewalInfo);
				}
				
			}
			
			if(role_name.equals("clerk")){
				if(Arrays.asList(director).contains(renewalInfo.getStatus())){
					//apps.add(applicantInfo);
				}else{
					apps.add(renewalInfo);
				}
				
			}
			
		}
		
		return apps;
	}

	@Override
	public List<RenewalInfo> listofRenewals() {
		// TODO Auto-generated method stub
		
		return visarenewaldao.listofRenewals();
	}

	@Override
	public String renewalTypeName(Long id) {
		// TODO Auto-generated method stub
		String name;
		if(id == 1){
			 name = "Business";
		}
		else if(id==2){
			 name ="Education";
		}
		else if(id==3){
			name="Residence";
		}
		else if(id==4){
			name="Visit";
		}
		else
			name="Others";
		
		return name;
		
		
	}
/*
	@Override
	public List<RenewalInfo> getRenewalInfos_bystatus(List<RenewalInfo> applicant, String status) {
		// TODO Auto-generated method stub
		
		
		
		
		return null;
	}
	*/

	@Override
	public List<RenewalInfo> getRenewalInfos_bystatus( String status) {
		// TODO Auto-generated method stub
		
		System.out.println("renewal status"+status);
//	List<RenewalInfo> apps = new ArrayList<RenewalInfo>();
		
		return visarenewaldao.getRenewalInfos_bystatus(status);
		
	//System.out.println("data"+applicant.toString());
	
	
	
	         // apps.addAll(applicant);
	
/*for (RenewalInfo renewalInfo  : applicant) {
			//System.out.println(applicantInfo.getEmail());
			if(status.trim().equals("issued")){
				System.out.println("inside if:"+status);
				if(Arrays.asList(status).contains(renewalInfo.getStatus())){
					apps.add(renewalInfo);
				
				}
			}
				
				else if(status.trim().equals("need_dtl_final")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
		
			
				else if(status.trim().equals("invoiced")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
	
				else if(status.trim().equals("pending_approval1")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
				else if(status.trim().equals("renewal")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
			
				else if(status.trim().equals("check_eligibility")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
			
				else if(status.trim().equals("geninvoice")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
				else if(status.trim().equals("pending_approval2")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
				else if(status.trim().equals("need_dtl_initial")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
				else if(status.trim().equals("issue_visa")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
				else if(status.trim().equals("cancelled")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
				else if(status.trim().equals("disapproved")){
					System.out.println("inside else if:"+status);
					if(Arrays.asList(status).contains(renewalInfo.getStatus())){
						apps.add(renewalInfo);
					
					}
				}
			
		else{
			apps.add(renewalInfo);
		}
		
		}*/
		
		
		//return apps;
		
	}

	@Override
	public Long saveVisabyId(RenewalInfo renewal) {
		// TODO Auto-generated method stub
		
		return visarenewaldao.saveVisabyId(renewal);
	}

	@Override
	public void updateVisaRenewalstatus(Long id) {
		// TODO Auto-generated method stub
		
		visarenewaldao.updateVisaRenewalstatus(id);
		
	}

	@Override
	public List<DocumentsInfo> getAllDocumentsRenewal(Long id) {
		// TODO Auto-generated method stub
		

		return visarenewaldao.getAllDocumentsRenewal(id);
	}

	
	
	
	
	@Override
	public Long saveReevidencebyId(PassportInfo pass) {
		// TODO Auto-generated method stub
		return visarenewaldao.saveReevidencebyId(pass);
	}

	@Override
	public PassportInfo getPassportDetailsbyId(Long id) {
		// TODO Auto-generated method stub
		
		return visarenewaldao.getPassportDetailsbyId(id);
	}

	@Override
	public void updatePassport(PassportInfo pass) {
		// TODO Auto-generated method stub
		
		 visarenewaldao.updatePassport(pass);
		
	}

	@Override
	public List<RenewalInfo> getRenewalInfos_byofficer(String officer) {
		// TODO Auto-generated method stub
		
		return visarenewaldao.getRenewalInfos_byofficer(officer);
	}

	@Override
	public List<RenewalInfo> listofRenewalsbydate(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		return visarenewaldao.listofRenewalsbydate(offset, maxResults, d1, d2);
	}

	@Override
	public String prepareInvoiceTemplateRenewal(String template, ApplicantInfo app, RenewalInfo renewal) {
		// TODO Auto-generated method stub
		return visarenewaldao.prepareInvoiceTemplateRenewal(template, app, renewal);
	}

	@Override
	public PassportInfo setReevidenceId(String passno) {
		// TODO Auto-generated method stub
		return visarenewaldao.setReevidenceId(passno);
	}

	@Override
	public Long saveReevidenceInfobyId(ReevidenceInfo rev) {
		// TODO Auto-generated method stub
		return visarenewaldao.saveReevidenceInfobyId(rev);
	}

	@Override
	public void updateReevidenceInfo(ReevidenceInfo rev) {
		// TODO Auto-generated method stub
		 visarenewaldao.updateReevidenceInfo(rev);

		
	}

	@Override
	public List<DocumentsInfo> getAllDocumentsReevidence(Long id) {
		// TODO Auto-generated method stub
		return visarenewaldao.getAllDocumentsReevidence(id);
	}

	@Override
	public ReevidenceInfo getReeveidenceDetailsById(Long id) {
		// TODO Auto-generated method stub
		return visarenewaldao.getReeveidenceDetailsById(id);
	}

	@Override
	public List<ReevidenceInfo> listofReevidence() {
		// TODO Auto-generated method stub
		return visarenewaldao.listofReevidence();
	}

	@Override
	public List<ReevidenceInfo> listofReevidence(String status) {
		// TODO Auto-generated method stub
		return visarenewaldao.listofReevidence(status);
	}

	@Override
	public List listofReevidenceByofficer(String officer) {
		// TODO Auto-generated method stub
		return visarenewaldao.listofReevidenceByofficer(officer);
	}

	@Override
	public Integer getpaymentId(Long id) {
		// TODO Auto-generated method stub
		return visarenewaldao.getpaymentId(id);
	}

	@Override
	public String prepareReVisaLetter(Long id, String template) {
		// TODO Auto-generated method stub
		return visarenewaldao.prepareReVisaLetter(id, template);
	}

	@Override
	public boolean Isrenewal(Long app_id) {
		// TODO Auto-generated method stub
		return visarenewaldao.Isrenewal(app_id);
	}

	@Override
	public Long getRenewalIdbyApplicant(Long app_id) {
		// TODO Auto-generated method stub
		return visarenewaldao.getRenewalIdbyApplicant(app_id);
	}

	@Override
	public VisaInfo visadetails(Long visaid) {
		// TODO Auto-generated method stub
		return visarenewaldao.visadetails(visaid);
	}

	@Override
	public List<ApplicantInfo> getVisaDetailsbyOldPass(String passport_id) {
		// TODO Auto-generated method stub
		return visarenewaldao.getVisaDetailsbyOldPass(passport_id);
	}

	@Override
	public Long getCountofInvoicedinReevidence(String visatype, String classification) {
		// TODO Auto-generated method stub
		return visarenewaldao.getCountofInvoicedinReevidence(visatype, classification);
	}

	@Override
	public Long countpagination() {
		// TODO Auto-generated method stub
		return visarenewaldao.countpagination();
	}

	@Override
	public List<RenewalInfo> getRenewalSearchResult(String searchValue,
			String filterBy) {
		// TODO Auto-generated method stub
		return visarenewaldao.getRenewalSearchResult(searchValue, filterBy);
	}

	@Override
	public List<ReevidenceInfo> getReevidenceSearchResult(String searchValue,
			String filterBy) {
		// TODO Auto-generated method stub
		return visarenewaldao.getReevidenceSearchResult(searchValue, filterBy);
	}

	@Override
	public boolean deleteReceipt(Long id) {
		// TODO Auto-generated method stub
		return visarenewaldao.deleteReceipt(id);
	}

	@Override
	public List<RenewalInfo> getRenewalInfos_byofficer_and_status(String status, String officer) {
		// TODO Auto-generated method stub
		return visarenewaldao.getRenewalInfos_byofficer_and_status(status, officer);
	}

	@Override
	public Long countpagination_officer_and_status(String status, String Officer) {
		// TODO Auto-generated method stub
		return visarenewaldao.countpagination_officer_and_status(status, Officer);
	}

	@Override
	public List<ReevidenceInfo> listofReevidence_by_officer_and_status(String officer, String status) {
		// TODO Auto-generated method stub
		return visarenewaldao.listofReevidence_by_officer_and_status(officer, status);
	}

	@Override
	public Users getDirectorUser(Long dir_id) {
		// TODO Auto-generated method stub
		return visarenewaldao.getDirectorUser(dir_id);
	}

	@Override
	public boolean deletedoc(Long id) {
		// TODO Auto-generated method stub
		return visarenewaldao.deletedoc(id);
	}

	@Override
	public List<RenewalInfo> getRenewalInProgress(Long visaid) {
		// TODO Auto-generated method stub
		return visarenewaldao.getRenewalInProgress(visaid);
	}

	
	

}
