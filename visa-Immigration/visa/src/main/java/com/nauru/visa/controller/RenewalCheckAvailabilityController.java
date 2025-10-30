package com.nauru.visa.controller;


import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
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

//import com.itextpdf.text.log.Logger;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaRenewalService;
import com.nauru.visa.utils.MediaPath;

import org.apache.log4j.Logger;
@Controller
@RequestMapping(value="/renewal/checkavailability")
public class RenewalCheckAvailabilityController {

	@Autowired
	public VisaRenewalService renewalservice;
	
	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	@Autowired
	public AuthenticationService authenticationService;
	
	@Autowired
	ServletContext servletContext;
	
	private Logger logger=Logger.getLogger(RenewalCheckAvailabilityController.class);

	
	@InitBinder
    public void initBinder(WebDataBinder binder) {
		
        CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
        binder.registerCustomEditor(Date.class, editor);
    }
	
	
	
	//GET
	
	@RequestMapping(value="/directorapproval/{id}/{rstatus}/{pid}", method=RequestMethod.GET)
	public ModelAndView director_approval(@PathVariable Long id , @PathVariable String rstatus,@PathVariable Long pid, @RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,HttpServletRequest request){
		System.out.println(id + rstatus);
		
		
		
		List<VisaTypeInfo> visaTypes=visaapplicationservice.DistinctVisaType();

		
		 Date d=new Date();
		 SimpleDateFormat formatter1 = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		 String da=formatter1.format(d);
		
		
		System.out.println("PREVIOUS ID IN GET:"+pid);
		
		/*DOCUMENTS-VIEW*/
		
		List<DocumentsInfo> doc = renewalservice.getAllDocumentsRenewal(id);
		
		
		/*DOCUMENTS-VIEW*/
		
		/*PREVIOUS-DOCUMENTS-VIEW*/
		
		
		List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(pid);
		
		
		/*PREVIOUS-DOCUMENTS-VIEW*/
		
		
		if(rstatus.trim().equals("check_eligibility"))//re_dirapproval1
		{
			
			// Date d=new Date();
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationService.getuser(user_id);
				System.out.println("inside checking");
				Roles role = authenticationService.get_role(user.getRole_id());
				String users=user.getName();
				String rolename=role.getRole_name();
				System.out.println("USER_NAME"+users);
			
			System.out.println("inside re_dirapproval get");
			RenewalInfo renewal=renewalservice.renewal(id);
			System.out.println("classsifcation in get:"+renewal.getVisainfo().getClassification());
			System.out.println("status of bean"+renewal.getStatus());
			
			ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			
			
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			
			ModelAndView modelview = new ModelAndView("visa-renewal-director-approval");
			System.out.println("Stsus in renewal get:"+renewal.getStatus());
			
			String officer_name= renewal.getOfficer_name();
			
			
	        List<String> name=authenticationService.getNames();
			List<Users> names=authenticationService.getNamesof(officer_name,5);
		
			
			Long yr=renewal.getVisainfo().getDuration_type();
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("type", yr);
			modelview.addObject("user",user);
			modelview.addObject("rolename",rolename);
			modelview.addObject("username_only", name);	
			modelview.addObject("username", names);		
			modelview.addObject("category",category);
			modelview.addObject("date", da);
			modelview.addObject("username1", user.getName());
			modelview.addObject("pdocuments", pdoc);
		    modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
		
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL CHECK GET BY :::"+user.getName()+"**********************************************");
			return modelview;
			
			
		}
		
		//need further
		if(rstatus.trim().equals("need_dtl_initial"))
		{
			

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			
			String rolename=role.getRole_name();
			System.out.println("USER_NAME"+users);
			
			
			System.out.println("Inside need further initial");
			RenewalInfo renewal=renewalservice.renewal(id);
			
			ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			
			ModelAndView modelview=new ModelAndView("visa-renewal-director-approval");
			
			
			String officer_name= renewal.getOfficer_name();
			
			
		       List<String> name=authenticationService.getNames();
				
				
				
				
				List<Users> names=authenticationService.getNamesof(officer_name,5);
			
				Long yr=renewal.getVisainfo().getDuration_type();

				modelview.addObject("visatypes", visaTypes);

			//modelview.addObject("category",category);
			modelview.addObject("type", yr);	
			modelview.addObject("user",user);	
            modelview.addObject("rolename", rolename);
			modelview.addObject("username_only", name);	
			modelview.addObject("username", names);
			modelview.addObject("category",category);
			modelview.addObject("username1", user.getName());
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			modelview.addObject("applicant",applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL NEED DETAIL INITIAL GET BY :::"+user.getName()+"**********************************************");

			return modelview;
			
		}
		
		else if(rstatus.trim().equals("need_dtl_final"))
		{
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			String rolename=role.getRole_name();
			System.out.println("USER_NAME"+users);
			RenewalInfo renewal=renewalservice.renewal(id);
			ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			System.out.println("fee_waiver inside need final"+renewal.getVisainfo().getFee_waiver());
			int fee_waiver=renewal.getVisainfo().getFee_waiver();
			String officer_name= renewal.getOfficer_name();
			double payment=renewal.getPaymentinfo().getTotal_amount().doubleValue();
			System.out.println("VISA FEE IN RENEWAL NEED DTL FINAL GET"+payment);
			
		        List<String> name=authenticationService.getNames();
				List<Users> names=authenticationService.getNamesof(officer_name,5);
				Long yr=renewal.getVisainfo().getDuration_type();

				
			
			if(fee_waiver==1 || 0==payment)
			{
				ModelAndView modelview=new ModelAndView("visa-renewal-director-approval");
				modelview.addObject("visatypes", visaTypes);
				modelview.addObject("type", yr);
				modelview.addObject("user",user);
				modelview.addObject("rolename", rolename);
				modelview.addObject("username_only", name);	
				modelview.addObject("username", names);
				modelview.addObject("category",category);
				modelview.addObject("username1", user.getName());
				modelview.addObject("pdocuments", pdoc);
				modelview.addObject("documents", doc);
				modelview.addObject("renewal",renewal);
				modelview.addObject("applicant", applicant);
				modelview.addObject("id",id);
				modelview.addObject("rstatus", rstatus);
				return modelview;
			}
			//ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			
			ModelAndView modelview=new ModelAndView("visa-renewal-receipt-upload");
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("type", yr);
			modelview.addObject("user",user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("username_only", name);	
			modelview.addObject("username", names);
			modelview.addObject("category",category);
			modelview.addObject("username1", user.getName());
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus", rstatus);
			logger.info("***********************************RENEWAL NEED DETAIL FINAL GET BY :::"+user.getName()+"**********************************************");

			return modelview;
		}
		
		
	if (rstatus.trim().equals("re_dirapproval1")){//Dirapproval
			
		
		    Long user_id = (Long) request.getSession().getAttribute("USERID");
		    Users user = authenticationService.getuser(user_id);
		    System.out.println("inside checking");
		    Roles role = authenticationService.get_role(user.getRole_id());
		    String users=user.getName();
		    System.out.println("USER_NAME"+users);
		
		    System.out.println("dir id in renewal approval1:"+user.getId());
		
			System.out.println("Inside dir approval renewal");
			RenewalInfo renewal=renewalservice.renewal(id);
			String officer_name= renewal.getOfficer_name();
			String rolename=role.getRole_name();
			ApplicantInfo applicant= visaapplicationservice.getapplicant(renewal.getApplicant_id());
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			ModelAndView modelview = new ModelAndView("renewal_pending_approval");
			List<String> name=authenticationService.getNames();
			List<Users> names=authenticationService.getNamesof(officer_name,5);
			Long yr=renewal.getVisainfo().getDuration_type();

			System.out.println("name_only"+name);
			System.out.println("names"+names);
			System.out.println("namestostring"+name);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("type", yr);
			modelview.addObject("rolename", rolename);
			modelview.addObject("category",category);
			modelview.addObject("user",user);
			modelview.addObject("date", da);			
			modelview.addObject("username1", user.getName());
            modelview.addObject("username_only", name);	
			modelview.addObject("username", names);		
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			modelview.addObject("applicant",applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL FIRST APPROVAL  GET BY :::"+user.getName()+"**********************************************");

			return modelview;
			
		}
		
		if(rstatus.trim().equals("re_geninvoice"))
		{
			//Date d=new Date();
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			String rolename=role.getRole_name();
			System.out.println("inside re_geninvoice get");
			RenewalInfo renewal=renewalservice.renewal(id);
			ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			VisaTypeInfo visatypes=visaapplicationservice.getvisatypebyId(category_id);
			float visa_fee1=visatypes.getFees();
			
			NumberFormat formatter = new DecimalFormat("#0.00");
			
			String visa_fee=formatter.format(visa_fee1);
			
			float process_fee1=visatypes.getProcessing_fees();
			System.out.println("Visa fee:"+visa_fee);
			
			String process_fee=formatter.format(process_fee1);
			
			String officer_name= renewal.getOfficer_name();
			
			
		       List<String> name=authenticationService.getNames();
				
				
				
				
				List<Users> names=authenticationService.getNamesof(officer_name,5);
			
				Long yr=renewal.getVisainfo().getDuration_type();

				
			
			ModelAndView modelview = new ModelAndView("visa-renewal-invoice");
			modelview.addObject("visatypes", visaTypes);

			modelview.addObject("type", yr);
			modelview.addObject("user",user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("username_only", name);	
			modelview.addObject("username", names);
			modelview.addObject("visa_fee",visa_fee);
			modelview.addObject("process_fee", process_fee);
			
			modelview.addObject("category",category);
			modelview.addObject("date", da);			
			modelview.addObject("username1", user.getName());
			
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL GENERATE INVOCE GET BY :::"+user.getName()+"**********************************************");

			return modelview;
			
			
		}
		
		
		

		if(rstatus.trim().equals("re_invoiced"))
		{
			
			
           // Date d=new Date();
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			
			
			String rolename=role.getRole_name();
			System.out.println("USER_NAME"+users);
			
			
			
			
			System.out.println("inside re_invoiced get");
			RenewalInfo renewal=renewalservice.renewal(id);
			ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			ModelAndView modelview = new ModelAndView("visa-renewal-receipt-upload");//visa-renewal-invoice-preview
			
			
			String officer_name= renewal.getOfficer_name();
			
			
		       List<String> name=authenticationService.getNames();
				
				Long yr=renewal.getVisainfo().getDuration_type();

				
				
				List<Users> names=authenticationService.getNamesof(officer_name,5);
				
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("type", yr);	
			modelview.addObject("user",user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("username_only", name);	
			modelview.addObject("username", names);
			modelview.addObject("category",category);
			modelview.addObject("date", da);		
			modelview.addObject("username1", user.getName());
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL UPLOAD PAYMENT  GET BY :::"+user.getName()+"**********************************************");

			return modelview;
			
			
		}
		
		if(rstatus.trim().equals("re_dirapproval2"))
		{
			
			
			//Date d=new Date();
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME"+users);
			String rolename=role.getRole_name();
			System.out.println("inside re_dirapproval2 get");
			RenewalInfo renewal=renewalservice.renewal(id);
			String officer_name= renewal.getOfficer_name();
			  
			  List<Users> names=authenticationService.getNamesof(officer_name,5);
			  List<String> name=authenticationService.getNames();
			  Long yr=renewal.getVisainfo().getDuration_type();

			  
			ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			ModelAndView modelview = new ModelAndView("visa-renewal-renew-visa");//visa-renewal-renew-visa
			
			/****
			 * Generating Visa Number
			 */
			
			//Long visa_type = renewal.getVisainfo().getVisa_type();
			String visa_type = renewal.getVisainfo().getVisa_type();
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			System.out.println(dateFormat.format(date));
			VisaTypeInfo vt = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
			String visa_format =vt.getRenewal_format();
			Long countofvisa=visaapplicationservice.getCountofRenewedVisa(visa_type, renewal.getVisainfo().getClassification());
			System.out.println("COUNT OF RENEWED VISA IN RENEWAL"+countofvisa);
			String counts=String.format("%04d",countofvisa+1);
			System.out.println("APPENDING COUNT IN RENEWAL IS"+counts);
			String visaNumber = visa_format+"-"+dateFormat.format(date)+"-"+counts;
			System.out.println("new visa number"+visaNumber);
			//renewal.getVisainfo().setVisa_number(visaNumber);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("type", yr);
			modelview.addObject("user",user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("category", category);
			modelview.addObject("date", da);
			modelview.addObject("username1", user.getName());
			modelview.addObject("username", names);	
			modelview.addObject("username_only", name);	
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			System.out.println("Applicant Id is : "+renewal.getApplicant_id());
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL FINAL APPROVAL  GET BY :::"+user.getName()+"**********************************************");

			return modelview;
			
			
		}
		
		
		if(rstatus.trim().equals("re_renew_visa"))
		{
			
			//Date d=new Date();
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME"+users);
			String rolename=role.getRole_name();
			System.out.println("inside re_renew_visa get");
			RenewalInfo renewal=renewalservice.renewal(id);
			System.out.println("VISA NUMBER IN RENEW VISA GET:"+renewal.getVisainfo().getVisa_number());
			Long yr=renewal.getVisainfo().getDuration_type();

			//setting visa number
			/*String visa_type = renewal.getVisainfo().getVisa_type();
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			System.out.println(dateFormat.format(date));
			VisaTypeInfo vt = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
			String visa_format =vt.getRenewal_format();
			Long countofvisa=visaapplicationservice.getCountofRenewedVisa(visa_type, renewal.getVisainfo().getClassification());
			System.out.println("COUNT OF RENEWED VISA IN RENEWAL"+countofvisa);
			String counts=String.format("%04d",countofvisa+1);
			System.out.println("APPENDING COUNT IN RENEWAL IS"+counts);
			String visaNumber = visa_format+"-"+dateFormat.format(date)+"-"+counts;
			System.out.println("new visa number"+visaNumber);
			renewal.getVisainfo().setVisa_number(visaNumber);*/
			//setting visa number
			
			//setting visa number
			String visa_type = renewal.getVisainfo().getVisa_type();
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			System.out.println(dateFormat.format(date));
			VisaTypeInfo vt = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
			String visa_format =vt.getRenewal_format();
			Long countofvisa=visaapplicationservice.getCountofRenewedVisa(visa_type, renewal.getVisainfo().getClassification());
			System.out.println("COUNT OF RENEWED VISA IN RENEWAL"+countofvisa);
			String counts=String.format("%04d",countofvisa+1);
			System.out.println("APPENDING COUNT IN RENEWAL IS"+counts);
			String visaNumber = visa_format+"-"+dateFormat.format(date)+"-"+counts;
			System.out.println("new visa number"+visaNumber);
			renewal.getVisainfo().setVisa_number(visaNumber);
			//setting visa number
			
			
			ApplicantInfo applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			ModelAndView modelview = new ModelAndView("renewal_final");//visa-renewal-renew-visa
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("type", yr);
			modelview.addObject("user",user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("category",category);
			modelview.addObject("date", da);
			modelview.addObject("username", user.getName());
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			System.out.println("Applicant Id is : "+renewal.getApplicant_id());
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL FINAL ISSUE GET BY :::"+user.getName()+"**********************************************");

			return modelview;
			
			
		}
		
		
		
		System.out.println("no such status");
		return new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");
}
	
	
	
	//PREVIEW
	
	@RequestMapping(value="/directorapproval/{id}/{rstatus}/{pid}/preview", method=RequestMethod.POST)
	public ModelAndView preview_director_approval(@ModelAttribute("renewal") @Valid RenewalInfo renewal,@Valid ApplicantInfo applicant,@PathVariable Long id , @PathVariable String rstatus, @PathVariable Long pid,
									
									BindingResult result,HttpServletRequest request){
		
		Date d=new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da=formatter.format(d);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		System.out.println("inside checking");
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		String rolename=role.getRole_name();
		System.out.println("status in renewal check:"+rstatus);
		System.out.println("PREVIOUS ID IN PREVIEW:"+pid);
		System.out.println("status in preview" +renewal.getStatus());
		/*DOCUMENTS-VIEW*/
		
		List<DocumentsInfo> doc = renewalservice.getAllDocumentsRenewal(id);
		
		/*DOCUMENTS-VIEW*/
		
	/*PREVIOUS-DOCUMENTS-VIEW*/
		List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(pid);
		
		
		/*PREVIOUS-DOCUMENTS-VIEW*/
		
		Long category_id = renewal.getVisainfo().getCategory();
		String category=visaapplicationservice.getCategorybyName(category_id);
		
		
		Long yr=renewal.getVisainfo().getDuration_type();

		
		if(rstatus.trim().equals("re_dirapproval1"))
		{
						
			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				return new ModelAndView("visa-renewal-director-approval");
			}
			System.out.println("Renewal ID:"+renewal.getId());
			System.out.println("Renewal Applicant Id :"+renewal.getApplicant_id());
			System.out.println("inside dir approval1 preview"+renewal.getDir_approval());
			System.out.println("inside dirapproval1 preview");
			applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
	//Expiry date edit		
			Long othr=renewal.getVisainfo().getDuration();
			 
			 if(othr!=null)
			 {
				if(othr==0)
				{
					Long type=renewal.getVisainfo().getDuration_type();
					Long mon=renewal.getVisainfo().getMonths();
					if(type==0)
					{
						Long year= mon*12;
						renewal.getVisainfo().setDuration(year);
						
					}
					if(type==1)
					{
						renewal.getVisainfo().setDuration(mon);
					}
					
				}
			 }
				
				System.out.println("Stsus in renewal before update check:"+rstatus);
				renewalservice.updateVisaRenewal(renewal);
			 ModelAndView modelview = new ModelAndView("pending_renewal_preview");
			 //renewal.setStatus("re_invoiced");
			 
			modelview.addObject("type", yr); 
			modelview.addObject("user",user);
			modelview.addObject("category", category);
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal", renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			//renewalservice.updateVisaRenewal(renewal);
			modelview.addObject("rstatus",rstatus);
			
			return modelview;
			
			
		}
		
		
		
		if(rstatus.trim().equals("re_geninvoice"))
		{
			System.out.println("INSIDE RENEWAL GEN PREVIEW");
			
			//Date d=new Date();
			String remarks=renewal.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=renewal.getOfficer_name();
			System.out.println("officer in invoiced submit"+remarks);
			String oldremark=renewal.getRemark_details();
		
/*			renewal.setRemark_details("Remarks:"+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
*/
			renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);

			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				return new ModelAndView("visa-renewal-director-approval");
			}
			
			System.out.println("inside dir approval1"+renewal.getDir_approval());
			System.out.println("inside re_geninvoice preview");
			applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			ModelAndView modelview = new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");
			renewal.setStatus("re_invoiced");
			//modelview.addObject("category",category);
			modelview.addObject("type", yr);
			modelview.addObject("user",user);
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal", renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			modelview.addObject("rstatus",rstatus);
			renewal.getPaymentinfo().setIs_invoiced(1);
			
			
			//INVOICE 
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
			String invoice_format = vti.getInvoice_format();
			String visa_type=renewal.getVisainfo().getVisa_type();
		    Long countofvisa=visaapplicationservice.getCountofInvoicedinIssued2(visa_type,renewal.getVisainfo().getClassification());
			System.out.println("COUNT OF VISA IN INVOICED"+countofvisa);
			String counts=String.format("%04d",countofvisa+1);
			
			String invoice_number=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
			System.out.println("INVOICE NUMBER IN GEN SUBMIT"+invoice_number);
			renewal.getPaymentinfo().setInvoice_no(invoice_number);
			//INVOICE
			
			
			renewalservice.updateVisaRenewal(renewal);
			return modelview;
			
			
		}
		

		
		 if(rstatus.trim().equals("re_dirapproval2"))
		{
			System.out.println("YES");

			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				return new ModelAndView("visa-renewal-director-approval");
			}
			
			System.out.println("inside re_dirapproval2 preview");
			//System.out.println("idd:"+renewal.getApplicant_id());
			applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			
			ModelAndView modelview = new ModelAndView("visa-renewal-issue-renew-visa");
			
		/*	*//****
			 * Generating Visa Number
			 *//*
			Long visa_type = renewal.getVisainfo().getVisa_type();
			String visa_type_name = renewalservice.renewalTypeName(visa_type);
			String visaNumber = "NR/RE/APR/17/"+visa_type_name+"/"+renewal.getId();
			System.out.println("new visa number"+visaNumber);
			renewal.getVisainfo().setVisa_number(visaNumber);
			*/
			 System.out.println("VISA NUMBER IN PENDING2 POST"+renewal.getVisainfo().getVisa_number());
			
			
			modelview.addObject("type", yr);
			modelview.addObject("user",user);
			modelview.addObject("category",category);
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal", renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",id);
			return modelview;
			
			
		}
	/*	else*/
		 
		 
		 //Date d=new Date();
			

			String remarks=renewal.getRemarks();
			System.out.println("reason in final approval"+remarks);
			
			String officer=renewal.getOfficer_name();
			System.out.println("officer in invoiced submit"+remarks);
			
			String oldremark=renewal.getRemark_details();
		
/*			renewal.setRemark_details("Remarks:"+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
*/
			//renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			//renewal.setRemark_details(""+remarks+" - Officer: "+users+" - Date: "+da+",Status:Check Eligibility"+"\n"+oldremark);

			
		 Long othr=renewal.getVisainfo().getDuration();
		 
		 if(othr!=null)
		 {
			if(othr==0)
			{
				Long type=renewal.getVisainfo().getDuration_type();
				Long mon=renewal.getVisainfo().getMonths();
				if(type==0)
				{
					Long year= mon*12;
					renewal.getVisainfo().setDuration(year);
					
				}
				if(type==1)
				{
					renewal.getVisainfo().setDuration(mon);
				}
				
			}
			
			System.out.println("Stsus in renewal before update check:"+rstatus);
			renewalservice.updateVisaRenewal(renewal);
			System.out.println("Classification value in renewal:"+renewal.getVisainfo().getClassification());
			System.out.println("sttaus without update:"+renewal.getStatus());
			
			
		 }
			System.out.println("Stsus in renewal  after update check:"+rstatus);
			//System.out.println("approval"+renewal.getDir_approval());
	System.out.println("is eligible in preview"+renewal.getVisainfo().isRenewal());
	System.out.println("inside dir_approval1 preview");
	System.out.println("Renewal Id in appro"+renewal.getApplicant_id());
	applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
	ModelAndView modelview = new ModelAndView("visa-renewal-director-approval-preview");
	
	modelview.addObject("type", yr);
	modelview.addObject("user",user);
	modelview.addObject("category",category);
	modelview.addObject("rstatus", rstatus);
	modelview.addObject("pdocuments", pdoc);
	modelview.addObject("documents", doc);
	modelview.addObject("applicant", applicant);
	modelview.addObject("renewal", renewal);
	modelview.addObject("id",id);
	return modelview;
	
	/*if("Approve"!=dir_approval)
	{
	   applicantInfo.setStatus("canceld");
	   visaapplicationservice.updateApplicant(applicantInfo);
	   modelview.addObject("status",status);
	System.out.println("sta"+status);
	System.out.println("st"+applicantInfo.getStatus());
	return modelview;
	   
	}*/
	
	
}
	
	//SUBMIT
	
	@RequestMapping(value="/directorapproval/{id}/{rstatus}/{pid}/preview/submit", method=RequestMethod.POST)
	public ModelAndView preview_director_approval_submit(@ModelAttribute("renewal") @Valid RenewalInfo renewal,@Valid ApplicantInfo applicant, @PathVariable Long id , @PathVariable String rstatus,@PathVariable Long pid,BindingResult result,HttpServletRequest request 
									
									){
		
		 Date d=new Date();
		 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		 String da=formatter.format(d);
		 System.out.println("APPLICNT ID IN SUBMIT"+renewal.getApplicant_id());
		
		//Date d=new Date();
		
        /*PREVIOUS-DOCUMENTS-VIEW*/
		
		 List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(pid);
		
		/*PREVIOUS-DOCUMENTS-VIEW*/
		
		
		
		System.out.println("PREVIOUS ID IN SUBMIT:"+pid);

		
		if(rstatus.trim().equals("re_dirapproval1"))//Dirapproval
		{
			
			double payment=renewal.getPaymentinfo().getTotal_amount().doubleValue();
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println(user.getRole_id());
			System.out.println("inside director1 submit");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME in director"+users);
			String remarks=renewal.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=renewal.getOfficer_name();
			System.out.println("officer in submit approval1"+remarks);
			String oldremark=renewal.getRemark_details();
			System.out.println("USER_NAME"+users);
/*			renewal.setRemark_details("Remarks:"+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
*/			
			System.out.println("dir_id in approval1 submit:"+user.getId());
			Long dir_id=user.getId();
			//renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			renewal.setRemark_details(""+remarks+" - Officer: "+users+" - Date: "+da+",Status:Pending Initial Approval"+"\n"+oldremark);


			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				return new ModelAndView("visa-renewal-director-approval");
			}
			
			
			int dir_approval=renewal.getDir_approval();
			//int dir_approval=renewal.getVisainfo().getDirector_approval();
			System.out.println("approval1 in renewal"+renewal.getDir_approval());
			//System.out.println("approval1 in renewal"+renewal.getVisainfo().getDirector_approval());
			ModelAndView modelview=new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");
			//long aid=renewal.getApplicant_id();
			RenewalInfo renewals=renewalservice.renewal(id);
			
			//applicant=visaapplicationservice.getapplicant(renewals.getApplicant_id());
			 Long app_id=renewals.getApplicant_id();
			  System.out.println("renewal applicant id:"+app_id);
			 renewal.setApplicant_id(app_id);
			//renewal=renewalservice.renewal(id);
			
				
			
				if(1==dir_approval){
					renewal.setStatus("Rejected");
				}
				else if(0==dir_approval)
				{
					
					int fee_waiver=renewal.getVisainfo().getFee_waiver();
					System.out.println("FEE WAIVER IN RENEWAL"+fee_waiver);
					if(fee_waiver==1 || 0==payment){
						renewal.setStatus("re_dirapproval2");

					}else{
						renewal.setStatus("re_geninvoice");

					}
				}
				else
				{
					renewal.setStatus("need_dtl_initial");
				}
				
				renewal.getVisainfo().setDirector_id(dir_id);
				DateFormat dateFormat = new SimpleDateFormat("yy");
				Date date = new Date();
				
				VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
				String invoice_format = vti.getInvoice_format();
                Long countofvisa=visaapplicationservice.getCountofInvoicedinIssued2(renewal.getVisainfo().getVisa_type(),renewal.getVisainfo().getClassification());
                System.out.println("NEW COUNT IS"+countofvisa);
				//Long countofvisa=visaapplicationservice.getCountofInvoicedinRenewed2(renewal.getVisainfo().getVisa_type(),renewal.getVisainfo().getClassification());
				System.out.println("COUNT OF VISA IN PENDING1 SUBMIT"+countofvisa);
				String counts=String.format("%04d",countofvisa+1);
					
				String 	invoice_no=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
				
				System.out.println("INVOICE_NO IN PRNDING1 SUBMIT"+invoice_no);
				
				//renewal.getPaymentinfo().setInvoice_no(invoice_no);
				
				
				
				renewalservice.updateVisaRenewal(renewal);
				modelview.addObject("user",user);
				modelview.addObject("id",id);
			   modelview.addObject("rstatus",rstatus);
				logger.info("***********************************RENEWAL FIRST APPROVAL SUBMITTED BY :::"+user.getName()+"status:::"+renewal.getStatus()+"**********************************************");

			return modelview;
		}
		
		
		
		//need further submit
		if(rstatus.trim().equals("need_dtl_initial"))
		{
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println(user.getRole_id());
			System.out.println("inside director1 submit");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			String remarks=renewal.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=renewal.getOfficer_name();
			System.out.println("officer in submit need initial"+remarks);
			String oldremark=renewal.getRemark_details();
			System.out.println("USER_NAME"+users);
			//renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			renewal.setRemark_details(""+remarks+" - Officer: "+users+" - Date: "+da+",Status:Need further details initial"+"\n"+oldremark);

			
			int fee_waiver=renewal.getVisainfo().getFee_waiver();
			System.out.println("inside need final submit fee_waiver"+fee_waiver);
			double payment=renewal.getPaymentinfo().getTotal_amount().doubleValue();
			System.out.println("VISA FEE IN NEED DTL INITIAL SUBMIT"+payment);
			ModelAndView modelview=new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");
			// renewal=renewalservice.renewal(id);
			
			if(fee_waiver==1 || 0==payment)
				{
					renewal.setStatus("re_dirapproval2");

					
				}
				
				else if(fee_waiver==0){
					renewal.setStatus("re_dirapproval1");

				}
				
			 
			
			
/*			renewal.setStatus("re_dirapproval1");
*/			renewalservice.updateVisaRenewal(renewal);
			modelview.addObject("user",user);
			modelview.addObject("rstatus",rstatus);
			logger.info("***********************************RENEWAL NEED DETAIL INITIAL SUBMITTED  BY :::"+user.getName()+"status:::"+renewal.getStatus()+"**********************************************");

			return modelview;
		}
		
		
		if(rstatus.trim().equals("need_dtl_final"))
		{
			ModelAndView modelview=new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println(user.getRole_id());
			System.out.println("inside director1 submit");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();			
			String remarks=renewal.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=renewal.getOfficer_name();
			System.out.println("officer in need final approval1"+remarks);
			String oldremark=renewal.getRemark_details();
/*			renewal.setRemark_details("Remarks:"+remarks+" - Officer: "+users+" - Date: "+d+"\n"+oldremark);
*/
			//renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			renewal.setRemark_details(""+remarks+" - Officer: "+users+" - Date: "+da+",Status:Need further details final"+"\n"+oldremark);

			int fee_waiver=renewal.getVisainfo().getFee_waiver();
			System.out.println("inside need final submit fee_waiver"+fee_waiver);
			double payment=renewal.getPaymentinfo().getTotal_amount().doubleValue();
			System.out.println("VISA FEE IN NEED DTL FINAL SUBMIT"+payment);
		//now	renewal=renewalservice.renewal(id);
			//Integer payment_id=renewalservice.getpaymentId(id);
			Integer payment_id=renewal.getPaymentinfo().getIs_invoiced();
			System.out.println("RENEWAL IS INVOICED VALUE"+payment_id);
			if(0!=payment_id){
				 System.out.println("inside not null payment id:"+payment_id);
				 renewal.setStatus("re_dirapproval2");
				
			}
			
			else if(0 == payment_id)
			{
				System.out.println("INSIDE PAYMENT ID NULL");
				
			 if(fee_waiver==1 || 0==payment)
	           {
				 System.out.println("inside fee waiver need final post");
				 renewal.setStatus("re_dirapproval2");
	           }
     

			 if(fee_waiver==0 && 0!=payment)
			 {
			 System.out.println("inside not fee waiver need final post");
			renewal.setStatus("re_dirapproval1");
			 }
			}
			
			/*if(fee_waiver == 1)
			{
				renewal.setStatus("re_dirapproval2");
			}
			else if(fee_waiver== 0)
			{
				renewal.setStatus("re_dirapproval1");
			}*/
			
			//	renewal.setStatus("re_dirapproval2");
				renewalservice.updateVisaRenewal(renewal);
				modelview.addObject("rstatus",rstatus);
				modelview.addObject("user",user);
				logger.info("***********************************RENEWAL NEED DETAIL FINAL SUBMITTED  BY :::"+user.getName()+"status:::"+renewal.getStatus()+"**********************************************");

				return modelview;
		}
		

		
		else if(rstatus.trim().equals("re_invoiced"))
		{
			
			System.out.println("INSIDE INVOICED SUBMIT");
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println(user.getRole_id());
			System.out.println("inside director1 submit");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();			
			String remarks=renewal.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=renewal.getOfficer_name();
			System.out.println("officer in need final approval1"+remarks);
			String oldremark=renewal.getRemark_details();
			//renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			renewal.setRemark_details(""+remarks+" - Officer: "+users+" - Date: "+da+",Status:Invoiced"+"\n"+oldremark);

			
			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				return new ModelAndView("visa-renewal-director-approval");
			}
			
			 System.out.println("inside re_invoiced submit");
			 ModelAndView modelview = new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");
			 RenewalInfo renewals=renewalservice.renewal(id);
			 Long app_id=renewals.getApplicant_id();
			 Long pay_id=renewals.getPaymentinfo().getId();
			 System.out.println("payment id:"+pay_id);
			 renewal.getPaymentinfo().setId(pay_id);
			 System.out.println("renewal applicant id:"+app_id);
			 renewal.setApplicant_id(app_id);
			   // renewal=renewalservice.renewal(id);
			 renewal.setStatus("re_dirapproval2");
		        //renewal.setApplicant_id(id);
			 renewalservice.updateVisaRenewal(renewal);
			 System.out.println("AFTERF UPDATE IN INVOICED STATUS"+renewal.getStatus());
			 modelview.addObject("user",user);
			 modelview.addObject("rstatus", rstatus);
				logger.info("***********************************RENEWAL UPLOAD PAYMENT SUBMITTED  BY :::"+user.getName()+"status:::"+renewal.getStatus()+"**********************************************");

			 return modelview;	
		}
		
		else if(rstatus.trim().equals("re_dirapproval2"))
			
		{
			System.out.println("Officer Name is :"+renewal.getOfficer_name());
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println(user.getRole_id());
			System.out.println("inside director1 submit");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			Long dir_id=user.getId();
			String remarks=renewal.getRemarks();
			System.out.println("reason in final approval"+remarks);
			String officer=renewal.getOfficer_name();
			System.out.println("officer in need final approval1"+remarks);
			String oldremark=renewal.getRemark_details();
			//renewal.setRemark_details("Remarks:"+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			//renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			renewal.setRemark_details(""+remarks+" - Officer: "+users+" - Date: "+da+",Status:Pending Final Approval"+"\n"+oldremark);
			String new_visa_number=renewal.getVisainfo().getVisa_number();
			System.out.println("new visa number in submit:"+renewal.getVisainfo().getVisa_number());
			System.out.println("inside re_dirapproval2 submit");
			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				//return new ModelAndView("visa-renewal-director-approval");
			}
			
			 ModelAndView modelview = new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");
			 RenewalInfo renewals=renewalservice.renewal(id);
		     int fee_waiver=renewal.getVisainfo().getFee_waiver();
		     if(fee_waiver==0)
		     {
		    	 Long pay_id=renewals.getPaymentinfo().getId();
			 System.out.println("payment id in approval2:"+pay_id);
			//renewal.getPaymentinfo().setId(pay_id);
			 renewal.setPaymentinfo(renewalservice.getpayment(pay_id));
		     }
			
			 Long app_id=renewals.getApplicant_id();
			 System.out.println("renewal applicant id:"+app_id);
			 renewal.setApplicant_id(app_id);
			 int final_approval=renewal.getFin_director_approval();
			 System.out.println("final approval:"+final_approval);
			 System.out.println("errprs"+result.toString());
				 //renewal=renewalservice.renewal(id);
				
				 if(1==final_approval)
				
					{
					  System.out.println("inside final approval check if");
						renewal.setStatus("Rejected");
						
					}
				 
				 
				 else if(0==final_approval)
					{
						 System.out.println("inside final approval check else");
						renewal.setStatus("re_renew_visa");
					}
					else
					{
						renewal.setStatus("need_dtl_final");
					}
					
						 System.out.println(" updating");
						//renewal.setStatus("re_renew_visa");
					
				 //renewal.setStatus("re_renew_visa");
		       // renewal.setApplicant_id(id);
				System.out.println("BEFORE UPDATE VISA NUMBER IN PENDING2 SUBMIT"+renewal.getVisainfo().getVisa_number());
				
				//setting visa number
				String visa_type = renewal.getVisainfo().getVisa_type();
				DateFormat dateFormat = new SimpleDateFormat("yy");
				Date date = new Date();
				System.out.println(dateFormat.format(date));
				VisaTypeInfo vt = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
				String visa_format =vt.getRenewal_format();
				Long countofvisa=visaapplicationservice.getCountofRenewedVisa(visa_type, renewal.getVisainfo().getClassification());
				System.out.println("COUNT OF RENEWED VISA IN RENEWAL"+countofvisa);
				String counts=String.format("%04d",countofvisa+1);
				System.out.println("APPENDING COUNT IN RENEWAL IS"+counts);
				String visaNumber = visa_format+"-"+dateFormat.format(date)+"-"+counts;
				System.out.println("new visa number"+visaNumber);
				//renewal.getVisainfo().setVisa_number(visaNumber);
				//setting visa number
				System.out.println("dir id in renewal approval2 submit:"+dir_id);
				renewal.getVisainfo().setDirector_id(dir_id);
				renewalservice.updateVisaRenewal(renewal);
				System.out.println("AFTER UPDATE VISA NUMBER IN PENDING2 SUBMIT"+renewals.getVisainfo().getVisa_number());
				modelview.addObject("rstatus", rstatus);
				modelview.addObject("user",user);
				logger.info("***********************************RENEWAL FINAL  APPROVAL  SUBMITTED BY :::"+user.getName()+"status:::"+renewal.getStatus()+"**********************************************");

				return modelview;	
		}
		
		
		
		
		
else if(rstatus.trim().equals("re_renew_visa"))
	
	
			
		{
	
	System.out.println("INSIDE RENEW VISA SUBMIT");
			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				return new ModelAndView("visa-renewal-director-approval");
			}
			
			 ModelAndView modelview = new ModelAndView("redirect:/visa/renewal/listapplications?rstatus=null");   /**/
			// renewal=renewalservice.renewal(id);
			/* int final_approval=renewal.getFin_director_approval();
			System.out.println("final approval:"+final_approval);
			 System.out.println("errprs"+result.toString());
				
				
				 if(0==final_approval)
				
					{
					  System.out.println("inside final approval check if");
						renewal.setStatus("Rejected");
						
					}
					else
					{
						 System.out.println("inside final approval check else");
						renewal.setStatus("re_renew_visa");
					}*/
			 

			/* long dur=renewal.getVisainfo().getDuration();
			 DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date date = new Date();
				///dateFormat.format(date);
				System.out.println("Date is :"+date);
				  Date dateAsObj = null;
				try {
					dateAsObj = dateFormat.parse(dateFormat.format(date));
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			        Calendar cal = Calendar.getInstance();
			        cal.setTime(dateAsObj);
			        cal.add(Calendar.MONTH, ((int)dur));
			        cal.add(Calendar.DATE, -1);

			        Date dateAsObjAfterAMonth = cal.getTime() ;
				renewal.getVisainfo().setIssued_date(date);
				renewal.getVisainfo().setExpiry_date(cal.getTime());*/
			 
			 Date date= new Date();
			 renewal.getVisainfo().setIssued_date(date);
			 
			 Long user_id = (Long) request.getSession().getAttribute("USERID");
			 Users user = authenticationService.getuser(user_id);
			 
			 
			 
				 renewal.setStatus("renewed");
				 //renewal.getVisainfo().setStatus("renewed");
				 
		       // renewal.setApplicant_id(id);
				renewalservice.updateVisaRenewal(renewal);
				
				System.out.println("APPLICANT ID IN RENEW SUBMIT "+renewal.getApplicant_id());
				
				ApplicantInfo applicant1=visaapplicationservice.getapplicant(renewal.getApplicant_id());

				int renewed=1;
				
				applicant1.getVisainfo().setIs_renewed(renewed);
				visaapplicationservice.updateApplicant(applicant1);
				
				modelview.addObject("user",user);
				modelview.addObject("rstatus", rstatus);
				logger.info("***********************************RENEWAL FINAL ISSUE SUBMITTED   BY :::"+user.getName()+"status:::"+renewal.getStatus()+"**********************************************");

				return modelview;	
		}
		
		
		
		
		else if(rstatus.trim().equals("check_eligibility")) // re_dirapproval1 
		{
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println(user.getRole_id());
			System.out.println("inside director1 submit");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME in director"+users);
			String remarks=renewal.getRemarks();
			System.out.println("remark in check before submit "+remarks);
			String officer=renewal.getOfficer_name();
			System.out.println("officer in check submit"+remarks);
			System.out.println("USER_NAME"+users);
			String oldremark=renewal.getRemark_details();
			
/*			renewal.setRemark_details("Remarks:"+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
*/
			//renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date: "+da+"\n"+oldremark);
			renewal.setRemark_details(""+remarks+" - Officer: "+users+" - Date: "+da+",Status:Check Eligibility"+"\n"+oldremark);
			if(result.hasErrors()){
				System.out.println("Error is "+ result.toString());
				return new ModelAndView("visa-renewal-director-approval");
			}
			
			 ModelAndView modelview = new ModelAndView("redirect:/visa/renewal/listapplications");
			
			boolean is_eligible=renewal.getVisainfo().isRenewal();
			System.out.println("Is eligible submit"+ renewal.getVisainfo().isRenewal());
			System.out.println("inside re_dirapproval submit");
			int fee_wavier=renewal.getVisainfo().getFee_waiver();
			System.out.println("submit fee waiver:"+fee_wavier);
			double payment=renewal.getPaymentinfo().getTotal_amount().doubleValue();
			System.out.println("VISA FEE IN NEED DTL INITIAL SUBMIT"+payment);
		
		    RenewalInfo renewals=renewalservice.renewal(id);
		   // renewal=renewalservice.renewal(id);
	    // System.out.println("renwal status:"+renewal.getDir_approval());
		 // applicant=visaapplicationservice.getapplicant(renewal.getApplicant_id());
		  Long app_id=renewals.getApplicant_id();
		  System.out.println("renewal applicant id:"+app_id);
		  renewal.setApplicant_id(app_id);
		  System.out.println("applicantid:"+app_id);
		  if(true==is_eligible)
		
			{
			  System.out.println("inside approval check if");
				renewal.setStatus("cancelled");
				//renewalservice.updateVisaRenewal(renewal);
				// modelview.addObject("rstatus", rstatus);
				 //return modelview;
				
			}
		  else 
			{
				 System.out.println("inside approval check else");
				
			

		  if(1==fee_wavier || 0==payment)
		  {
			  renewal.setStatus("re_dirapproval2");
				// renewalservice.updateVisaRenewal(renewal);
				// modelview.addObject("rstatus", rstatus);
		  }
		  else
		  {
			  renewal.setStatus("re_dirapproval1");
		  }
			
		 //renewal.setStatus("re_geninvoice");
		 renewalservice.updateVisaRenewal(renewal);
		// modelview.addObject("rstatus", rstatus);
		 return modelview;
		 
			}
		  renewalservice.updateVisaRenewal(renewal);
		  System.out.println("status after check update:"+renewal.getStatus());
		  modelview.addObject("user",user);
		  modelview.addObject("rstatus", rstatus);
			logger.info("***********************************RENEWAL CHECK SUBMITTED  BY :::"+user.getName()+"status:::"+renewal.getStatus()+"**********************************************");

		  return modelview;
		}
		else
			return new ModelAndView("renewal_request");
}
	
	
	
	
	@RequestMapping(value="/renewal/addmore/{id}", method=RequestMethod.POST)
	public ModelAndView add_more_renewal(@RequestParam(value="files", required=false, defaultValue="") MultipartFile files[],
			@RequestParam(value="doc_type", required=false, defaultValue="") String[] doc_type,@PathVariable Long id,
			@RequestParam(value="page_path", required=false, defaultValue="") String page_path){
		System.out.println("INSIDE NEW CONTROLLER");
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
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("Default value is :"+ doc_type[i]);
				System.out.println("File is :"+files[i].getOriginalFilename());
				DocumentsInfo doc = new DocumentsInfo();
				doc.setDoc_type(doc_type[i]);
				doc.setFile_name(files[i].getOriginalFilename());
				docs.add(doc);
			    //doc.setApplicant_id(id);
				doc.setRenewal_id(id);
			    docs.add(doc);
				
			}
				
		}
		if(docs != null){
			visaapplicationservice.saveDocuments(docs);
			
			
		}
		
		
		//return null;
		ModelAndView modelview = new ModelAndView("redirect:"+page_path);
		return modelview;
		
	}
	
	
	@RequestMapping(value="/view_renewal_history",method=RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> history(Model model,@RequestParam(value="passport_num") String passport, HttpServletRequest 
		    request, HttpServletResponse response) 
	{
		System.out.println("inside history controller");
		List<ApplicantInfo> applicantList=renewalservice.getRenewalViewhist(passport);
		//List<ApplicantInfo> applicantList=visaapplicationservice.getViewhist(passport);
		System.out.println(applicantList.toString());
		/*if(applicantList.size()>0){
			Collections.reverse(applicantList);
		}*/
		return applicantList;
		
	}
	@RequestMapping(value="/view_renewal_history/preview",method=RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> history_preview(Model model,@RequestParam(value="passport_num") String passport, HttpServletRequest 
		    request, HttpServletResponse response) 
	{

		List<ApplicantInfo> applicantList=renewalservice.getRenewalViewhist(passport);
		System.out.println(applicantList.toString());
		/*if(applicantList.size()>0){
			Collections.reverse(applicantList);
		}*/
		return applicantList;
		
	}
	
	
	
	@RequestMapping(value="/renewal_passdetails",method=RequestMethod.POST)
	@ResponseBody
	public List<PassportInfo> details(Model model,@RequestParam(value="passport_num") String passport ,@RequestParam(value="rev_id",required=false,defaultValue="") Long revid, HttpServletRequest 
		    request, HttpServletResponse response) 
	{

		
		List<PassportInfo> listPassport = visaapplicationservice.getPassportHistory(passport);
		for (PassportInfo passportInfo : listPassport) {
			System.out.println("Passport Number is :"+passportInfo.getPassport_num());
			System.out.println("First Name is :"+passportInfo.getFirst_name());
		}
		
		
		/*if(Reevidence_id!=null)
		{
			System.out.println("INSIDE RENEWAL PASS IF");
			
			List<ApplicantInfo> applicantList1=visaapplicationservice.getViewhist(passport, revid);
			
			return applicantList1;

		}
		
		List<ApplicantInfo> applicantList=visaapplicationservice.getViewhist(passport);

		
		//List<ApplicantInfo> applicantList=visaapplicationservice.getdetails(passport);	
		
		
		//List<ApplicantInfo> applicantList=renewalservice.getRenewalPassdetails(passport);	
		System.out.println(applicantList.toString());*/
		
		/*if(listPassport.size()>0){
			Collections.reverse(listPassport);
		}*/
		return listPassport;
		
	}
	
	
	@RequestMapping(value="/renewal_passdetails/preview",method=RequestMethod.POST)
	@ResponseBody
	public List<PassportInfo> details_preview(Model model,@RequestParam(value="passport_num") String passport,@RequestParam(value="rev_id",required=false,defaultValue="") Long revid, HttpServletRequest 
		    request, HttpServletResponse response) 
	{

		/*Long Reevidence_id=revid;
		System.out.println("RE-EVIDENCE ID IN RENEWAL PREVIEW:"+Reevidence_id);
		
		if(Reevidence_id!=null)
		{
			System.out.println("INSIDE RENEWAL PASS IF");
			
			List<ApplicantInfo> applicantList1=visaapplicationservice.getViewhist(passport, revid);
			
			return applicantList1;

		}
		
		
		List<ApplicantInfo> applicantList=visaapplicationservice.getViewhist(passport);

		
		//List<ApplicantInfo> applicantList=renewalservice.getRenewalPassdetails(passport);	
		System.out.println(applicantList.toString());*/
		List<PassportInfo> listPassport = visaapplicationservice.getPassportHistory(passport);
		for (PassportInfo passportInfo : listPassport) {
			System.out.println("Passport Number is :"+passportInfo.getPassport_num());
			System.out.println("First Name is :"+passportInfo.getFirst_name());
		}
		
		if(listPassport.size()>0){
			Collections.reverse(listPassport);
		}
		return listPassport;
		
	}
	
	
	@RequestMapping(value="/delete_receiptr",method=RequestMethod.POST)
	@ResponseBody
	public boolean delete_receipt(Model model,@RequestParam(value="doc_id") Long delete_id, HttpServletRequest 
		    request, HttpServletResponse response)
	{
		
		System.out.println("delete id value in renewal:"+delete_id);
		
		RenewalInfo renewalInfo=renewalservice.renewal(delete_id);
		Long pay_id=renewalInfo.getPaymentinfo().getId();
		System.out.println("Payment id in renewal"+pay_id);
		boolean delete=renewalservice.deleteReceipt(pay_id);
		
		if(delete)
		{
			return true;
		}
		
		else
		{
			return false;
		
		}
			
	}
	@RequestMapping(value="/delete",method=RequestMethod.POST)
	@ResponseBody
	public boolean delete(Model model,@RequestParam(value="doc_id") Long delete_id, HttpServletRequest 
		    request, HttpServletResponse response)
	{
		
		System.out.println("delete id value in renewal:"+delete_id);
		
		RenewalInfo renewalInfo=renewalservice.renewal(delete_id);
		//Long pay_id=renewalInfo.getPaymentinfo().getId();
		//System.out.println("Payment id in renewal"+pay_id);
		boolean delete=renewalservice.deletedoc(delete_id);
		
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