package com.nauru.visa.controller;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sound.sampled.ReverbType;
import javax.validation.Valid;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaRenewalService;
import com.nauru.visa.utils.MediaPath;

import org.apache.log4j.Logger;
@Controller
@RequestMapping(value="/reevidence/checkavailability")
public class ReevidenceCheckController {
	
	@Autowired
	public VisaRenewalService renewalservice;
	
	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	@Autowired
	public AuthenticationService authenticationService;
	
	@Autowired
	public AdminService adminservice;
	
	@Autowired
	ServletContext servletContext;
	
	@Autowired
	@Resource(name="listSearch")
	Map<String, String> searchList;
	
	private Logger logger= Logger.getLogger(ReevidenceCheckController.class);
	
	@InitBinder
    public void initBinder(WebDataBinder binder) {
		
        CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
        binder.registerCustomEditor(Date.class, editor);
    }
	
	//GET
	
	@RequestMapping(value="/search/list",method=RequestMethod.POST)
	public String issuanceSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
		System.out.println("Search Value is :"+searchValue);
		System.out.println("Filter By is :"+filterBy);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		//List<ReevidenceInfo> reevidence = renewalservice.listofReevidence();
		List<ReevidenceInfo> reevidence = renewalservice.getReevidenceSearchResult(searchValue, filterBy);
		List<Users> names=authenticationService.getNamesof();
		model.addAttribute("user", user);
		model.addAttribute("username", names);	
		model.addAttribute("role", role);
		model.addAttribute("reevidence", reevidence);
		model.addAttribute("searchValue", searchValue);
		model.addAttribute("filterBy", filterBy);
		model.addAttribute("searchList", searchList);
		return "listReevidence";
		
	}
	
	@RequestMapping(value="/get/requests/{id}/{status}/{appid}")
	public ModelAndView getAllRequests(@PathVariable Long id,@PathVariable String status, @PathVariable Long appid,@RequestParam(value="visaid") String visaid  , @RequestParam(value="passid") String passid){
		System.out.println("Inside all Get Controllers");
		//RenewalInfo renewal = renewalservice.renewal(id);
		//reevidence/checkavailability/directorapproval/${applicant.id }/${applicant.status}/${applicant.applicant_id}?visaid=${applicant.visaid }&passid=${applicant.passid
		ReevidenceInfo rev = renewalservice.getReeveidenceDetailsById(id);
		ModelAndView mv = new ModelAndView("redirect:/reevidence/checkavailability/directorapproval/"+id+"/"+rev.getStatus()+"/"+appid+"?visaid="+visaid+"&passid="+passid);
		return mv;
	}
	
	@RequestMapping(value="/directorapproval/{id}/{rstatus}/{pid}", method=RequestMethod.GET)
	public ModelAndView director_approval(@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@PathVariable Long id , @PathVariable String rstatus,@PathVariable Long pid, HttpServletRequest request){
		
		 Date d=new Date();
		 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		 String da=formatter.format(d);
		
		 VisaInfo visainfo = new VisaInfo();
		 PassportInfo passdetails=new PassportInfo();

		 if(visaid!=null)
		 {
				 visainfo=visaapplicationservice.visadetails(visaid);

		 }
		 
		 if(passid!=null){
			  passdetails=renewalservice.getPassportDetailsbyId(passid);
			  System.out.println("passnum"+passdetails.getPassport_num());
		 }
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		System.out.println("USER IN VISA GET"+user.getName());
		
		
		System.out.println(id + rstatus);
		
		System.out.println("INSIDE NEW REV CONTROLLER");
		
		System.out.println("status"+rstatus);
		
		System.out.println("applicant id"+pid);

		//List<DocumentsInfo> doc = renewalservice.getAllDocumentsReevidence(id);
		
		
		ApplicantInfo applicant=visaapplicationservice.getapplicant(pid);
		
		List<DocumentsInfo> docs=renewalservice.getAllDocumentsReevidence(id);
		
		
		
		
		
		if(rstatus.equals("reevidence_check_eligibility"))
		{
			
			ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(id);
			
			System.out.println("INSIDE REV GET check");
			
			ModelAndView model=new ModelAndView("reevidence_check_eligibility");
			
			System.out.println("docs"+docs.size());
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			logger.info("*********************************** REEVIDENCE CHECK GET BY:::"+user.getName()+"STATUS:::"+rstatus+"*****************************************");

			return model;
			
			
		}
		
		if(rstatus.equals("rev_need_dtl"))
		{
			System.out.println("INSIDE REV GET NEED DTL");
			ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(id);
			int fee_waiver=reevidence.getVisainfo().getFee_waiver();
			//Long payid=reevidence.getPaymentinfo().getId();
			//System.out.println("payid in need get"+payid);
			if(fee_waiver==1)
			{
				ModelAndView model=new ModelAndView("reevidence_check_eligibility");
				System.out.println("docs"+docs.size());
				model.addObject("passid", passid);
				model.addObject("passport_info", passdetails);
				model.addObject("visaid", visaid);
				model.addObject("visainfo", visainfo);
				model.addObject("user", user);
				model.addObject("date", da);
				model.addObject("username", user.getName());
				model.addObject("docs", docs);
				model.addObject("applicant", applicant);
				model.addObject("docs", docs);
				model.addObject("rstatus", rstatus);
				model.addObject("id", id);
				model.addObject("pid", pid);
				model.addObject("reevidence", reevidence);
				logger.info("*********************************** REEVIDENCE NEED DETAIL GET  BY:::"+user.getName()+"STATUS:::"+rstatus+"*****************************************");

				return model;
			}
			else
			{
			ModelAndView model=new ModelAndView("reevidence_recieptupload");
			System.out.println("docs"+docs.size());
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			logger.info("*********************************** REEVIDENCE RECEIPT UPLOAD PAGE GET BY:::"+user.getName()+"STATUS:::"+rstatus+"*****************************************");

			return model;
			}
			
		}
		
		
		
		
		
		
		if(rstatus.equals("geninvoice"))
		{
			
			ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(id);
			
			System.out.println("INSIDE REV GET GEIINVOICE");
			
			ModelAndView model=new ModelAndView("reevidence_geninvoice");
			
			System.out.println("docs"+docs.size());
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			logger.info("*********************************** REEVIDENCE GENERATE INVOICE GET  BY:::"+user.getName()+"STATUS:::"+rstatus+"*****************************************");

			return model;
			
			
		}
		
		if(rstatus.equals("invoiced"))
		{
			
			ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(id);
			
			System.out.println("INSIDE REV GET INVOICED");
			
			ModelAndView model=new ModelAndView("reevidence_recieptupload");
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			logger.info("*********************************** REEVIDENCE INVOICED GET  BY:::"+user.getName()+"STATUS:::"+rstatus+"*****************************************");

			return model;
			
			
		}
		if(rstatus.equals("pending_approval1"))
		{
			
			ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(id);
			
			System.out.println("INSIDE REV GET pending_approval1");
			
			ModelAndView model=new ModelAndView("reevidence_pendingapproval");
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			logger.info("*********************************** REEVIDENCE APPROVAL GET BY:::"+user.getName()+"STATUS:::"+rstatus+"*****************************************");

			return model;
			
			
		}
		
		
		
		if(rstatus.equals("reevidence"))
		{
			
			ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(id);
			
			System.out.println("INSIDE REV GET pending_approval1");
			
			ModelAndView model=new ModelAndView("reevidence_final");
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			logger.info("*********************************** REEVIDENCE FINAL PAGE GET   BY:::"+user.getName()+"STATUS:::"+rstatus+"*****************************************");

			return model;
			
			
		}
		
		
	return null;

}
	
	
	//PREVIEW
	@RequestMapping(value="/directorapproval/{id}/{rstatus}/{pid}/preview", method=RequestMethod.POST)
	public ModelAndView director_approval_preview(@ModelAttribute("reevidence") @Valid ReevidenceInfo reevidence , @PathVariable Long id , @PathVariable String rstatus,@PathVariable Long pid,@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid, HttpServletRequest request){
		System.out.println(id + rstatus);
		System.out.println("INSDIE RE-EVIDENCE PREVIEW");
		
		VisaInfo visainfo = new VisaInfo();
		 PassportInfo passdetails=new PassportInfo();

		 if(visaid!=null)
		 {
				 visainfo=visaapplicationservice.visadetails(visaid);

		 }
		 
		 if(passid!=null){
			  passdetails=renewalservice.getPassportDetailsbyId(passid);
			  System.out.println("passnum"+passdetails.getPassport_num());
		 }
		
		 Date d=new Date();
		 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		 String da=formatter.format(d);
		
		
		
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String users=user.getName();
		System.out.println("USER IN VISA GET"+user.getName());
		
		
		ApplicantInfo applicant=visaapplicationservice.getapplicant(pid);
		
		List<DocumentsInfo> docs=renewalservice.getAllDocumentsReevidence(id);
		
		
		
		
		
		if(rstatus.equals("reevidence_check_eligibility"))
		{
			System.out.println("inside check preview");
			String remarks=reevidence.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=reevidence.getOfficer_name();
			System.out.println("officer in invoiced submit"+remarks);
			String oldremark=reevidence.getRemark_details();
			//reevidence.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			System.out.println("INSIDE REV GET pending_approval1 preview");
			ModelAndView model=new ModelAndView("reevidence_check_eligibility_preview");
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			return model;
			
		}
		
		
		if(rstatus.equals("pending_approval1"))
		{
			
			String remarks=reevidence.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=reevidence.getOfficer_name();
			System.out.println("officer in invoiced submit"+remarks);
			String oldremark=reevidence.getRemark_details();
			//reevidence.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			System.out.println("INSIDE REV GET pending_approval1 preview");
			ModelAndView model=new ModelAndView("reevidence_pendingapproval_preview");
			model.addObject("passid", passid);
			model.addObject("passport_info", passdetails);
			model.addObject("visaid", visaid);
			model.addObject("visainfo", visainfo);
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("username", user.getName());
			model.addObject("docs", docs);
			model.addObject("applicant", applicant);
			model.addObject("docs", docs);
			model.addObject("rstatus", rstatus);
			model.addObject("id", id);
			model.addObject("pid", pid);
			model.addObject("reevidence", reevidence);
			return model;
			
			
		}
		if(rstatus.equals("rev_need_dtl"))
		{
			System.out.println("INSIDE REV GET NEED DTL");
			int fee_waiver=reevidence.getVisainfo().getFee_waiver();
			
			
			    String remarks=reevidence.getRemarks();
			    System.out.println("reason in final approval"+remarks);
			    String officer=reevidence.getOfficer_name();
			    System.out.println("officer in invoiced submit"+remarks);
			    String oldremark=reevidence.getRemark_details();
			    //reevidence.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
				ModelAndView model=new ModelAndView("reevidence_check_eligibility_preview");
				System.out.println("docs"+docs.size());
				model.addObject("passid", passid);
				model.addObject("passport_info", passdetails);
				model.addObject("visaid", visaid);
				model.addObject("visainfo", visainfo);
				model.addObject("user", user);
				model.addObject("date", da);
				model.addObject("username", user.getName());
				model.addObject("docs", docs);
				model.addObject("applicant", applicant);
				model.addObject("docs", docs);
				model.addObject("rstatus", rstatus);
				model.addObject("id", id);
				model.addObject("pid", pid);
				model.addObject("reevidence", reevidence);
				return model;
			
			
			
			
			
			
			
			
		}
		
		
		
		
	return null;
	
	}
	
	//RE-EVIDENCE SUBMIT
	@RequestMapping(value="/directorapproval/{id}/{rstatus}/{pid}/preview/submit", method=RequestMethod.POST)
	public ModelAndView director_approval_submit(@ModelAttribute("reevidence") @Valid ReevidenceInfo reevidence , @PathVariable Long id , @PathVariable String rstatus,@PathVariable Long pid, HttpServletRequest request){
		System.out.println(id + rstatus);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Long dir_id=user.getId();
		System.out.println("dir id in revidence:"+dir_id);
		System.out.println(user.getRole_id());
		System.out.println("inside director1 submit");
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		System.out.println("USER_NAME in director"+users);
		
		 Date d=new Date();
		 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		 String da=formatter.format(d);
		
		
		
		
		ApplicantInfo applicant=visaapplicationservice.getapplicant(pid);
		System.out.println("INSIDE RE-EVIDNCE PREVIEW SUBMIT");
		System.out.println("STATUS"+rstatus);
		
     if(rstatus.equals("reevidence_check_eligibility")){
	
	    System.out.println("fee waiver="+reevidence.getVisainfo().getFee_waiver());
			
	
	  if(reevidence.getVisainfo().getFee_waiver()==0)
	   {
		System.out.println("inside not fee waiver");
		
		reevidence.setStatus("geninvoice");
		
	   }
	   else if(reevidence.getVisainfo().getFee_waiver()==1)
	   {
		reevidence.setStatus("pending_approval1");

	    }
		
	  
		String remarks=reevidence.getRemarks();
		System.out.println("reason in final approval"+remarks);
		
		String officer=reevidence.getOfficer_name();
		System.out.println("officer in submit approval1"+remarks);
		String oldremark=reevidence.getRemark_details();
		
		System.out.println("USER_NAME"+users);
				reevidence.setRemark_details(""+remarks+" - Officer: "+officer+" - Date: "+da+",Status:Check Eligibility"+"\n"+oldremark);

		//reevidence.setRemark_details("Remarks:"+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);

		
	  
	  DateFormat dateFormat = new SimpleDateFormat("yy");
		Date date = new Date();
		 VisaInfo visa=visaapplicationservice.visadetails(reevidence.getRe_visaid());

		VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(visa.getCategory());
		String invoice_format = "INV-REV";
			System.out.println("visa type"+visa.getVisa_type());
			System.out.println("classi"+visa.getClassification());
			Long countofvisa=renewalservice.getCountofInvoicedinReevidence(visa.getVisa_type(),visa.getClassification());
			System.out.println("COUNT OF INVOICED IN CHECK SUBMIT"+countofvisa);
			Long total_count = countofvisa + 1;
			System.out.println("Total Count is :"+ total_count);
			String counts=String.format("%04d",countofvisa+1);
				
			String 	invoice_no=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
			
		System.out.println("INVOICE_NO IN REEVIDENCE "+invoice_no);
		
		//reevidence.getPaymentinfo().setInvoice_no(invoice_no);
		
	  
	  

	  
			renewalservice.updateReevidenceInfo(reevidence);
			logger.info("*********************************** REEVIDENCE CHECK submitted  BY:::"+user.getName()+"STATUS:::"+reevidence.getStatus()+"*****************************************");

			 return new ModelAndView("redirect:/renewal/reevidencelistapplications_byofficer");
		}
		




		if(rstatus.equals("geninvoice")){
			
			reevidence.setStatus("invoiced");
			reevidence.getPaymentinfo().setIs_invoiced(1);
			renewalservice.updateReevidenceInfo(reevidence);
			
			logger.info("*********************************** REEVIDENCE GENERATE INVOICE submitted  BY:::"+user.getName()+"STATUS:::"+reevidence.getStatus()+"*****************************************");

			 return new ModelAndView("redirect:/renewal/reevidencelistapplications_byofficer");
		}
		
		
        if(rstatus.equals("invoiced")){
			
        	
        	String remarks=reevidence.getRemarks();
    		System.out.println("reason in final approval"+remarks);
    		
    		String officer=reevidence.getOfficer_name();
    		System.out.println("officer in submit approval1"+remarks);
    		String oldremark=reevidence.getRemark_details();
    		
			reevidence.setRemark_details(""+remarks+" - Officer: "+officer+" - Date: "+da+",Status:Invoiced"+"\n"+oldremark);
			reevidence.setStatus("pending_approval1");
			renewalservice.updateReevidenceInfo(reevidence);
			
			logger.info("*********************************** REEVIDENCE UPLOAD PAYMENT submitted  BY:::"+user.getName()+"STATUS:::"+reevidence.getStatus()+"*****************************************");

			 return new ModelAndView("redirect:/renewal/reevidencelistapplications_byofficer");
		}
		
		
 if(rstatus.equals("pending_approval1")){
	 
	 
	 
	 int approval= reevidence.getDir_approval();
	 System.out.println("approval in pending submit"+approval);
	 
	 if(0==approval)
	 {
		 reevidence.setStatus("reevidence"); 
	 }
	 else if(1==approval)
	 {
			reevidence.setStatus("rejected");

	 }
	 
	 else if(2==approval)
	 {
		 
		 reevidence.setStatus("rev_need_dtl");
	 }
			
			//reevidence.setStatus("reevidence");
	 
	 
	 String remarks=reevidence.getRemarks();
		System.out.println("reason in final approval"+remarks);
		
		String officer=reevidence.getOfficer_name();
		System.out.println("officer in submit approval1"+remarks);
		String oldremark=reevidence.getRemark_details();
		
		reevidence.setRemark_details(""+remarks+" - Officer: "+officer+" - Date: "+da+",Status:Pending Final Approval"+"\n"+oldremark);
		reevidence.getVisainfo().setDirector_id(dir_id);
			renewalservice.updateReevidenceInfo(reevidence);
			
			logger.info("*********************************** REEVIDENCE APPROVAL submitted  BY:::"+user.getName()+"STATUS:::"+reevidence.getStatus()+"*****************************************");

			 return new ModelAndView("redirect:/renewal/reevidencelistapplications_byofficer");
		}
		
 
 if(rstatus.equals("reevidence")){
		
	  
	  //  applicant.setPassport_info(reevidence);
		//final visaapplicationservice.updateApplicant(applicant);
	 
	 
	 /*25_07*/	//SETTING REV_ID AS FOR OLD PASSPORT.
		
	 
	 
		/*		renewalservice.setReevidenceId(old_passport_number);*/
				
		System.out.println("after updating revid");
			 
	 
	 
	 
	 
		/*	 at final reevidence.setPrevious_passid(old_passnum_id);*/
	 /*25_07*/	// reevidence.setRev_id(old_passnum_id);
/*	 at final	 reevidence.setApp_id(aid);*/
	 //renewalservice.updatePassport(reevidence);
	
	 
	 Long passid=applicant.getPassport_info().getId();
	 
	 String passno=applicant.getPassport_info().getPassport_num();
	 PassportInfo previous_data=renewalservice.getPassportDetailsbyId(passid);
	 
	 System.out.println("APPLICANT ID IN RE-EVIDENCING"+applicant.getId());
	 
	 boolean renewal=renewalservice.Isrenewal(applicant.getId());
	 System.out.println("BOOLEAN RESULT "+renewal);
	 
	 TemplatesInfo template_info = adminservice.getTembynameandtype("reevidence_template", "visa_letter");
	 String template  = template_info.getTemplate();
	 String processed_template = renewalservice.prepareReVisaLetter(reevidence.getId(), template);
	 reevidence.setReevidence_letter(processed_template);
	 
	 
	 if(renewal)
	 {
		 
		 System.out.println("INSIDE IS RENEWAL");
		 Long renewal_id =renewalservice.getRenewalIdbyApplicant(applicant.getId());

		 if(0!=renewal_id){
			 
			 System.out.println("INSIDE NOT ZERO");
			 System.out.println("RENEWAL ID"+renewal_id);
			 RenewalInfo renewalinfo=renewalservice.renewal(renewal_id);
			 Long old_passid=renewalinfo.getPassport_id();
			 System.out.println("OLD PASS ID IN RENEWAL"+old_passid);
			 //setting previous id
			 reevidence.getPassport_info().setPrevious_passid(old_passid);
			 PassportInfo pass=renewalservice.getPassportDetailsbyId(old_passid);
			 String old_passnum=pass.getPassport_num();
			 //SETTING REV_ID AS 1 FOR OLD PASSPORT 
		     renewalservice.setReevidenceId(old_passnum);
		     System.out.println("old passport id "+pass.getId());
		     //setting new pass id in renewal
			 renewalinfo.setPassport_id(reevidence.getPassport_info().getId());
			 
			 renewalservice.updateVisaRenewal(renewalinfo);
			 //renewalservice.updateReevidenceInfo(reevidence);

		 }
		
		 
	 }
	 else
	 {
	 System.out.println("inside not renewal");
	   applicant.setPassport_info(reevidence.getPassport_info());
	    visaapplicationservice.updateApplicant(applicant);
	    //SETTING REV_ID AS 1 FOR OLD PASSPORT 
	    renewalservice.setReevidenceId(passno);
		System.out.println("after updating revid");
		reevidence.getPassport_info().setPrevious_passid(passid);
	 }
		reevidence.setStatus("reevidenced");
		renewalservice.updateReevidenceInfo(reevidence);
		
		logger.info("*********************************** REEVIDENCE FINAL PAGE submitted  BY:::"+user.getName()+"STATUS:::"+reevidence.getStatus()+"*****************************************");

		
		 return new ModelAndView("redirect:/renewal/reevidencelistapplications_byofficer"); /*redirect:/visa/listapplications*/
	}
 
 
 
 if(rstatus.equals("rev_need_dtl"))
	{
		System.out.println("INSIDE REV SUBMIT NEED DTL");
		int fee_waiver=reevidence.getVisainfo().getFee_waiver();
		
		/*now*/
		
		Integer payment_id=visaapplicationservice.getReevidencepaymentId(id);
		
		System.out.println("payment id"+payment_id);
		
		if(0!=payment_id){
			 System.out.println("inside not null payment id:"+payment_id);
			 reevidence.setStatus("pending_approval1");
			
		}
		
		else if(0 == payment_id)
		{
			System.out.println("INSIDE PAYMENT ID NULL");
			
		 if(fee_waiver==1)
           {
			 System.out.println("inside fee waiver need final post");
			 reevidence.setStatus("pending_approval1");
           }
  

		 if(fee_waiver==0)
		 {
		 System.out.println("inside not fee waiver need final post");
		 reevidence.setStatus("geninvoice");
		 }
		}
		
		
		/*now*/
		
		
		
		
		
/*		if(null!=payment_id)
*/	/*	if(fee_waiver==1)
		{
	
	System.out.println("INSIDE FEE WAIVER");
			
			reevidence.setStatus("pending_approval1");
		}
		else if(0 == fee_waiver)
		{
			 System.out.println("INSIDE NOT FEE WAIVER");
			 reevidence.setStatus("geninvoice");
		
		 }
		*/
		
	}
    String remarks=reevidence.getRemarks();
	System.out.println("reason in final approval"+remarks);
	
	String officer=reevidence.getOfficer_name();
	System.out.println("officer in submit approval1"+remarks);
	String oldremark=reevidence.getRemark_details();
	
	reevidence.setRemark_details(""+remarks+" - Officer: "+officer+" - Date: "+da+",Status:Need further details"+"\n"+oldremark);

 renewalservice.updateReevidenceInfo(reevidence);
	
	logger.info("*********************************** REEVIDENCE NEED DETAIL submitted  BY:::"+user.getName()+"STATUS:::"+reevidence.getStatus()+"*****************************************");

 return new ModelAndView("redirect:/renewal/reevidencelistapplications_byofficer");
}
	
	

	@RequestMapping(value="/view/{id}/{aid}", method=RequestMethod.GET)
	 public ModelAndView viewVisaApplication(@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@PathVariable Long id,@PathVariable Long aid, HttpServletRequest request) {
	     ModelAndView modelAndView = new ModelAndView("reevidence_view");
	     System.out.println("Integer id is "+id);
	     ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
	     
	     ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(id);
	     
	 	Long category_id = applicant.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName((long) category_id);

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME"+users);
			
	     Long type=applicant.getVisainfo().getDuration_type();
	     VisaInfo visainfo = new VisaInfo();
		 PassportInfo passdetails=new PassportInfo();

		 if(visaid!=null)
		 {
				 visainfo=visaapplicationservice.visadetails(visaid);

		 }
		 
		 if(passid!=null){
			  passdetails=renewalservice.getPassportDetailsbyId(passid);
			  System.out.println("passnum"+passdetails.getPassport_num());
		 }	
	     
	 	List<DocumentsInfo> doc = renewalservice.getAllDocumentsReevidence(id);
	 	modelAndView.addObject("passid", passid);
	 	modelAndView.addObject("passport_info", passdetails);
	 	modelAndView.addObject("visainfo",visainfo);
	 	modelAndView.addObject("visaid", visaid);
	 	modelAndView.addObject("type", type);
	 	modelAndView.addObject("user", user);
	 	modelAndView.addObject("category", category);
	 	modelAndView.addObject("username", user.getName());
	    modelAndView.addObject("docs", doc);
	 	modelAndView.addObject("id", id);
	    modelAndView.addObject("applicant",applicant);
	    modelAndView.addObject("reevidence", reevidence);
	     return modelAndView;
	 }
		
	//addmore
	@RequestMapping(value="/reevidence/addmore/{id}", method=RequestMethod.POST)
	public ModelAndView add_more_original(@RequestParam(value="files", required=false, defaultValue="") MultipartFile files[],
			@RequestParam(value="doc_type", required=false, defaultValue="") String[] doc_type,@PathVariable Long id,
			@RequestParam(value="page_path", required=false, defaultValue="") String page_path){
	
		System.out.println("INSIDE NEW AJAX CONTROLLER");
		System.out.println("Applicant Id is :"+id);
		System.out.println("Page Path:"+page_path);
		
		//visaapplicationservice.updateApplicant(applicant);
		List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
		System.out.println("Files is "+files.length);
	//	String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath=MediaPath.UploadPath;
		System.out.println("Upload Path :"+uploadpath);
		for (int i=0;i<files.length;i++){
			if(!files[i].getOriginalFilename().trim().equals("")){
				MultipartFile multipart = files[i];
				String filename = multipart.getOriginalFilename();
				System.out.println("FileName is "+filename);
				try {
					multipart.transferTo(new File(uploadpath + filename));
				} catch (IllegalStateException | IOException e) {
					e.printStackTrace();
				}
				System.out.println("Default value is :"+ doc_type[i]);
				System.out.println("File is :"+files[i].getOriginalFilename());
				DocumentsInfo doc = new DocumentsInfo();
				doc.setDoc_type(doc_type[i]);
				doc.setFile_name(files[i].getOriginalFilename());
				docs.add(doc);
			    //doc.setApplicant_id(id);
				//doc.setRenewal_id(id);
				doc.setReevidence_id(id);
			    docs.add(doc);
				
			}
				
		}
		if(docs != null){
			visaapplicationservice.saveDocuments(docs);
		}
		
		
		List<DocumentsInfo> doc = renewalservice.getAllDocumentsReevidence(id);
		
	
		
		//return null;
		ModelAndView modelview = new ModelAndView("redirect:"+page_path);
		modelview.addObject("docs", doc);
		return modelview;
		
	}
	
	@RequestMapping(value="/viewhist",method=RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> history(Model model,@RequestParam(value="passport_num") String passport, HttpServletRequest 
		    request, HttpServletResponse response) 
	{

		System.out.println("PASSPORT NUM IN RE-EVIDENCE VIEW HIST"+passport);
		
		List<ApplicantInfo> applicantList=renewalservice.getVisaDetailsbyOldPass(passport);
		//System.out.println(applicantList.toString());
		
		//List<ApplicantInfo> applicantList=renewalservice.getRenewalViewhist(passport);
		System.out.println(applicantList.toString());
		
		/*if(applicantList.size()>0){
			Collections.reverse(applicantList);
		}*/
		return applicantList;
		
	}
	
	
	@RequestMapping(value="/passdetails",method=RequestMethod.POST)
	@ResponseBody
	public List<PassportInfo> details(Model model,@RequestParam(value="passport_num") String passport,@RequestParam(value="rev_id",required= false,defaultValue="") Long revid, HttpServletRequest 
		    request, HttpServletResponse response) 
	{
		/*System.out.println("INSIDE PASS DETAILS CONTROLLER"+revid);
		System.out.println("passport id in rev"+passport);

		
		Long Reevidence_id=revid;
		
		if(Reevidence_id!=null)
		{
		
		List<ApplicantInfo> applicantList=visaapplicationservice.getViewhist(passport, revid);
		
		
        System.out.println("PASSDETAILS RESULT:"+applicantList.toString());
		
		
		return applicantList;
		}
		
		System.out.println("INSIDE ELSE");
		
		System.out.println("passport in else"+passport);
		List<ApplicantInfo> applicantList1=visaapplicationservice.getView_Reevidence_Passport_History(passport);
		

		System.out.println("else result"+applicantList1.toString());
		*/
		
		List<PassportInfo> listPassport = visaapplicationservice.getPassportHistory(passport);
		for (PassportInfo passportInfo : listPassport) {
			System.out.println("Passport Number is :"+passportInfo.getPassport_num());
			System.out.println("First Name is :"+passportInfo.getFirst_name());
		}
		
		/*if(listPassport.size()>0){
			Collections.reverse(listPassport);
		}*/
		return listPassport;
		
	}
	
	
	@RequestMapping(value="/delete_receipt",method=RequestMethod.POST)
	@ResponseBody
	public boolean delete_recipt(Model model,@RequestParam(value="doc_id") Long delete_id, HttpServletRequest 
		    request, HttpServletResponse response)
	{
		
		System.out.println("delete id value in issuance:"+delete_id);
		ApplicantInfo applicantInfo=visaapplicationservice.getapplicant(delete_id);
		ReevidenceInfo rev=renewalservice.getReeveidenceDetailsById(delete_id);
		Long pay_id=rev.getPaymentinfo().getId();

		//Long pay_id=applicantInfo.getPaymentinfo().getId();
		System.out.println("payment id of reevidence:"+pay_id);
		//return false;
		
		boolean delete=visaapplicationservice.deleteReceipt(pay_id);
		
		if(delete)
		{
			return true;
		}
		
		else
		{
			return false;
		
		}
			
	}
	
	
	
	
	
}