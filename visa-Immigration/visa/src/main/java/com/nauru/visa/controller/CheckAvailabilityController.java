package com.nauru.visa.controller;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.velocity.runtime.directive.Foreach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;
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
import org.springframework.web.servlet.ModelAndView;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.AuthenticationService;
//import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.utils.CountsUtils;
import com.nauru.visa.validator.ApplicantFormValidator;

import javassist.bytecode.Descriptor.Iterator;

import org.apache.log4j.Logger;

@Controller
@RequestMapping(value = "/visa/checkavailability")
public class CheckAvailabilityController {

	@Autowired
	public VisaApplicationService visaapplicationservice;

	@Autowired
	public AuthenticationService authenticationService;
	@Autowired
	public ApplicantFormValidator applicantformvalidator;
	@Autowired
	private PlatformTransactionManager transactionManager;

	@InitBinder
	public void initBinder(WebDataBinder webDataBinder) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
		dateFormat.setLenient(false);
		// webDataBinder.
		webDataBinder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
	}

	/*
	 * @InitBinder public void initBinder(WebDataBinder binder) {
	 * System.out.println("Binder Executed"+binder.getObjectName());
	 * CustomDateEditor editor = new CustomDateEditor(new
	 * SimpleDateFormat("dd-MMM-yyyy"), true);
	 * System.out.println("Editor is "+editor);
	 * binder.registerCustomEditor(Date.class, editor); }
	 */
	private Logger logger = Logger.getLogger(CheckAvailabilityController.class);

	@RequestMapping(value = "/directorapproval/edit/{id}/{status}", method = RequestMethod.GET)
	public ModelAndView director_approval_edit(@PathVariable Long id, @PathVariable String status,
			HttpServletRequest request) {

		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter.format(d);
		List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();
		if (status.trim().equals("check")) {
			// DOCUMENTS VIEW STARTS
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			VisaTypeInfo vt = visaapplicationservice.getvisatypebyId(applicantInfo.getVisainfo().getCategory());
			String classification = vt.getClassification();
			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);
			// Long sav_id =visaapplicationservice.saveVisaApplication(applicantInfo);
			// System.out.println("Save Id in check is :"+sav_id);
			String passport_num = applicantInfo.getPassport_info().getPassport_num();
			// Long previouspassid=visaapplicationservice.getPreviousPassId(passport_num);
			// System.out.println("PREVPASSID"+previouspassid);
			// ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			// Date d=new Date();
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			String rolename = role.getRole_name();
			ModelAndView modelview = new ModelAndView("visa_check_eligibility");
			// ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			// List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);

			// modelview.addObject("prepassid", previouspassid);
			modelview.addObject("user", user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("category", category);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("date", da);
			modelview.addObject("username", user.getName());
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("documents", doc);
			modelview.addObject("status", status);
			logger.info("*************************Check eligibility opened:::" + user.getName() + "STATUS:::::" + status
					+ "**********************");
			return modelview;

		}

		return null;
	}

	@Transactional
	@RequestMapping(value = "/directorapproval/{id}/{status}", method = RequestMethod.GET)
	public ModelAndView director_approval(@PathVariable Long id, @PathVariable String status,
			HttpServletRequest request) {

		Date d = new Date();
		SimpleDateFormat formatter1 = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter1.format(d);
		/* ApplicantInfo appli=visaapplicationservice.getapplicant(id); */

		List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();

		/*
		 * Long category_id = appli.getVisainfo().getCategory(); String
		 * category=visaapplicationservice.getCategorybyName( category_id);
		 */
		if (status.trim().equals("check")) {
			// DOCUMENTS VIEW STARTS
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);
			// Long sav_id =visaapplicationservice.saveVisaApplication(applicantInfo);
			// System.out.println("Save Id in check is :"+sav_id);
			String passport_num = applicantInfo.getPassport_info().getPassport_num();
			System.out.println(passport_num);
			Long previouspassid = visaapplicationservice.getPreviousPassId(passport_num);
			System.out.println(previouspassid);
			// ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			String date = d.toString();
			String split[] = date.split(" ");
			String day = split[0];
			String month = split[1];
			String dates = split[2];
			String year = split[5];
			String time = split[3];
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			String rolename = role.getRole_name();
			String officer_name = applicantInfo.getOfficer_name();
			List<String> name = authenticationService.getNames();
			Long type = applicantInfo.getVisainfo().getDuration_type();
			List<Users> names = authenticationService.getNamesof(officer_name, 5);
			ModelAndView modelview = new ModelAndView("visa_check_eligibility");
			// ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			// List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			modelview.addObject("prepassid", previouspassid);
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("username", names);
			modelview.addObject("username_only", name);
			modelview.addObject("category", category);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("date", da);
			modelview.addObject("username1", user.getName());
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("documents", doc);
			modelview.addObject("status", status);
			logger.info("*************************Check eligibility opened:::" + user.getName() + "STATUS:::" + status
					+ "**********************");
			return modelview;
			// return new ModelAndView("visa_check_eligibility");
		} // Director Approval - IDirapproval
		else if (status.trim().equals("pending_approval1")) {// Dirapproval

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			String rolename = role.getRole_name();
			ModelAndView modelview = new ModelAndView("pending_approval");// visa-invoice-form
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long type = applicantInfo.getVisainfo().getDuration_type();
			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);

			// DOCUMENTS VIEW STARTS

			// ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			// DOCUMENTS VIEW ENDS
			// USERS LIST STARTS

			String officer_name = applicantInfo.getOfficer_name();
			List<String> name = authenticationService.getNames();
			List<Users> names = authenticationService.getNamesof(officer_name, 5);

			// USERS LIST ENDS
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("category", category);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("date", da);
			modelview.addObject("username1", user.getName());
			modelview.addObject("username_only", name);
			modelview.addObject("username", names);
			modelview.addObject("documents", doc);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);
			logger.info("*************************FIRST PENDING APPROVAL OPENED:::" + user.getName() + "STATUS::::"
					+ status + "**********************");

			return modelview;

		}
        
		else if (status.trim().equals("geninvoice"))// geninvoice
		{
			ModelAndView modelview = new ModelAndView("visa-invoice-form");// preview-invoice
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long type = applicantInfo.getVisainfo().getDuration_type();
			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			String rolename = role.getRole_name();
			// Date d=new Date();
			// DOCUMENTS VIEW STARTS
			// ApplicantInfo applicantInfo=visaapplicationservice.getapplicant(id);
			// Long sav_id =visaapplicationservice.saveVisaApplication(applicantInfo);
			// System.out.println("Save Id in check is :"+sav_id);
			// ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			VisaTypeInfo visatypebyid = visaapplicationservice
					.getvisatypebyId(applicantInfo.getVisainfo().getCategory());
			float visa_fee1 = visatypebyid.getFees();
			NumberFormat formatter = new DecimalFormat("#0.00");
			String visa_fee = formatter.format(visa_fee1);
			float process_fee1 = visatypebyid.getProcessing_fees();
			String process_fee = formatter.format(process_fee1);
			// DOCUMENTS VIEW ENDS
			String officer_name = applicantInfo.getOfficer_name();
			List<String> name = authenticationService.getNames();
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();

			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(applicantInfo.getVisainfo().getCategory());
			String invoice_format = vti.getInvoice_format();
			Long countofvisa = visaapplicationservice.getCountofInvoicedinIssued2(
					applicantInfo.getVisainfo().getVisa_type(), applicantInfo.getVisainfo().getClassification());
			String counts = String.format("%04d", countofvisa + 1);
			String invoice_no = invoice_format + "-" + dateFormat.format(date) + "-" + counts;
			List<Users> names = authenticationService.getNamesof(officer_name, 5);

			// applicantInfo.getPaymentinfo().setProcessing_fee(50);
			modelview.addObject("invoiceno", invoice_no);
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("username", names);
			modelview.addObject("username_only", name);
			modelview.addObject("visa_fee", visa_fee);
			modelview.addObject("process_fee", process_fee);
			modelview.addObject("category", category);
			modelview.addObject("date", da);
			modelview.addObject("username1", user.getName());
			modelview.addObject("documents", doc);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);
			logger.info("*************************GENERATE INVOICE OPENED:::" + user.getName() + "STATUS::::" + status
					+ "**********************");

			return modelview;
		}

		else if (status.trim().equals("invoiced")) {
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);

			Long type = applicantInfo.getVisainfo().getDuration_type();

			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);

			// DOCUMENTS VIEW STARTS
			// ApplicantInfo applicantInfo=visaapplicationservice.getapplicant(id);
			// Long sav_id =visaapplicationservice.saveVisaApplication(applicantInfo);

			// System.out.println("Save Id in check is :"+sav_id);

			// ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);

			// DOCUMENTS VIEW ENDS

			// Date d=new Date();

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			String rolename = role.getRole_name();
			String officer_name = applicantInfo.getOfficer_name();
			List<String> name = authenticationService.getNames();

			List<Users> names = authenticationService.getNamesof(officer_name, 5);

			ModelAndView modelview = new ModelAndView("upload-payment-receipt");
			// ApplicantInfo applicantInfo=visaapplicationservice.getapplicant(id);
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("username", names);
			modelview.addObject("rolename", rolename);
			modelview.addObject("username1", user.getName());
			modelview.addObject("username_only", name);
			modelview.addObject("category", category);
			modelview.addObject("date", da);
			modelview.addObject("documents", doc);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);
			logger.info("*************************UPLOAD PAYMENT RECEIPT OPENED:::" + user.getName() + "STATUS::::"
					+ status + "**********************");

			return modelview;
		}

		else if (status.trim().equals("pending_approval2"))// approved
		{
			ModelAndView modelview = new ModelAndView("visa-issued");
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long type = applicantInfo.getVisainfo().getDuration_type();
			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			String rolename = role.getRole_name();
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			String officer_name = applicantInfo.getOfficer_name();
			List<Users> names = authenticationService.getNamesof(officer_name, 5);

			List<String> name = authenticationService.getNames();

			// DOCUMENTS VIEW ENDS
			modelview.addObject("user", user);
			modelview.addObject("type", type);
			modelview.addObject("username_only", name);
			modelview.addObject("category", category);
			modelview.addObject("date", da);
			modelview.addObject("username1", user.getName());
			modelview.addObject("username", names);
			modelview.addObject("documents", doc);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);
			int a = (int) (Math.random() * 1000);

			int b = (int) (Math.random() * 1000);

			String aString = String.valueOf(a);
			// String pattern="NRU";
			String bString = String.valueOf(b);
			String fstring = aString.concat(bString);

			int i = Integer.parseInt(aString);
			int f = Integer.parseInt(fstring);
			// applicantInfo.getVisainfo().setVisa_number(f);
			logger.info("*************************SECOND PENDING APPROVAL OPENED:::" + user.getName() + "STATUS::::"
					+ status + "**********************");

			return modelview;
		}

		else if (status.trim().equals("issue_visa"))// issued
		{
			
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long type = applicantInfo.getVisainfo().getDuration_type();
			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);
			// DOCUMENTS VIEW STARTS
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			// DOCUMENTS VIEW ENDS
			ModelAndView modelview = new ModelAndView("final_visa-issued");
			modelview.addObject("documents", doc);
			// ApplicantInfo applicantInfo=visaapplicationservice.getapplicant(id);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			String rolename = role.getRole_name();

			// applicantInfo.getVisainfo().setIssued_officer(issued_officer);

			/****
			 * Generating Visa Number
			 */

			// Long visa_type = applicantInfo.getVisainfo().getVisa_type();
			String visa_type = applicantInfo.getVisainfo().getVisa_type();
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			VisaTypeInfo vt = visaapplicationservice.getvisatypebyId(applicantInfo.getVisainfo().getCategory());
			String visa_format = vt.getVisa_number_format();
			
			Long countofvisa = visaapplicationservice.getCountofIssuedVisa(visa_type,
					applicantInfo.getVisainfo().getClassification());
			System.out.println("***********COUNT OF VISA :"+countofvisa);

			String counts = String.format("%04d", countofvisa + 1);
			String visaNumber = visa_format + "-" + dateFormat.format(date) + "-" + counts;
			applicantInfo.getVisainfo().setVisa_number(visaNumber); 
            
			// visaapplicationservice.updateApplicant(applicantInfo);
            
			// applicantInfo.setOfficer_name(user.getName());
			applicantInfo.getVisainfo().setIssued_officer(user.getName());
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("rolename", rolename);
			modelview.addObject("category", category);
			modelview.addObject("date", da);
			modelview.addObject("username", user.getName());
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);
			logger.info("*************************FINAL VISA ISSUE PAGE OPENED:::" + user.getName() + "STATUS::::"
					+ status + "**********************");
			return modelview;
		}
        
		else if (status.trim().equals("invoiced")) {
			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long type = applicantInfo.getVisainfo().getDuration_type();
			modelview.addObject("type", type);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);

			return modelview;
		}

		else if (status.trim().equals("need_dtl_initial")) {

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();

			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);

			ModelAndView modelview = new ModelAndView("visa_check_eligibility");
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long type = applicantInfo.getVisainfo().getDuration_type();

			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);
			String officer_name = applicantInfo.getOfficer_name();
			List<Users> names = authenticationService.getNamesof(officer_name, 5);

			List<String> name = authenticationService.getNames();
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("username", names);
			modelview.addObject("username1", user.getName());
			modelview.addObject("username_only", name);
			modelview.addObject("category", category);
			// modelview.addObject("username", user.getName());
			modelview.addObject("documents", doc);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);

			logger.info("*************************NEED DETAILS INITIAL PAGE:::" + user.getName() + "STATUS::::" + status
					+ "**********************");

			return modelview;
		} else if (status.trim().equals("need_dtl_final")) {

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();

			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			Long type = applicantInfo.getVisainfo().getDuration_type();
			String officer_name = applicantInfo.getOfficer_name();
			List<Users> names = authenticationService.getNamesof(officer_name, 5);
			List<String> name = authenticationService.getNames();

			Long category_id = applicantInfo.getVisainfo().getCategory();
			String category = visaapplicationservice.getCategorybyName(category_id);

			int fee_waiver = applicantInfo.getVisainfo().getFee_waiver();
			double payment = applicantInfo.getPaymentinfo().getTotal_amount().doubleValue();
			if (fee_waiver == 1 || 0 == payment) {
				ModelAndView modelview = new ModelAndView("visa_check_eligibility");

				modelview.addObject("type", type);
				modelview.addObject("user", user);
				modelview.addObject("visatypes", visaTypes);
				modelview.addObject("username", names);
				modelview.addObject("username_only", name);
				modelview.addObject("category", category);
				modelview.addObject("username1", user.getName());
				modelview.addObject("documents", doc);
				modelview.addObject("applicantinfo", applicantInfo);
				modelview.addObject("id", id);
				modelview.addObject("status", status);
				logger.info("*************************NEED DETAIL FINAL PAGE:::" + user.getName() + "STATUS::::"
						+ status + "**********************");

				return modelview;
			}

			ModelAndView modelview = new ModelAndView("upload-payment-receipt");
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("username", names);
			modelview.addObject("username_only", name);
			modelview.addObject("category", category);
			modelview.addObject("username1", user.getName());
			modelview.addObject("documents", doc);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);

			return modelview;
		}

		else {
			return new ModelAndView("not-found");
		}
	}

	// SUBMIT
	@SuppressWarnings({ "deprecation", "unused" })
	@RequestMapping(value = "/directorapproval/{id}/{status}", method = RequestMethod.POST)
	public ModelAndView process_director_approval(@PathVariable Long id, @PathVariable String status,
			@ModelAttribute("applicantinfo") @Valid ApplicantInfo applicantInfo, BindingResult result,
			HttpServletRequest request) throws ParseException {

		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter.format(d);

		// System.out.println("Need further submit
		// inital:"+applicantInfo.getVisainfo().getDirector_approval());

		// Long pid=applicantInfo.getPaymentinfo().getId();

		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);

		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		Long dir_id = user.getId();
		boolean eligible_submit = applicantInfo.isIs_eligible();

		if (status.trim().equals("pending_approval1"))// Dirapproval
		{
			double payment = applicantInfo.getPaymentinfo().getTotal_amount().doubleValue();
			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");// visa-invoice-form
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			// System.out.println("Director Approval is "+
			// applicantInfo.getVisainfo().getDirector_approval());
			if (1 == applicantInfo.getVisainfo().getDirector_approval()) {
				applicantInfo.setStatus("Rejected");
			}

			else if (0 == applicantInfo.getVisainfo().getDirector_approval()) {

				int fee_waiver = applicantInfo.getVisainfo().getFee_waiver();
				if (fee_waiver == 1 || 0 == payment) {
					applicantInfo.setStatus("pending_approval2");
				} else {
					applicantInfo.setStatus("geninvoice");
				}

			} else {
				applicantInfo.setStatus("need_dtl_initial"); /* check */
			}

			// Date d=new Date();

			String remarks = applicantInfo.getRemarks();

			String officer = applicantInfo.getOfficer_name();
			String oldremark = applicantInfo.getRemark_details();

			/*
			 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +users+" - Date: "+da+"\n"+oldremark);
			 */
			applicantInfo.setRemark_details(" " + remarks + " - Officer: " + users + " - Date: " + da
					+ "-Status:Pending Initial Approval" + "\n" + oldremark);

			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();

			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(applicantInfo.getVisainfo().getCategory());
			String invoice_format = vti.getInvoice_format();

			Long countofvisa = visaapplicationservice.getCountofInvoicedinIssued2(
					applicantInfo.getVisainfo().getVisa_type(), applicantInfo.getVisainfo().getClassification());
			String counts = String.format("%04d", countofvisa + 1);
			String invoice_no = invoice_format + "-" + dateFormat.format(date) + "-" + counts;

			// applicantInfo.getPaymentinfo().setInvoice_no(invoice_no);
			applicantInfo.getVisainfo().setDirector_id(dir_id);
			applicantInfo.getVisainfo().setVisa_number(null);

			visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("user", user);
			modelview.addObject("status", status);
			logger.info("*************************FIRST PENDING APPROVAL  SUBMITTED BY:::" + user.getName()
					+ "STATUS::::" + applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");

		}

		else if (status.trim().equals("need_dtl_initial")) {

			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");

			/********** JENCY **************/
			double payment = applicantInfo.getPaymentinfo().getTotal_amount().doubleValue();
			System.out.println("VISA FEE IN NEED DTL INTIAL SUBMIT" + payment);
			boolean approval = applicantInfo.isIs_eligible();
			System.out.println("Check eligibility preview:" + approval);
			if (false != approval) {

				applicantInfo.setStatus("cancelled");
				applicantInfo.getVisainfo().setVisa_number(null);
				visaapplicationservice.updateApplicant(applicantInfo);
				modelview.addObject("user", user);
				modelview.addObject("status", status);
				return modelview;

			} else {
				int fee_waiver;
				fee_waiver = applicantInfo.getVisainfo().getFee_waiver();

				System.out.println("fee waiver preview" + fee_waiver);
				if (1 == fee_waiver || 0 == payment) {
					applicantInfo.setStatus("pending_approval2");
					System.out.println("inside fee waiver yes");
				}

				else if (0 == fee_waiver) {
					System.out.println("inside fee waiver no");
					applicantInfo.setStatus("pending_approval1");

				}

				// Date d=new Date();

				String remarks = applicantInfo.getRemarks();
				String officer = applicantInfo.getOfficer_name();
				String oldremark = applicantInfo.getRemark_details();
				/*
				 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
				 * +users+" - Date: "+da+"\n"+oldremark);
				 */
				applicantInfo.setRemark_details(" " + remarks + " - Officer: " + users + " - Date: " + da
						+ ",Status:Need further details initial" + "\n" + oldremark);

				// applicantInfo.setStatus("pending_approval1");
				applicantInfo.getVisainfo().setVisa_number(null);
				visaapplicationservice.updateApplicant(applicantInfo);
				modelview.addObject("user", user);
				modelview.addObject("applicantinfo", applicantInfo);
				modelview.addObject("id", id);
				modelview.addObject("status", status);
				// return modelview;
				logger.info("*************************NEED DETAIL INITIAL SUBMITTED BY:::" + user.getName()
						+ "STATUS::::" + applicantInfo.getStatus() + "**********************");

				return new ModelAndView("redirect:/visa/listapplications");

			}

		}

		else if (status.trim().equals("need_dtl_final")) {

			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");
			double payment = applicantInfo.getPaymentinfo().getTotal_amount().doubleValue();
			int fee_waiver = applicantInfo.getVisainfo().getFee_waiver();
			String remarks = applicantInfo.getRemarks();
			String officer = applicantInfo.getOfficer_name();
			String oldremark = applicantInfo.getRemark_details();
			/*
			 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +users+" - Date: "+da+"\n"+oldremark);
			 */
			applicantInfo.setRemark_details(" " + remarks + " - Officer: " + users + " - Date: " + da
					+ ",Status:Need further details final" + "\n" + oldremark);
			int fin_approval = applicantInfo.getVisainfo().getFin_director_approval();
			// Integer payment_id=visaapplicationservice.getpaymentId(id);
			Integer payment_id = applicantInfo.getPaymentinfo().getIs_invoiced();

			if (0 != payment_id) {
				System.out.println("inside not null payment id:" + payment_id);
				applicantInfo.setStatus("pending_approval2");

			}

			else if (0 == payment_id) {

				if (fee_waiver == 1 || 0 == payment) {
				}

				if (fee_waiver == 0 && 0 != payment) {
				}
			}
			applicantInfo.getVisainfo().setVisa_number(null);
			visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("user", user);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);
			// return modelview;
			logger.info("*************************NEED DETAIL FINAL SUBMITTED BY:::" + user.getName() + "STATUS::::"
					+ applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");

		}

		else if (status.trim().equals("invoiced")) {

			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");
			// ApplicantInfo applicantInfo=visaapplicationservice.getapplicant(id);
			// applicantInfo.setStatus("approved");
			applicantInfo.setStatus("pending_approval2");
			// java.sql.Date date = new
			// java.sql.Date(Calendar.getInstance().getTime().getTime());
			// applicantInfo.getVisainfo().setIssued_date(date);
			// Date d=new Date();
			String remarks = applicantInfo.getRemarks();
			String officer = applicantInfo.getOfficer_name();
			String oldremark = applicantInfo.getRemark_details();
			/*
			 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +users+" - Date: "+da+"\n"+oldremark);
			 */
			applicantInfo.setRemark_details(
					" " + remarks + " - Officer: " + users + " - Date: " + da + ",Status:Invoiced" + "\n" + oldremark);
			applicantInfo.getVisainfo().setVisa_number(null);
			visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("user", user);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("status", status);
			// return modelview;
			logger.info("************************* UPLOAD PAYMENT SUBMITTED BY:::" + user.getName() + "STATUS::::"
					+ applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");

		}

		if (status.trim().equals("pending_approval2")) {

			System.out.println("inside pending approval2 submit");
			// ModelAndView modelview = new
			// ModelAndView("redirect:/visa/listapplications?status=null");
			// modelview.addObject("applicantinfo", applicantInfo);
			// modelview.addObject("id",id);
			// modelview.addObject("user", user);

			if (1 == applicantInfo.getVisainfo().getFin_director_approval()) {
				System.out.println("inside if");
				applicantInfo.setStatus("Rejected");
			} else if (0 == applicantInfo.getVisainfo().getFin_director_approval()) {
				System.out.println("inside else");
				applicantInfo.setStatus("issue_visa");// issued
			} else {
				applicantInfo.setStatus("need_dtl_final");/* invoiced need_further_details */
			}
			System.out.println("hello");
			// Date d=new Date();
			String remarks = applicantInfo.getRemarks();
			String officer = applicantInfo.getOfficer_name();
			String oldremark = applicantInfo.getRemark_details();
			/*
			 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +users+" - Date: "+da+"\n"+oldremark);
			 */
			applicantInfo.setRemark_details(" " + remarks + " - Officer: " + users + " - Date: " + da
					+ "-Status:Pending Final Approval" + "\n" + oldremark);

			// setting visa number

			/*
			 * String visa_type = applicantInfo.getVisainfo().getVisa_type();
			 * System.out.println("visa type:"+visa_type); DateFormat dateFormat = new
			 * SimpleDateFormat("yy"); Date date = new Date();
			 * System.out.println("YEAR ONLY"+dateFormat.format(date)); VisaTypeInfo vt =
			 * visaapplicationservice.getvisatypebyId(applicantInfo.getVisainfo().
			 * getCategory()); String visa_format = vt.getVisa_number_format(); Long
			 * countofvisa=visaapplicationservice.getCountofIssuedVisa(visa_type,
			 * applicantInfo.getVisainfo().getClassification());
			 * System.out.println("COUNT OF VISA"+countofvisa); String
			 * counts=String.format("%04d",countofvisa+1);
			 * System.out.println("APPENDING COUNT IS"+counts); String visaNumber =
			 * visa_format+"-"+dateFormat.format(date)+"-"+counts;
			 * System.out.println("visa number"+visaNumber);
			 * applicantInfo.getVisainfo().setVisa_number(visaNumber);
			 */

			// setting visa number

			applicantInfo.getVisainfo().setDirector_id(dir_id);
			applicantInfo.getVisainfo().setVisa_number(null);
			visaapplicationservice.updateApplicant(applicantInfo);
			// modelview.addObject("status",status);
			logger.info("*************************FINAL PENDING APPROVAL SUBMITTED BY:::" + user.getName()
					+ "STATUS::::" + applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");
		}

		if (status.trim().equals("issued")) {

			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			// applicantInfo.setStatus("Issued");
			// visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("user", user);
			modelview.addObject("status", status);
			// return
			// modelview;http://localhost:8080/visa/visa/cancel/listapplications_byofficer?officer=Rose&visaid=&passid=
			return new ModelAndView("redirect:/visa/listapplications");

		}

		if (result.hasErrors()) {
			System.out.println(result.toString());
			return new ModelAndView("visa_check_eligibility");
		}

		ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications");

		// Date d=new Date();

		/*
		 * Long user_id = (Long) request.getSession().getAttribute("USERID"); Users user
		 * = authenticationService.getuser(user_id);
		 * System.out.println("inside checking"); Roles role =
		 * authenticationService.get_role(user.getRole_id()); String
		 * users=user.getName();
		 */
		String remarks = applicantInfo.getRemarks();
		String officer = applicantInfo.getOfficer_name();
		String oldremark = applicantInfo.getRemark_details();
		/*
		 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
		 * +users+" - Date: "+da+"\n"+oldremark);
		 */
		applicantInfo.setRemark_details(" " + remarks + " - Officer: " + users + " - Date: " + da
				+ "-Status:Check Eligibility" + "\n" + oldremark);

		boolean approval = applicantInfo.isIs_eligible();
		System.out.println("Check eligibility preview:" + approval);
		if (false != approval) {

			applicantInfo.setStatus("cancelled");
			applicantInfo.getVisainfo().setVisa_number(null);
			visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("status", status);
			// return modelview;
			return new ModelAndView("redirect:/visa/listapplications");

		} else {
			int fee_waiver;
			fee_waiver = applicantInfo.getVisainfo().getFee_waiver();
			double payment = applicantInfo.getPaymentinfo().getTotal_amount().doubleValue();
			if (1 == fee_waiver || 0 == payment) {
				applicantInfo.setStatus("pending_approval2");
			}

			else {
				applicantInfo.setStatus("pending_approval1");

			}
			// applicantInfo.getPaymentinfo().setProcessing_fee(50);

			// applicantInfo.getPaymentinfo().setId(id);
			// modelview.addObject("id",id);
			applicantInfo.getVisainfo().setVisa_number(null);
			visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("user", user);
			modelview.addObject("status", status);
			// return modelview;
			logger.info("*************************CHECK ELIGIBILITY SUBMITTED BY:::" + user.getName() + "STATUS::::"
					+ applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");

		}

	}

	// PREVIEW
	@RequestMapping(value = "/directorapproval/{id}/{status}/preview", method = RequestMethod.POST)
	public ModelAndView preview_director_approval(@PathVariable Long id, @PathVariable String status,
			@ModelAttribute("applicantinfo") @Valid ApplicantInfo applicantInfo, BindingResult result,
			HttpServletRequest request) {
		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter.format(d);

		Long type = applicantInfo.getVisainfo().getDuration_type();

		Long category_id = applicantInfo.getVisainfo().getCategory();

		String category = visaapplicationservice.getCategorybyName(category_id);

		if (status.trim().equals("geninvoice"))// geninvoice+
		{

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			Long category_idd = applicantInfo.getVisainfo().getCategory();
			// applicant-invoiced-preview

			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");// upload-payment-receipt
			// ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("user", user);
			modelview.addObject("type", type);
			applicantInfo.setStatus("invoiced");

			// Date d=new Date();

			String remarks = applicantInfo.getRemarks();
			String officer = applicantInfo.getOfficer_name();
			String oldremark = applicantInfo.getRemark_details();
			/*
			 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +users+" - Date: "+da+"\n"+oldremark);
			 */
			applicantInfo.setRemark_details(" " + remarks + " - Officer: " + users + " - Date: " + da
					+ ",Status:Generate Invoice" + "\n" + oldremark);
			// double vfee=applicantInfo.getPaymentinfo().getTotal_amount().doubleValue();
			// double pfee=applicantInfo.getPaymentinfo().getProcessing_fee().doubleValue();
			// System.out.println("FESS IN GEN INVOICE BEFOR SUBMIT"+vfee+""+pfee);

			// INVOICE
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(applicantInfo.getVisainfo().getCategory());
			String invoice_format = vti.getInvoice_format();
			String visa_type = applicantInfo.getVisainfo().getVisa_type();
			Long countofvisa = visaapplicationservice.getCountofInvoicedinIssued2(visa_type,
					applicantInfo.getVisainfo().getClassification());
			String counts = String.format("%04d", countofvisa + 1);

			String invoice_number = invoice_format + "-" + dateFormat.format(date) + "-" + counts;
			applicantInfo.getPaymentinfo().setInvoice_no(invoice_number);
			// INVOICE
			applicantInfo.getPaymentinfo().setIs_invoiced(1);
			visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("status", status);
			// return modelview;
			logger.info("*************************GENERATE INVOICE SUBMITTED BY:::" + user.getName() + "STATUS::::"
					+ applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");

		}
		if (status.trim().equals("need_dtl_initial")) {

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			ModelAndView modelView = new ModelAndView("visa_check_eligibility_preview");
			modelView.addObject("applicantinfo", applicantInfo);
			modelView.addObject("id", id);
			modelView.addObject("user", user);
			modelView.addObject("type", type);
			modelView.addObject("category", category);
			Long othr = applicantInfo.getVisainfo().getDuration();
			if (othr != null) {

				if (othr == 0) {
					// Long type=applicantInfo.getVisainfo().getDuration_type();
					if (type == 0) {
						Long mon = applicantInfo.getVisainfo().getMonths();
						Long year = mon * 12;
						applicantInfo.getVisainfo().setDuration(year);

					}
					if (type == 1) {
						Long mon = applicantInfo.getVisainfo().getMonths();
						applicantInfo.getVisainfo().setDuration(mon);
					}

				}
			}

			// Date d=new Date();

			String remarks = applicantInfo.getRemarks();
			String oldremark = applicantInfo.getRemark_details();

			String officer = applicantInfo.getOfficer_name();

			/*
			 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +users+" - Date: "+da);
			 */
			// applicantInfo.setRemark_details(" "+remarks+" - Officer: "+users+" - Date:
			// "+da+"-Status:Need Detail Initial"+"\n"+oldremark);
			applicantInfo.getVisainfo().setVisa_number(null);
			visaapplicationservice.updateApplicant(applicantInfo);
			logger.info("*************************NEED DETAIL INITIAL PREVIEW SUBMITTED BY:::" + user.getName()
					+ "STATUS::::" + applicantInfo.getStatus() + "**********************");

			return modelView;

		}

		if (status.trim().equals("issued")) {
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);

			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("user", user);
			modelview.addObject("type", type);

			// applicantInfo.setStatus("Issued");
			// visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("status", status);
			// return modelview;
			logger.info("*************************ISSUED PAGE :::" + user.getName() + "STATUS::::"
					+ applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");

		}

		if (status.trim().equals("pending_approval1"))// geninvoice
		{

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);

			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);

			// DOCUMENTS VIEW ENDS

			// applicant-invoiced-preview

			// applicantInfo.getVisainfo().setCategory(category);

			/** Expiry date entry **/
			Long othr = applicantInfo.getVisainfo().getDuration();
			// Long type=applicantInfo.getVisainfo().getDuration_type();
			if (othr != null) {
				if (othr == 0) {

					if (type == 0) {
						Long mon = applicantInfo.getVisainfo().getMonths();
						Long year = mon * 12;
						applicantInfo.getVisainfo().setDuration(year);

					}
					if (type == 1) {
						Long mon = applicantInfo.getVisainfo().getMonths();
						applicantInfo.getVisainfo().setDuration(mon);
					}

				}
			}

			applicantInfo.getVisainfo().setVisa_number(null);
			visaapplicationservice.updateApplicant(applicantInfo);

			String sponsor = applicantInfo.getSponsor_name();
			ModelAndView modelview = new ModelAndView("pending_preview");// upload-payment-receipt
			// ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(id);
			// visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			// modelview.addObject("sponsor_name", sponsor);
			modelview.addObject("category", category);
			modelview.addObject("user", user);
			modelview.addObject("documents", doc);
			modelview.addObject("type", type);

			// applicantInfo.setStatus("invoiced");

			modelview.addObject("status", status);
			logger.info("*************************FIRST PENDING APPROVAL PREVIEW SUBMITTED BY:::" + user.getName()
					+ "STATUS::::" + applicantInfo.getStatus() + "**********************");

			return modelview;

		}

		if (status.trim().equals("pending_approval2")) {

			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			// DOCUMENTS VIEW ENDS
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			ModelAndView modelview = new ModelAndView("visa-issued-preview");// upload-payment-receipt
			ApplicantInfo applicantinfo = visaapplicationservice.getapplicant(id);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			// applicantInfo.setStatus("issued");
			// visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("type", type);
			modelview.addObject("user", user);
			modelview.addObject("category", category);
			modelview.addObject("documents", doc);
			modelview.addObject("status", status);
			logger.info("*************************FINAL PENDING APPROVAL PREVIEW SUBMITTED BY:::" + user.getName()
					+ "STATUS::::" + applicantInfo.getStatus() + "**********************");

			return modelview;

		}
		if (status.trim().equals("issue_visa")) {

			DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date date;
			Date date1 = new Date();
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);

			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			// applicant-invoiced-preview
			ModelAndView modelview = new ModelAndView("redirect:/visa/listapplications?status=null");// upload-payment-receipt
			ApplicantInfo applicantinfo = visaapplicationservice.getapplicant(id);
			modelview.addObject("applicantinfo", applicantInfo);
			modelview.addObject("id", id);
			modelview.addObject("user", user);
			modelview.addObject("type", type);

			long dur = applicantInfo.getVisainfo().getDuration();
			Date arrival_date = applicantinfo.getArrival_date();
			if (arrival_date != null) {
				date = arrival_date;
				System.out.println("departure date" + applicantInfo.getDeparture_date());
				System.out.println("arrival not null" + arrival_date);
			} else {
				date = new Date();
			}
			/// dateFormat.format(date);
			System.out.println("Date is :" + date);
			Date dateAsObj = null;
			try {
				dateAsObj = dateFormat.parse(dateFormat.format(date));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			Calendar cal = Calendar.getInstance();
			cal.setTime(dateAsObj);
			cal.add(Calendar.MONTH, ((int) dur));
			cal.add(Calendar.DATE, -1);
			Date dateAsObjAfterAMonth = cal.getTime();

			System.out.println("EXPIRY DATE" + dateAsObjAfterAMonth);
			applicantInfo.getVisainfo().setIssued_date(date1);
			applicantInfo.getVisainfo().setExpiry_date(cal.getTime());

			// Date d=new Date();

			String remarks = applicantInfo.getRemarks();
			String officer = applicantInfo.getOfficer_name();
			String oldremark = applicantInfo.getRemark_details();

			/*
			 * applicantInfo.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +users+" - Date: "+da+"\n"+oldremark);
			 */
			applicantInfo.setRemark_details(
					"" + remarks + " - Officer: " + users + " - Date: " + da + "-Status:Issue Visa" + "\n" + oldremark);
			applicantInfo.setStatus("issued");
			// applicantinfo.getVisainfo().setStatus("active");
			visaapplicationservice.updateApplicant(applicantInfo);
			modelview.addObject("status", status);
			// return modelview;
			logger.info("*************************ISSUE VISA PAGE SUBMITTED BY:::" + user.getName() + "STATUS::::"
					+ applicantInfo.getStatus() + "**********************");

			return new ModelAndView("redirect:/visa/listapplications");

		}

		if (result.hasErrors()) {
			System.out.println("Error is " + result.toString());
			return new ModelAndView("visa_check_eligibility");
		}

		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);

//		applicantInfo.setStatus("payment");
//		System.out.println("Duration is "+ applicantInfo.getVisainfo().getDuration());
//		visaapplicationservice.updateApplicant(applicantInfo);

		Long othr = applicantInfo.getVisainfo().getDuration();
		System.out.println("othr" + othr);
		// Long type=applicantInfo.getVisainfo().getDuration_type();
		if (othr != null) {
			if (othr == 0) {

				if (type == 0) {
					Long mon = applicantInfo.getVisainfo().getMonths();
					Long year = mon * 12;
					applicantInfo.getVisainfo().setDuration(year);

				}
				if (type == 1) {
					Long mon = applicantInfo.getVisainfo().getMonths();
					applicantInfo.getVisainfo().setDuration(mon);
				}

			}
		}


		visaapplicationservice.updateApplicant(applicantInfo);

		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);

		ApplicantInfo appli = visaapplicationservice.getapplicant(id);

		Long category_upid = appli.getVisainfo().getCategory();

		String cat = visaapplicationservice.getCategorybyName(category_upid);

		ModelAndView modelview = new ModelAndView("visa_check_eligibility_preview");
		modelview.addObject("type", type);
		modelview.addObject("applicantinfo", applicantInfo);
		modelview.addObject("category", cat);
		modelview.addObject("id", id);
		modelview.addObject("documents", doc);
		modelview.addObject("status", status);
		modelview.addObject("user", user);
		logger.info("*************************CHECK ELIGIBLITY PREVIEW SUBMITTED BY:::" + user.getName() + "STATUS::::"
				+ applicantInfo.getStatus() + "**********************");

		return modelview;

	}

	// GET Methods

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	@ResponseBody
	public boolean delete(Model model, @RequestParam(value = "doc_id") Long delete_id, HttpServletRequest request,
			HttpServletResponse response) {

		boolean delete = visaapplicationservice.deleteDocuments(delete_id);

		if (delete) {
			return true;
		}

		else {
			return false;

		}

	}

	@RequestMapping(value = "/delete_receipt", method = RequestMethod.POST)
	@ResponseBody
	public boolean delete_recipt(Model model, @RequestParam(value = "doc_id") Long delete_id,
			HttpServletRequest request, HttpServletResponse response) {

		ApplicantInfo applicantInfo = visaapplicationservice.getapplicant(delete_id);
		Long pay_id = applicantInfo.getPaymentinfo().getId();
		// return false;

		boolean delete = visaapplicationservice.deleteReceipt(pay_id);

		if (delete) {
			return true;
		}

		else {
			return false;

		}

	}

	@RequestMapping(value = "/viewhist", method = RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> history(Model model, @RequestParam(value = "passport_num") String passport,
			HttpServletRequest request, HttpServletResponse response) {

		// List<ApplicantInfo>
		// applicantList=visaapplicationservice.getViewhist(passport);
		List<ApplicantInfo> applicantList = visaapplicationservice.getViewHistory(passport);
		System.out.println(applicantList.toString());
		/*
		 * if(applicantList.size()>0){
		 * 
		 * Collections.reverse(applicantList); }
		 * 
		 */
		return applicantList;

	}

	@RequestMapping(value = "/viewhist/preview", method = RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> history_preview(Model model, @RequestParam(value = "passport_num") String passport,
			HttpServletRequest request, HttpServletResponse response) {

		List<ApplicantInfo> applicantList = visaapplicationservice.getViewHistory(passport);

		// List<ApplicantInfo>
		// applicantList=visaapplicationservice.getViewhist(passport);
		System.out.println(applicantList.toString());
		/*
		 * if(applicantList.size()>0){ Collections.reverse(applicantList); }
		 */
		return applicantList;

	}

	@RequestMapping(value = "/passdetails", method = RequestMethod.POST)
	@ResponseBody
	public List<PassportInfo> details(Model model, @RequestParam(value = "passport_num") String passport,
			@RequestParam(value = "rev_id", required = false, defaultValue = "") Long revid, HttpServletRequest request,
			HttpServletResponse response) {
		List<PassportInfo> listPassport = visaapplicationservice.getPassportHistory(passport);
		for (PassportInfo passportInfo : listPassport) {
		}

		/*
		 * Long Reevidence_id=revid;
		 * 
		 * if(Reevidence_id!=null) {
		 * 
		 * List<ApplicantInfo>
		 * applicantList=visaapplicationservice.getViewhist(passport, revid);
		 * 
		 * 
		 * System.out.println("PASSDETAILS RESULT:"+applicantList.toString());
		 * 
		 * 
		 * return listPassport; //applicantList; }
		 * 
		 * System.out.println("INSIDE ELSE");
		 * 
		 * List<ApplicantInfo>
		 * applicantList1=visaapplicationservice.getViewhist(passport);
		 * 
		 * 
		 * System.out.println("else result"+applicantList1.toString());
		 */
		/*
		 * if(listPassport.size()>0){ Collections.reverse(listPassport); }
		 */
		return listPassport;

	}

	/* old pass */

	@RequestMapping(value = "/passdetails1", method = RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> detailspass(Model model, @RequestParam(value = "passport_num") Long id,
			HttpServletRequest request, HttpServletResponse response) {

		// List<ApplicantInfo>
		// applicantList=visaapplicationservice.getdetails(passport);
		// System.out.println(applicantList.toString());

		List<ApplicantInfo> applicantpass = visaapplicationservice.getPassdetails(id);

		// List<Long> app=visaapplicationservice.getdetailsofReevidencing(passport);
		// System.out.println("REEVIDENCE ID"+app);

		if (applicantpass.size() > 0) {
			Collections.reverse(applicantpass);
		}

		return applicantpass;

	}

	@RequestMapping(value = "/passdetails/preview", method = RequestMethod.POST)
	@ResponseBody
	public List<PassportInfo> details_preview(Model model, @RequestParam(value = "passport_num") String passport,
			@RequestParam(value = "rev_id", required = false, defaultValue = "") Long revid, HttpServletRequest request,
			HttpServletResponse response) {


		/*
		 * Long Reevidence_id=revid;
		 * 
		 * if(Reevidence_id!=null) {
		 * 
		 * List<ApplicantInfo>
		 * applicantList=visaapplicationservice.getViewhist(passport, revid);
		 * 
		 * 
		 * System.out.println("PASSDETAILS RESULT:"+applicantList.toString());
		 * 
		 * 
		 * 
		 * for(int i=0;i<applicantList.size();i++) {
		 * 
		 * 
		 * System.out.println("PRE_ID:"+applicantList.get(i));
		 * 
		 * 
		 * }
		 * 
		 * return applicantList; }
		 * 
		 * 
		 * System.out.println("INSIDE PREVIEW ELSE");
		 * 
		 * List<ApplicantInfo>
		 * applicantList1=visaapplicationservice.getViewhist(passport);
		 * 
		 * System.out.println("else result"+applicantList1.toString());
		 * //List<ApplicantInfo> applicantpass=visaapplicationservice.getPassdetails(id)
		 * 
		 * List<Long> app=visaapplicationservice.getdetailsofReevidencing(passport);
		 * System.out.println("REEVIDENCE ID"+app);
		 */

		List<PassportInfo> listPassport = visaapplicationservice.getPassportHistory(passport);
		for (PassportInfo passportInfo : listPassport) {
		}

		if (listPassport.size() > 0) {
			Collections.reverse(listPassport);
		}
		return listPassport;

	}

}
