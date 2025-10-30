package com.nauru.visa.controller;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import javax.annotation.Resource;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.ArrivalService;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaCancelService;
import com.nauru.visa.service.VisaRenewalService;
import com.nauru.visa.utils.MediaPath;
import com.nauru.visa.validator.ApplicantFormValidator;

@Controller
@RequestMapping(value = "/visa")
public class VisaApplicationController {

	@Autowired
	public VisaApplicationService visaapplicationservice;
	@Autowired
	public ApplicantFormValidator applicantformvalidator;
	@Autowired
	public AuthenticationService authenticationService;
	@Autowired
	public VisaCancelService visacancelservice;
	@Autowired
	public VisaRenewalService visarenewalservice;
	@Autowired
	public VisaRenewalService renewalservice;
	@Autowired
	ServletContext servletContext;
	@Autowired
	public AdminService adminservice;

	@Autowired
	public ArrivalService arrivalservice;

	@Autowired
	private JavaMailSender mailSender;

	@Autowired
	@Resource(name = "listSearch")
	Map<String, String> searchList;

	public void setApplicantFormValidator(ApplicantFormValidator applicantformvalidator) {
		this.applicantformvalidator = applicantformvalidator;

	}

	private Logger logger = Logger.getLogger(VisaApplicationController.class);

	@InitBinder
	public void initBinder(WebDataBinder binder) {

		// CustomDateEditor editor = new Cu
		CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
		binder.registerCustomEditor(Date.class, editor);

		/*
		 * DecimalFormat decimalFormat = new DecimalFormat(); DecimalFormatSymbols
		 * symbols = new DecimalFormatSymbols(); symbols.setDecimalSeparator(',');
		 * decimalFormat.setDecimalFormatSymbols(symbols);
		 * decimalFormat.setMaximumFractionDigits(2);
		 * 
		 * binder.registerCustomEditor(double.class, new
		 * CustomNumberEditor(double.class, decimalFormat, true));
		 */
	}

	@RequestMapping(value = "/search/list", method = RequestMethod.POST)
	public String issuanceSearchResults(Model model, @RequestParam(value = "searchValue") String searchValue,
			@RequestParam(value = "filterBy") String filterBy, HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		List<Users> names = authenticationService.getNamesof();
		List<ApplicantInfo> applicants = visaapplicationservice.getApplicantSearchResult(searchValue, filterBy);
		model.addAttribute("user", user);
		model.addAttribute("username", names);
		model.addAttribute("role", role);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("searchList", searchList);
		model.addAttribute("searchValue", searchValue);
		model.addAttribute("filterBy", filterBy);
		return "list";
	}

	@RequestMapping(value = "/get/requests/{id}/{status}")
	public ModelAndView getAllRequests(@PathVariable Long id, @PathVariable String status) {
		System.out.println("Inside all Get Controllers");
		ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
		ModelAndView mv =  new ModelAndView(
					"redirect:/visa/checkavailability/directorapproval/" + id + "/" + applicant.getStatus());
		return mv;
	}

	// for pagination
	@RequestMapping(value = "/list")
	public String list(Model model, Integer offset, Integer maxResults) {
		// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
		// role.getRole_name());
		Long count = visaapplicationservice.countpagination();

		model.addAttribute("persons", visaapplicationservice.listpagination(offset, maxResults));
		model.addAttribute("count", visaapplicationservice.countpagination());
		model.addAttribute("offset", offset);

		return "testlist";
	}

	// GET Methods
	@RequestMapping(value = "/listapplications", method = RequestMethod.GET)
	public String visa_list_application(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false, defaultValue = "no") String officer, Model model,
			Integer offset, Integer maxResults, HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		List<Users> names = authenticationService.getNamesof();
		if (status == null) {
			role.getRole_name();
			/* original */ // List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			List<ApplicantInfo> applicants = visaapplicationservice.listpagination(offset, maxResults);

			// Long count=visaapplicationservice.countpagination();
			List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants, role.getRole_name());
			model.addAttribute("count", visaapplicationservice.countpagination());
			model.addAttribute("offset", offset);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("applicantlist", applicants);
			model.addAttribute("role", role);
			model.addAttribute("stat", status);
			model.addAttribute("pageurl", "/visa/visa/listapplications?offset=");
			model.addAttribute("searchList", searchList);
			return "list";
		} else if (!status.trim().equals(null) && !officer.equals("no")) {
			role.getRole_name();
			Long count = visaapplicationservice.count_of_officer_and_status(status, officer);
			List<ApplicantInfo> officer_filter = visaapplicationservice
					.getApplicantInfos_byofficerAndStaus_pagination(officer, status, offset, maxResults);
			System.out.println("count" + visaapplicationservice.count_of_officer_and_status(status, officer));
			model.addAttribute("user", user);
			model.addAttribute("applicantlist", officer_filter);
			model.addAttribute("username", names);
			model.addAttribute("count", count);
			model.addAttribute("stat", status);
			model.addAttribute("off", officer);
			model.addAttribute("offset", offset);
			model.addAttribute("pageurl",
					"/visa/visa/listapplications?offset=" + "&officer=" + officer + "&status=" + status);
			model.addAttribute("role", role);
			return "list";
		} else if (!status.trim().equals(null)) {
			role.getRole_name();
			/* original */ List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			List<ApplicantInfo> applicantstatus = visaapplicationservice.getApplicantInfos_bystatus_pagination(status,
					offset, maxResults);
			// List<ApplicantInfo> applicantstatus =
			// visaapplicationservice.getApplicantInfos_bystatus(applicants,status);
			// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
			// role.getRole_name());
			// Long count=(long) applicantstatus.size();
			Long count_by_status = visaapplicationservice.count_of_status(status);
			// System.out.println("COUNT OF STATUS VISA"+count_by_status);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			// model.addAttribute("count", count_by_status);
			model.addAttribute("count", visaapplicationservice.count_of_status(status));
			model.addAttribute("applicantlist", applicantstatus);
			// model.addAttribute("applicantlist", applicants);
			model.addAttribute("role", role);
			model.addAttribute("offset", offset);
			model.addAttribute("pageurl", "/visa/visa/listapplications?offset=&" + "status=" + status);
			System.out.println("returning stat in status" + status);
			System.out.println("returning stat" + status.trim());
			model.addAttribute("stat", status);
			return "list";
		} else if (!officer.trim().equals(null)) {
			/*
			 * Long user_id = (Long) request.getSession().getAttribute("USERID"); Users user
			 * = authenticationService.getuser(user_id);
			 * System.out.println("inside checking"); Roles role =
			 * authenticationService.get_role(user.getRole_id());
			 */
			role.getRole_name();

			List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			List<ApplicantInfo> applicantstatus = visaapplicationservice.getApplicantInfos_bystatus(applicants, status);
			System.out.println("list" + applicants);
			// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
			// role.getRole_name());

			// List<ApplicantInfo>
			// officer_filter=visaapplicationservice.getApplicantInfos_byofficer(officer);
			List<ApplicantInfo> officer_filter = visaapplicationservice.getApplicantInfos_byofficer_pagination(officer,
					offset, maxResults);

			model.addAttribute("user", user);
			model.addAttribute("applicantlist", officer_filter);
			model.addAttribute("username", names);
			model.addAttribute("count", visaapplicationservice.count_of_officer(officer));
			model.addAttribute("off", officer);
			model.addAttribute("offset", offset);
			model.addAttribute("pageurl", "/visa/visa/listapplications?offset=&" + "officer=" + officer);
			model.addAttribute("role", role);
			return "list";
		} else {
			/*
			 * Long user_id = (Long) request.getSession().getAttribute("USERID"); Users user
			 * = authenticationService.getuser(user_id);
			 * System.out.println("inside checking"); Roles role =
			 * authenticationService.get_role(user.getRole_id());
			 */
			role.getRole_name();
			/* original */ // List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			List<ApplicantInfo> applicants = visaapplicationservice.listpagination(offset, maxResults);
			// Long count=visaapplicationservice.countpagination();
			// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
			// role.getRole_name());
			model.addAttribute("count", visaapplicationservice.countpagination());
			model.addAttribute("offset", offset);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("applicantlist", applicants);
			model.addAttribute("pageurl", "/visa/visa/listapplications?offset=");
			model.addAttribute("role", role);
			return "list";
		}
	}

	@RequestMapping(value = "/listapplications_bystatus", method = RequestMethod.GET)
	public String visa_list_application_byofficer(@RequestParam(value = "officer", required = false) String officer,
			@RequestParam(value = "status", required = false, defaultValue = "no") String status, Model model,
			Integer offset, Integer maxResults, HttpServletRequest request) {
		// Session session =sessionFactory.getCurrentSession();
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		// List<ApplicantInfo> applicant=visaapplicationservice.getApplicantInfos();
		/*
		 * List<ApplicantInfo> officer; for (ApplicantInfo applicantInfo : applicant) {
		 * String officer_name=applicantInfo.getOfficer_name(); officer.addAll(officer);
		 * }
		 */
		// List<Users> names=authenticationService.getNamesof(officer_name,5);
		List<Users> names = authenticationService.getNamesof();
		if (officer == null) {
			/*
			 * Long user_id = (Long) request.getSession().getAttribute("USERID"); Users user
			 * = authenticationService.getuser(user_id);
			 * System.out.println("inside checking"); Roles role =
			 * authenticationService.get_role(user.getRole_id());
			 */
			role.getRole_name();
			// List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			List<ApplicantInfo> applicants = visaapplicationservice.listpagination(offset, maxResults);

			// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
			// role.getRole_name());
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("applicantlist", applicants);
			model.addAttribute("role", role);
			model.addAttribute("count", visaapplicationservice.countpagination());
			model.addAttribute("offset", offset);
			model.addAttribute("pageurl", "/visa/visa/listapplications?offset=");
			return "list";
		} else if (null != officer && !status.equals("no")) {
			role.getRole_name();
			Long count = visaapplicationservice.count_of_officer_and_status(status, officer);
			List<ApplicantInfo> officer_filter = visaapplicationservice
					.getApplicantInfos_byofficerAndStaus_pagination(officer, status, offset, maxResults);
			model.addAttribute("user", user);
			model.addAttribute("applicantlist", officer_filter);
			model.addAttribute("username", names);
			model.addAttribute("count", count);
			model.addAttribute("stat", status);
			model.addAttribute("offset", offset);
			model.addAttribute("pageurl",
					"/visa/visa/listapplications_bystatus?offset=&" + "officer=" + officer + "&status=" + status);
			model.addAttribute("off", officer);
			model.addAttribute("role", role);
			return "list";
		} else if (!officer.trim().equals(null)) {
			/*
			 * Long user_id = (Long) request.getSession().getAttribute("USERID"); Users user
			 * = authenticationService.getuser(user_id);
			 * System.out.println("inside checking"); Roles role =
			 * authenticationService.get_role(user.getRole_id());
			 */
			role.getRole_name();
			List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			// List<ApplicantInfo> applicantstatus =
			// visaapplicationservice.getApplicantInfos_bystatus(applicants,status);
			// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
			// role.getRole_name());
			// List<ApplicantInfo>
			// officer_filter=visaapplicationservice.getApplicantInfos_byofficer(officer);
			List<ApplicantInfo> officer_filter = visaapplicationservice.getApplicantInfos_byofficer_pagination(officer,
					offset, maxResults);
			model.addAttribute("user", user);
			model.addAttribute("applicantlist", officer_filter);
			model.addAttribute("username", names);
			System.out.println("returning off" + officer);
			System.out.println("returning off" + officer.trim());
			model.addAttribute("off", officer);
			model.addAttribute("role", role);
			model.addAttribute("pageurl", "/visa/visa/listapplications_bystatus?offset=&" + "officer=" + officer);
			model.addAttribute("count", visaapplicationservice.count_of_officer(officer));
			model.addAttribute("offset", offset);
			return "list";
		} else {
			/*
			 * Long user_id = (Long) request.getSession().getAttribute("USERID"); Users user
			 * = authenticationService.getuser(user_id);
			 * System.out.println("inside checking"); Roles role =
			 * authenticationService.get_role(user.getRole_id());
			 */
			role.getRole_name();
			// List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			List<ApplicantInfo> applicants = visaapplicationservice.listpagination(offset, maxResults);

			// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
			// role.getRole_name());
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("applicantlist", applicants);
			model.addAttribute("role", role);
			model.addAttribute("count", visaapplicationservice.countpagination());
			model.addAttribute("offset", offset);
			model.addAttribute("pageurl", "/visa/visa/listapplications?offset=");
			return "list";
		}
	}

	@SuppressWarnings("unused")
	@RequestMapping(value = "/renewal/listapplications", method = RequestMethod.GET)
	public String visa_renewal_list_application(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false, defaultValue = "no") String officer, Model model,
			HttpServletRequest request) {
		// Session session =sessionFactory.getCurrentSession();
		String rstatus = status;

		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		List<Users> names = authenticationService.getNamesof();
		Date d = new Date();
		if (rstatus == null) {
			role.getRole_name();
			/* Working */
			List<RenewalInfo> renewal = visarenewalservice.listofRenewals();
			Long count = visarenewalservice.countpagination();
			Collections.reverse(renewal);
			model.addAttribute("count", count);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("renewallist", renewal);
			model.addAttribute("role", role);
			model.addAttribute("searchList", searchList);
			return "list-of-visa-renewal";
		}

		else if (null != rstatus && !officer.equals("no")) {
			role.getRole_name();
			List<RenewalInfo> applicantstatus = visarenewalservice.getRenewalInfos_byofficer_and_status(rstatus,
					officer);
			Long count = visarenewalservice.countpagination_officer_and_status(rstatus, officer);
			Collections.reverse(applicantstatus);
			model.addAttribute("count", count);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("renewallist", applicantstatus);
			model.addAttribute("role", role);
			model.addAttribute("stat", status);
			model.addAttribute("off", officer);
			return "list-of-visa-renewal";
		} else if (!rstatus.trim().equals(null)) {
			role.getRole_name();
			List<RenewalInfo> applicantstatus = visarenewalservice.getRenewalInfos_bystatus(status);
			// System.out.println("return"+applicantstatus);
			// List<RenewalInfo> renewals = visarenewalservice.sortByRole(renewal,
			// role.getRole_name());
			Long count = visarenewalservice.countpagination();
			Collections.reverse(applicantstatus);
			model.addAttribute("count", count);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("renewallist", applicantstatus);
			model.addAttribute("role", role);
			model.addAttribute("stat", status);
			return "list-of-visa-renewal";
		} else {
			// Long user_id = (Long) request.getSession().getAttribute("USERID");
			// Users user = authenticationService.getuser(user_id);
			// Roles role = authenticationService.get_role(user.getRole_id());
			role.getRole_name();
			// List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
			// List<RenewalInfo> renewal=visarenewalservice.listRenewals();
			List<RenewalInfo> renewal = visarenewalservice.listofRenewals();
			// List<RenewalInfo> renewals = visarenewalservice.sortByRole(renewal,
			// role.getRole_name());
			Long count = visarenewalservice.countpagination();

			Collections.reverse(renewal);
			model.addAttribute("count", count);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("renewallist", renewal);
			model.addAttribute("role", role);
			return "list-of-visa-renewal";
		}
	}

	/* List of Visa Cancellation */

	@RequestMapping(value = "/cancel/listapplications", method = RequestMethod.GET)
	public String cancel_list(@RequestParam(value = "cstatus", required = false) String status,
			@RequestParam(value = "officer", required = false, defaultValue = "no") String officer,
			@RequestParam(value = "visaid", required = false, defaultValue = "") Long visaid,
			@RequestParam(value = "passid", required = false, defaultValue = "") Long passid, Model model,
			HttpServletRequest request) {
		String status1 = status;
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		List<Users> names = authenticationService.getNamesof();

		if (null == status1) {
			role.getRole_name();
			List<CancelInfo> cancel = visacancelservice.list();
			Collections.reverse(cancel);
			model.addAttribute("passid", passid);
			model.addAttribute("visaid", visaid);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("cancellist", cancel);
			model.addAttribute("role", role);
			model.addAttribute("searchList", searchList);
			return "list-of-visa-cancellation";
		} else if (null != status1 && !officer.equals("no")) {

			role.getRole_name();
			List<CancelInfo> applicant_status = visacancelservice.getofficer_name_and_status(status1, officer);
			Collections.reverse(applicant_status);
			model.addAttribute("passid", passid);
			model.addAttribute("visaid", visaid);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("cancellist", applicant_status);
			model.addAttribute("role", role);
			model.addAttribute("stat", status1);
			model.addAttribute("off", officer);
			return "list-of-visa-cancellation";
		} else if (!status1.trim().equals(null)) {
			role.getRole_name();
			List<CancelInfo> applicant_status = visacancelservice.getCancelInfo_byStatus(status1);
			Collections.reverse(applicant_status);
			model.addAttribute("passid", passid);
			model.addAttribute("visaid", visaid);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("cancellist", applicant_status);
			model.addAttribute("role", role);
			model.addAttribute("stat", status1);
			return "list-of-visa-cancellation";
		}
		role.getRole_name();
		List<CancelInfo> cancel_list = visacancelservice.list();
		Collections.reverse(cancel_list);
		model.addAttribute("passid", passid);

		model.addAttribute("visaid", visaid);
		model.addAttribute("user", user);
		model.addAttribute("username", names);
		model.addAttribute("cancellist", cancel_list);
		model.addAttribute("role", role);
		return "list-of-visa-cancellation";
	}

	@RequestMapping(value = "/cancel/listapplications_byofficer", method = RequestMethod.GET)
	public String list_officer_name(@RequestParam(value = "officer", required = false) String officer,
			@RequestParam(value = "cstatus", required = false, defaultValue = "no") String status,
			@RequestParam(value = "visaid", required = false, defaultValue = "") Long visaid,
			@RequestParam(value = "passid", required = false, defaultValue = "") Long passid, Model model,
			HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		List<Users> names = authenticationService.getNamesof();

		if (officer == null) {
			role.getRole_name();
			List<CancelInfo> cancel_list = visacancelservice.list();
			Collections.reverse(cancel_list);
			model.addAttribute("passid", passid);
			model.addAttribute("visaid", visaid);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("cancellist", cancel_list);
			model.addAttribute("role", role);
			return "list-of-visa-cancellation";
		}

		else if (null != officer && !status.equals("no")) {

			role.getRole_name();
			List<CancelInfo> cancel_list = visacancelservice.list();
			List<CancelInfo> officer_filter = visacancelservice.getofficer_name_and_status(status, officer);
			Collections.reverse(officer_filter);
			model.addAttribute("passid", passid);
			model.addAttribute("visaid", visaid);
			model.addAttribute("user", user);
			model.addAttribute("cancellist", officer_filter);
			model.addAttribute("username", names);
			model.addAttribute("role", role);
			model.addAttribute("stat", status);
			model.addAttribute("off", officer);
			return "list-of-visa-cancellation";
		} else if (!officer.trim().equals(null)) {
			role.getRole_name();
			List<CancelInfo> cancel_list = visacancelservice.list();
			List<CancelInfo> officer_filter = visacancelservice.getofficer_name(officer);
			Collections.reverse(officer_filter);
			model.addAttribute("passid", passid);
			model.addAttribute("visaid", visaid);
			model.addAttribute("user", user);
			model.addAttribute("cancellist", officer_filter);
			model.addAttribute("username", names);
			model.addAttribute("off", officer);
			model.addAttribute("role", role);
			return "list-of-visa-cancellation";

		} else {
			role.getRole_name();
			List<CancelInfo> cancel_list = visacancelservice.list();
			Collections.reverse(cancel_list);
			model.addAttribute("passid", passid);
			model.addAttribute("visaid", visaid);
			model.addAttribute("user", user);
			model.addAttribute("username", names);
			model.addAttribute("cancellist", cancel_list);
			model.addAttribute("role", role);
			return "list-of-visa-cancellation";
		}
	}

	@RequestMapping(value = "/preview-invoice", method = RequestMethod.GET)
	public ModelAndView visa_preview_invoice_form(Model model) {
		return new ModelAndView("preview-invoice", "applicantinfo", new ApplicantInfo());
		// return "preview-invoice";
	}

	@RequestMapping(value = "/applicant-invoiced-preview", method = RequestMethod.GET)
	public ModelAndView visa_applicant__invoiced_preview(Model model) {
		return new ModelAndView("applicant-invoiced-preview", "applicantinfo", new ApplicantInfo());
		// return "applicant-invoiced-preview";
	}
	// popup

	@RequestMapping(value = "/myPageThatOpensAModalWindow", method = RequestMethod.GET)
	public ModelAndView visa_applicant__popup(Model model) {

		return new ModelAndView("myPageThatOpensAModalWindow");
		// return "applicant-invoiced-preview";
	}

	@RequestMapping(value = "/upload-payment-receipt", method = RequestMethod.GET)
	public ModelAndView visa_upload__payment_receipt(Model model) {

		return new ModelAndView("upload-payment-receipt", "applicantinfo", new ApplicantInfo());
		// return "upload-payment-receipt";
	}

	@RequestMapping(value = "/visa-issued", method = RequestMethod.GET)
	public ModelAndView visa_issued(Model model) {

		return new ModelAndView("visa-issued", "applicantinfo", new ApplicantInfo());
		// return "vissa-issued";
	}

	@RequestMapping(value = "/visa-issued-preview", method = RequestMethod.GET)
	public ModelAndView visa_issued_preview(Model model) {

		return new ModelAndView("visa-issued-preview", "applicantinfo", new ApplicantInfo());
		// return "vissa-issued-preview";

	}

	@RequestMapping(value = "/renewal_request", method = RequestMethod.GET)
	public ModelAndView visa_renewal_request(Model model) {

		return new ModelAndView("renewal_request", "renewal", new ApplicantInfo());
		// return "vissa-issued-preview";

	}

	// GET
	@RequestMapping(value = "/applynew", method = RequestMethod.GET)
	public ModelAndView visa_apply_new(Model model, HttpServletRequest request) {

		System.out.println("AplyyyyyyyyyyyyyyyyyyyyyyyNewwwwwwwww");
		Date d = new Date();
		ModelAndView modelview = new ModelAndView("visa_applicationform");
		modelview.addObject("applicantbean", new ApplicantInfo());
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelview.addObject("username", user.getName());
		List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();
		
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter.format(d);
		model.addAttribute("user", user);
		modelview.addObject("visatypes", visaTypes);
		modelview.addObject("date", da);
		return modelview;
	}

	// EDIT BUTTON GET

	@RequestMapping(value = "/applynew/{sav}", method = RequestMethod.GET)
	public ModelAndView visa_apply_new_edit(Model model, @PathVariable Long sav, HttpServletRequest request) {
		ModelAndView modelview = new ModelAndView("visa_applicationform");
		// modelview.addObject("applicantbean", new ApplicantInfo());
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelview.addObject("username", user.getName());
		List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();

		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter.format(d);
		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(sav);
		modelview.addObject("documents", doc);
		ApplicantInfo applicant = visaapplicationservice.getapplicant(sav);
		Long category_id = applicant.getVisainfo().getCategory();
		String category = visaapplicationservice.getCategorybyName(category_id);
		String officer = applicant.getOfficer_name();
		String remarks = applicant.getRemarks();
		String oldremark = applicant.getRemark_details();
		/*
		 * applicant.setRemark_details("Remarks:"+remarks+" - Officer: "
		 * +officer+" - Date: "+d+"\n"+oldremark);
		 */
		// applicant.setRemark_details(oldremark);
		Long duration = applicant.getVisainfo().getDuration();
		Long type = applicant.getVisainfo().getDuration_type();
		Long month = applicant.getVisainfo().getMonths();
		String sponsor = applicant.getSponsor_name();

		// return new ModelAndView("visa_applicationform", "applicantbean", new
		// ApplicantInfo());
		// return "visa_applicationform";

		modelview.addObject("sponsor_name", sponsor);
		modelview.addObject("type", type);
		modelview.addObject("user", user);
		modelview.addObject("cat_id", category_id);
		modelview.addObject("category", category);
		modelview.addObject("dur", month);
		modelview.addObject("visatypes", visaTypes);
		modelview.addObject("lastupdated", oldremark);
		modelview.addObject("date", da);
		logger.info("**************************************VISA APPLICATION EDIT BACK :::" + user.getName()
				+ "********************************************");
		return modelview.addObject("applicantbean", applicant);
	}

	// GET
	@RequestMapping(value = "/edit/{id}", method = RequestMethod.GET)
	public ModelAndView editVisaApplication(@PathVariable Long id) {
		ModelAndView modelAndView = new ModelAndView("edit_visa_applicationform");
		ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
		// modelAndView.addAttribute("user", user);
		modelAndView.addObject("id", id);
		modelAndView.addObject("applicantbean", applicant);
		return modelAndView;
	}

	// POST
	@RequestMapping(value = "/edit/{id}", method = RequestMethod.POST)
	public ModelAndView process_editVisaApplication(@PathVariable Long id,
			@ModelAttribute("applicantbean") ApplicantInfo applicant, BindingResult result) {
		ModelAndView modelAndView = new ModelAndView("redirect:/visa/listapplications");
		System.out.println("Integer id is " + id);
		applicant.setStatus("check");
		visaapplicationservice.updateApplicant(applicant);
		String message = "Application was successfully edited.";
		modelAndView.addObject("message", message);
		return modelAndView;
	}

	// POST Methods
	@RequestMapping(value = "/applynew", method = RequestMethod.POST)
	public ModelAndView preview_application_process(
			@RequestParam(value = "files", required = false, defaultValue = "") MultipartFile files[],
			@RequestParam(value = "doc_type", required = false, defaultValue = "") String[] doc_type,
			@ModelAttribute("applicantbean") @Valid ApplicantInfo applicant, BindingResult result,
			RedirectAttributes attributes, HttpServletRequest request) {

		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter.format(d);

		// applicantformvalidator.validate(applicant, result);
		if (result.hasErrors()) {
			ModelAndView model = new ModelAndView("visa_applicationform");
			// Long user_id = (Long) request.getSession().getAttribute("USERID");
			// Users user = authenticationService.getuser(user_id);
			// List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(idd);
			List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();
			Long category_id = applicant.getVisainfo().getCategory();
			if (category_id != 0) {
				String category = visaapplicationservice.getCategorybyName(category_id);
				category = visaapplicationservice.getCategorybyName(category_id);
				model.addObject("category", category);
			}
			model.addObject("user", user);
			model.addObject("date", da);
			model.addObject("visatypes", visaTypes);
			model.addObject("username", user.getName());
			return model;
		}
		Long category_id = applicant.getVisainfo().getCategory();
		String category = visaapplicationservice.getCategorybyName(category_id);
		Long othr = applicant.getVisainfo().getDuration();
		Long yr = applicant.getVisainfo().getDuration_type();
		if (othr != null) {
			if (othr == 0) {
				if (yr == 0) {
					Long year = applicant.getVisainfo().getMonths();
					Long mon = year * 12;
					applicant.getVisainfo().setDuration(mon);
				}
				if (yr == 1) {
					Long month1 = applicant.getVisainfo().getMonths();
					applicant.getVisainfo().setDuration(month1);
				}
			}
		}
		String pass = applicant.getPassport_info().getPassport_num();
		boolean proceed = visaapplicationservice.checkpassexit(pass);
		// List<Long> detofpassport= visaapplicationservice.getPassdetails(pass);
		// applicant.setStatus("check");
		Long idd = applicant.getId();
		if (idd != null) {
			// ApplicantInfo forupdate=visaapplicationservice.getapplicant(idd);
			String officer = applicant.getOfficer_name();
			String remarks = applicant.getRemarks();
			String oldremark = applicant.getRemark_details();
			StringBuilder builder = new StringBuilder();
			// original applicant.setRemark_details("Remarks:"+remarks+"
			// "+"officer:"+officer+" "+"Date:"+da+ builder.append("\n")+ oldremark);
			applicant.setRemark_details(" " + remarks + " " + "officer:" + officer + " " + "Date:" + da
					+ builder.append("\n") + ",Status:Apply New");
			// applicant.getVisainfo().setCategory(category);
			visaapplicationservice.updateApplicant(applicant);
			ModelAndView modelview = new ModelAndView("visa_application_preview");
			// ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
			// String webappRoot = servletContext.getRealPath("/resources/images/");
			String uploadpath = MediaPath.UploadPath;
			for (int i = 0; i < files.length; i++) {
				if (!files[i].getOriginalFilename().trim().equals("")) {
					MultipartFile multipart = files[i];
					String filename = multipart.getOriginalFilename();
					try {
						multipart.transferTo(new File(uploadpath + filename));
					} catch (IllegalStateException | IOException e) {
						e.printStackTrace();
					}
					System.out.println("Default value is :" + doc_type[i]);
					System.out.println("File is :" + files[i].getOriginalFilename());
					DocumentsInfo doc = new DocumentsInfo();
					doc.setDoc_type(doc_type[i]);
					doc.setFile_name(files[i].getOriginalFilename());
					docs.add(doc);
					doc.setApplicant_id(idd);
				}
			}
			if (!docs.isEmpty()) {
				visaapplicationservice.saveDocuments(docs);
			}
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(idd);
			modelview.addObject("type", yr);
			modelview.addObject("user", user);
			modelview.addObject("category", category);
			modelview.addObject("sav_id", idd);
			modelview.addObject("documents", doc);
			/*
			 * modelview.addObject("applicantbean", forupdate);
			 */
			modelview.addObject("applicantbean", applicant);
			logger.info("");
			return modelview;
		} else {
			PaymentInfo payment = new PaymentInfo();
			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(applicant.getVisainfo().getCategory());
			NumberFormat formatter1 = new DecimalFormat("#0.00");
			String visa_fee = formatter1.format(vti.getFees());
			String Processing_fee = formatter1.format(vti.getProcessing_fees());
			float v_fee = Float.parseFloat((visa_fee));
			float p_fee = Float.parseFloat(Processing_fee);
			payment.setTotal_amount(BigDecimal.valueOf(vti.getFees()));
			payment.setProcessing_fee(BigDecimal.valueOf(vti.getProcessing_fees()));
			// payment.setTotal_amount((int)Math.round(vti.getFees()));
			// payment.setProcessing_fee((int)Math.round(vti.getProcessing_fees()));
			applicant.setPaymentinfo(payment);
			String officer = applicant.getOfficer_name();
			String remarks = applicant.getRemarks();
			String oldremark = applicant.getRemark_details();
			/*
			 * applicant.setRemark_details("Remarks:"+remarks+" - Officer: "
			 * +officer+" - Date: "+d+"\n");
			 */
			applicant.setRemark_details("" + remarks + " " + oldremark + ",Status:Apply New");
			// applicant.getVisainfo().setCategory(category);
			applicant.getVisainfo().setVisa_number(null);
			Long sav_id = visaapplicationservice.saveVisaApplication(applicant);
			List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
			// String webappRoot = servletContext.getRealPath("/resources/images/");
			String uploadpath = MediaPath.UploadPath;
			for (int i = 0; i < files.length; i++) {
				if (!files[i].getOriginalFilename().trim().equals("")) {
					MultipartFile multipart = files[i];
					String filename = multipart.getOriginalFilename();
					try {
						multipart.transferTo(new File(uploadpath + filename));
					} catch (IllegalStateException | IOException e) {
						e.printStackTrace();
					}
					DocumentsInfo doc = new DocumentsInfo();
					doc.setDoc_type(doc_type[i]);
					doc.setFile_name(files[i].getOriginalFilename());
					docs.add(doc);
					doc.setApplicant_id(sav_id);
				}
			}
			// applicantformvalidator.validate(applicant, result);
			if (result.hasErrors()) {
				return new ModelAndView("visa_applicationform");
			}
			// applicant.setStatus("check");
			// Long sav_id =visaapplicationservice.saveVisaApplication(applicant);
			if (!docs.isEmpty()) {
				visaapplicationservice.saveDocuments(docs);
			}
			ModelAndView modelview = new ModelAndView("visa_application_preview");
			ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(sav_id);

			modelview.addObject("type", yr);
			modelview.addObject("user", user);
			modelview.addObject("category", category);
			modelview.addObject("sav_id", sav_id);
			modelview.addObject("documents", doc);
			modelview.addObject("applicantbean", applicant1);
			return modelview;
		}
	}

	/* WORKING */

	@RequestMapping(value = "/addmore/{id}", method = RequestMethod.POST)
	public ModelAndView add_more_original(
			@RequestParam(value = "files", required = false, defaultValue = "") MultipartFile files[],
			@RequestParam(value = "doc_type", required = false, defaultValue = "") String[] doc_type,
			@PathVariable Long id,
			@RequestParam(value = "page_path", required = false, defaultValue = "") String page_path) {

		// visaapplicationservice.updateApplicant(applicant);
		List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
		// String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath = MediaPath.UploadPath;
		for (int i = 0; i < files.length; i++) {
			if (!files[i].getOriginalFilename().trim().equals("")) {
				MultipartFile multipart = files[i];
				String filename = multipart.getOriginalFilename();
				try {
					multipart.transferTo(new File(uploadpath + filename));
				} catch (IllegalStateException | IOException e) {
					e.printStackTrace();
				}
				DocumentsInfo doc = new DocumentsInfo();
				doc.setDoc_type(doc_type[i]);
				doc.setFile_name(files[i].getOriginalFilename());
				docs.add(doc);
				doc.setApplicant_id(id);
				// doc.setRenewal_id(id);
				docs.add(doc);
			}
		}
		if (docs != null) {
			visaapplicationservice.saveDocuments(docs);
		}
		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
		// return null;
		ModelAndView modelview = new ModelAndView("redirect:" + page_path);
		modelview.addObject("documents", doc);
		return modelview;
	}

	/* AJAX ADDMORE */

	@RequestMapping(value = "/addmore1/{id}", method = RequestMethod.POST)
	@ResponseBody
	public List<DocumentsInfo> add_more(
			@RequestParam(value = "files", required = false, defaultValue = "") MultipartFile files[],
			@RequestParam(value = "doc_type", required = false, defaultValue = "") String[] doc_type,
			@PathVariable Long id,
			@RequestParam(value = "page_path", required = false, defaultValue = "") String page_path) {

		// visaapplicationservice.updateApplicant(applicant);
		List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
		// String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath = MediaPath.UploadPath;
		for (int i = 0; i < files.length; i++) {
			if (!files[i].getOriginalFilename().trim().equals("")) {
				MultipartFile multipart = files[i];
				String filename = multipart.getOriginalFilename();
				try {
					multipart.transferTo(new File(uploadpath + filename));
				} catch (IllegalStateException | IOException e) {
					e.printStackTrace();
				}
				DocumentsInfo doc = new DocumentsInfo();
				doc.setDoc_type(doc_type[i]);
				doc.setFile_name(files[i].getOriginalFilename());
				docs.add(doc);
				doc.setApplicant_id(id);
				// doc.setRenewal_id(id);
				docs.add(doc);
			}
		}
		if (docs != null) {
			visaapplicationservice.saveDocuments(docs);
		}
		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);

		// return null;
		ModelAndView modelview = new ModelAndView("redirect:" + page_path);
		modelview.addObject("documents", doc);
		for (DocumentsInfo d : doc) {
			System.out.println(d.getFile_name());
		}
		return doc;
	}

	@RequestMapping(value = "/getAllDocuments", method = RequestMethod.POST)
	@ResponseBody
	public List<DocumentsInfo> getAllDocuments(@RequestParam Long appid) {

		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(appid);
		return doc;
	}

	// SUBMIT

	@RequestMapping(value = "/applynew/preview/submit", method = RequestMethod.POST)
	public ModelAndView process_application_process(@ModelAttribute("applicantbean") @Valid ApplicantInfo applicant,
			BindingResult result, HttpServletRequest request) {

		Long app_id = applicant.getId();
		if (result.hasErrors()) {
			return new ModelAndView("visa_applicationform");
		}
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		applicant.setOfficer_name(user.getName());
		// visaapplicationservice.updateStatus(app_id);
//		Date d=new Date();
//		String date= d.toString();
//		String split[]=date.split(" ");
//		String day=split[0];
//		String month=split[1];
//		String dates=split[2];
//		String year=split[5];
//		String time=split[3];
		// applicant.setRemark_details("Remarks:"+remarks+" - Officer: "+officer+" -
		// Date: "+d);
		applicant.setStatus("check");

		/*
		 * applicant.setSubmitted_date(dd);
		 */
		visaapplicationservice.updateApplicant(applicant);
		/*
		 * //GETTING AND SETTING Long sav_id
		 * =visaapplicationservice.saveVisaApplication(applicant); ApplicantInfo
		 * applicant1 = visaapplicationservice.getapplicant(sav_id); List<DocumentsInfo>
		 * doc = visaapplicationservice.getAllDocuments(sav_id);
		 */
		// modelview.addObject("documents", doc);
		// applicant.setDocuments(doc);
		// applicant.setStatus("check");
		// visaapplicationservice.update(applicant);
		// visaapplicationservice.updateApplicant(applicant);
		logger.info("*******************VISA APPLICATION APPLIED BY:::" + user.getName() + "STATUS:::"
				+ applicant.getStatus() + "******************");
		return new ModelAndView("redirect:/visa/listapplications");
	}

	@RequestMapping(value = "/view/{id}", method = RequestMethod.GET)
	public ModelAndView viewVisaApplication(@PathVariable Long id, HttpServletRequest request) {
		ModelAndView modelAndView = new ModelAndView("view");
		ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
		Long category_id = applicant.getVisainfo().getCategory();
		String category = visaapplicationservice.getCategorybyName((long) category_id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Long type = applicant.getVisainfo().getDuration_type();
		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
		modelAndView.addObject("type", type);
		modelAndView.addObject("user", user);
		modelAndView.addObject("category", category);
		modelAndView.addObject("username", user.getName());
		modelAndView.addObject("documents", doc);
		modelAndView.addObject("id", id);
		modelAndView.addObject("applicantinfo", applicant);
		return modelAndView;
	}

	// For Renewal
	@RequestMapping(value = "/view_search/renewal/{id}", method = RequestMethod.GET)
	public ModelAndView viewRenewalVisaApplication_Search(
			@RequestParam(value = "param", required = false, defaultValue = "") String search,
			@RequestParam(value = "visaid", required = false, defaultValue = "") Long visaid,
			@RequestParam(value = "passid", required = false, defaultValue = "") Long passid, @PathVariable Long id,
			HttpServletRequest request) {

		VisaInfo visainfo = new VisaInfo();
		CancelInfo cancel = new CancelInfo();
		PassportInfo passport_info = new PassportInfo();
		if (null != visaid) {
			visainfo = visaapplicationservice.visadetails(visaid);
			Long cancel_id = visaapplicationservice.getCancelIdByVisaid(visaid);
			if (cancel_id != 0) {
				cancel = visacancelservice.cancel(cancel_id);
			}
		}
		if (null != passid) {
			passport_info = renewalservice.getPassportDetailsbyId(passid);
		}
		// ModelAndView modelAndView = new ModelAndView("renewal_view");
		ModelAndView modelAndView = new ModelAndView("renewal_search");
		RenewalInfo renewal = visarenewalservice.renewal(id);
		ApplicantInfo applicant = visaapplicationservice.getapplicant(renewal.getApplicant_id());
		Long category_id = applicant.getVisainfo().getCategory();
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String category = visaapplicationservice.getCategorybyName((long) category_id);
		List<DocumentsInfo> doc = renewalservice.getAllDocumentsRenewal(id);
		List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(renewal.getApplicant_id());
		Long type = renewal.getVisainfo().getDuration_type();
		modelAndView.addObject("passport_info", passport_info);
		modelAndView.addObject("cancel", cancel);
		modelAndView.addObject("passid", passid);
		modelAndView.addObject("visaid", visaid);
		modelAndView.addObject("visainfo", visainfo);
		modelAndView.addObject("search_value", search);
		modelAndView.addObject("type", type);
		modelAndView.addObject("user", user);
		modelAndView.addObject("category", category);
		modelAndView.addObject("pdocuments", pdoc);
		modelAndView.addObject("documents", doc);
		modelAndView.addObject("id", id);
		modelAndView.addObject("applicant", applicant);
		modelAndView.addObject("renewal", renewal);
		modelAndView.addObject("type_search", "search");
		return modelAndView;
	}

	@RequestMapping(value = "/view_search/{id}", method = RequestMethod.GET)
	public ModelAndView viewVisaApplication_Search(
			@RequestParam(value = "param", required = false, defaultValue = "") String search,
			@RequestParam(value = "visaid", required = false, defaultValue = "") Long visaid,
			@RequestParam(value = "passid", required = false, defaultValue = "") Long passid, @PathVariable Long id,
			HttpServletRequest request) {
		ModelAndView modelAndView = new ModelAndView("view_search");

		VisaInfo visainfo = new VisaInfo();
		CancelInfo cancel = new CancelInfo();
		PassportInfo passport_info = new PassportInfo();
		if (null != visaid) {
			visainfo = visaapplicationservice.visadetails(visaid);
			Long cancel_id = visaapplicationservice.getCancelIdByVisaid(visaid);
			if (cancel_id != 0) {
				cancel = visacancelservice.cancel(cancel_id);
			}
		}
		if (null != passid) {
			passport_info = renewalservice.getPassportDetailsbyId(passid);
		}
		ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
		Long category_id = applicant.getVisainfo().getCategory();
		String category = visaapplicationservice.getCategorybyName((long) category_id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Long type = applicant.getVisainfo().getDuration_type();
		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
		modelAndView.addObject("passport_info", passport_info);
		modelAndView.addObject("cancel", cancel);
		modelAndView.addObject("passid", passid);
		modelAndView.addObject("visaid", visaid);
		modelAndView.addObject("visainfo", visainfo);
		modelAndView.addObject("type", type);
		modelAndView.addObject("search_value", search);
		modelAndView.addObject("user", user);
		modelAndView.addObject("category", category);
		modelAndView.addObject("username", user.getName());
		modelAndView.addObject("documents", doc);
		modelAndView.addObject("id", id);
		modelAndView.addObject("applicantinfo", applicant);
		return modelAndView;
	}

	@RequestMapping(value = "/search", method = RequestMethod.GET)
	public ModelAndView modelview(HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		ModelAndView modelAndView = new ModelAndView("search");
		modelAndView.addObject("user", user);
		modelAndView.addObject("role", role);
		return modelAndView;
	}

	@RequestMapping(value = "/search", method = RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> search(Model model, @RequestParam(value = "visa_no") String visano,
			HttpServletRequest request, HttpServletResponse response) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		System.out.println("VISA NUMBER:" + visano);
		// return "OK";
		List<ApplicantInfo> applicantList = visaapplicationservice.search(visano);
		System.out.println("AAA");
		System.out.println(applicantList.toString());
		model.addAttribute("user", user);
		model.addAttribute("applicantlist", applicantList);
		return applicantList;
	}

	@RequestMapping(value = "/search_back/{visa_no}", method = RequestMethod.GET)
	public ModelAndView search_back(@PathVariable String visa_no,
			@RequestParam(value = "visaid", required = false, defaultValue = "") Long visaid,
			@RequestParam(value = "passid", required = false, defaultValue = "") Long passid, Model model,
			HttpServletRequest request, HttpServletResponse response) {
		VisaInfo visainfo = new VisaInfo();
		CancelInfo cancel = new CancelInfo();

		if (null != visaid) {

			visainfo = visaapplicationservice.visadetails(visaid);
			Long cancel_id = visaapplicationservice.getCancelIdByVisaid(visaid);
			System.out.println("cancel id" + cancel_id);
			if (cancel_id != 0) {
				cancel = visacancelservice.cancel(cancel_id);
			}
		}
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		// return "OK";
		ModelAndView modelAndView = new ModelAndView("search");
		List<ApplicantInfo> applicantList = visaapplicationservice.search(visa_no);
		/*
		 * for (ApplicantInfo applicantInfo : applicantList) {
		 * System.out.println(applicantInfo.getPassport_info().getSur_name()); }
		 */
		model.addAttribute("role", role);
		model.addAttribute("visainfo", visainfo);
		model.addAttribute("user", user);
		model.addAttribute("applicantlist", applicantList);
		model.addAttribute("search_value", visa_no);
		model.addAttribute("visaid", visaid);
		model.addAttribute("passid", passid);
		return modelAndView;
	}

	@RequestMapping(value = "/check_passnumber", method = RequestMethod.POST)
	@ResponseBody
	public boolean CheckPassNo(Model model, @RequestParam(value = "pass") String passno, HttpServletRequest request,
			HttpServletResponse response) {
		// return "OK";
		/*
		 * List<ApplicantInfo> applicantList=visaapplicationservice.search(visano);
		 * System.out.println(applicantList.toString());
		 */
		boolean proceed = visaapplicationservice.checkpassexit(passno);
		return proceed;
	}

	@RequestMapping(value = "/CheckPassNoandAppending", method = RequestMethod.POST)
	@ResponseBody
	public PassportInfo CheckPassNoandAppending(Model model, @RequestParam(value = "pass") String passno,
			HttpServletRequest request, HttpServletResponse response) {
		System.out.println("PASSPORT_NUMBER:" + passno);
		// return "OK";
		/*
		 * List<ApplicantInfo> applicantList=visaapplicationservice.search(visano);
		 */
		// ModelAndView model=new ModelAndView("visa_applicationform");
		boolean proceed = visaapplicationservice.checkpassexit(passno);
		System.out.println("result of checking in NEW CONTROLLER:" + proceed);
		if (!proceed) {
			PassportInfo passdetails = arrivalservice.getpassportDetails(passno);
			return passdetails;
		}
		return null;
	}
	/*
	 * public class LastModelAndViewInterceptor extends HandlerInterceptorAdapter {
	 * public final static String LAST_MODEL_VIEW_ATTRIBUTE =
	 * LastModelAndViewInterceptor.class.getName() + ".lastModelAndView";
	 * 
	 * @Override public void postHandle(HttpServletRequest request,
	 * HttpServletResponse response, Object handler, ModelAndView modelAndView)
	 * throws Exception {
	 * request.getSession(true).setAttribute(LAST_MODEL_VIEW_ATTRIBUTE,
	 * modelAndView); super.postHandle(request, response, handler, modelAndView);
	 * ModelAndView mv =
	 * (ModelAndView)request.getSession().getAttribute(LastModelAndViewInterceptor.
	 * LAST_MODEL_VIEW_ATTRIBUTE); } return mv; }
	 */

	@RequestMapping(value = "/redirect/{id}", method = RequestMethod.GET)
	public ModelAndView redirect(@PathVariable Long id) {
		ModelAndView modelAndView = new ModelAndView("redirect:/applynew");
		return modelAndView;
	}

	// Ajax Process
	@RequestMapping(value = "/getvisacategory", method = RequestMethod.POST)
	public @ResponseBody List<VisaTypeInfo> showCountryList(@RequestParam String visa_type,
			@RequestParam String classification) {
		List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type, classification);
		return type_list;
	}

	@RequestMapping(value = "/getvisaclassification", method = RequestMethod.POST)
	public @ResponseBody List<VisaTypeInfo> showCountryList(@RequestParam String visa_type) {
		List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type);
		// List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type);
		return type_list;
	}

	// Ajax Process
	@RequestMapping(value = "/getFlightListIncoming", method = RequestMethod.POST)
	public @ResponseBody List<Flight_info> showCountryFlightList1(@RequestParam String visa_type) {
		// List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type);
		List<Flight_info> flights = visaapplicationservice.getallFlightsIncoming();
		return flights;
	}

	// Ajax Process
	@RequestMapping(value = "/getFlightListOutgoing", method = RequestMethod.POST)
	public @ResponseBody List<Flight_info> showCountryFlightList2(@RequestParam String visa_type) {
		// List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type);
		List<Flight_info> flights = visaapplicationservice.getallFlightsOutcoming();
		return flights;
	}

	@RequestMapping(value = "/getFlightListAll", method = RequestMethod.POST)
	public @ResponseBody List<Flight_info> showCountryFlightListAll(@RequestParam String visa_type) {
		// List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type);
		List<Flight_info> flights = arrivalservice.getallFlights();
		return flights;
	}

	// ad more ajax
	/*
	 * 
	 * @RequestMapping(value="/addmore", method=RequestMethod.POST) public
	 * ModelAndView add_more_ajax(@RequestParam(value="files", required=false,
	 * defaultValue="") MultipartFile files[],
	 * 
	 * @RequestParam(value="doc_type", required=false, defaultValue="") String[]
	 * doc_type,@RequestParam (value="id")Long id,
	 * 
	 * @RequestParam(value="page_path", required=false, defaultValue="") String
	 * page_path){ System.out.println("INSIDE NEW CONTROLLER");
	 * System.out.println("Applicant Id is :"+id);
	 * System.out.println("Page Path:"+page_path);
	 * 
	 * //visaapplicationservice.updateApplicant(applicant); List<DocumentsInfo> docs
	 * = new ArrayList<DocumentsInfo>();
	 * System.out.println("Files is "+files.length); String webappRoot =
	 * servletContext.getRealPath("/resources/images/");
	 * System.out.println("Upload Path :"+webappRoot); for (int
	 * i=0;i<files.length;i++){
	 * if(!files[i].getOriginalFilename().trim().equals("")){ MultipartFile
	 * multipart = files[i]; String filename = multipart.getOriginalFilename();
	 * System.out.println("FileName is "+filename); try { multipart.transferTo(new
	 * File(webappRoot + filename)); } catch (IllegalStateException | IOException e)
	 * { e.printStackTrace(); } System.out.println("Default value is :"+
	 * doc_type[i]); System.out.println("File is :"+files[i].getOriginalFilename());
	 * DocumentsInfo doc = new DocumentsInfo(); doc.setDoc_type(doc_type[i]);
	 * doc.setFile_name(files[i].getOriginalFilename()); docs.add(doc);
	 * doc.setApplicant_id(id); //doc.setRenewal_id(id); docs.add(doc);
	 * 
	 * } } if(docs != null){ visaapplicationservice.saveDocuments(docs); }
	 * 
	 * 
	 * //return null; ModelAndView modelview = new
	 * ModelAndView("redirect:"+page_path); return modelview;
	 * 
	 * }
	 */

	/* Report of visa */

	// GET Methods
	@RequestMapping(value = "/list_report", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView visa_report_application(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false) String officer, Model model, Integer offset,
			@RequestParam(value = "param1", required = false) Date param1,
			@RequestParam(value = "param2", required = false) Date param2, Integer maxResults,
			HttpServletRequest request, RedirectAttributes attributes) {
		/*
		 * String filePath = "/home/admin9/docs/MyFirstExcel.xlsx"; XSSFWorkbook
		 * workbook = new XSSFWorkbook(); XSSFSheet sheet =
		 * workbook.createSheet("visa_issued"); List<ApplicantInfo> list =
		 * visaapplicationservice.listbydate(offset, maxResults, param1, param2);
		 * 
		 * Object[][] datatypes = { {"Datatype", "Type", "Size(in bytes)"}, {"",
		 * "Primitive", 2}, {"float", "Primitive", 4}, {"double", "Primitive", 8},
		 * {"char", "Primitive", 1}, {"String", "Non-Primitive", "No fixed size"} };
		 * 
		 * int rowNum = 0; for (Object[] datatype : datatypes) { Row row =
		 * sheet.createRow(rowNum++); int colNum = 0; for (Object field : datatype) {
		 * Cell cell = row.createCell(colNum++); if (field instanceof String) {
		 * cell.setCellValue((String) field); } else if (field instanceof Integer) {
		 * cell.setCellValue((Integer) field); } } }
		 * 
		 * //new try { //XSSFWorkbook workbook = new XSSFWorkbook();
		 * 
		 * // XSSFSheet sheet = workbook.createSheet("sheet1");// creating a blank sheet
		 * int rownum = 0; ListIterator<ApplicantInfo> employeeListIterator =
		 * list.listIterator(); //List<PassportInfo> pass= new
		 * ArrayList<PassportInfo>();
		 * 
		 * for (ApplicantInfo user : list) { Row row = sheet.createRow(rownum++); //
		 * createList(user, row); Cell cell = row.createCell(0);
		 * cell.setCellValue(user.getPassport_info().getPassport_num());
		 * 
		 * cell = row.createCell(1); //
		 * cell.setCellValue(user.getVisainfo().getVisa_number());
		 * 
		 * } int rowIndex = 1; while (employeeListIterator.hasNext()) { ApplicantInfo
		 * employee = employeeListIterator.next(); Row row =
		 * sheet.createRow(rowIndex++);
		 * row.createCell(0).setCellValue(employee.getOfficer_name()); //
		 * row.createCell(1).setCellValue(employee.getSName());
		 * //row.createCell(2).setCellValue(employee.getAddress); }
		 * 
		 * FileOutputStream out = new FileOutputStream(new
		 * File("NewFile12345678910.xlsx")); // file name with path workbook.write(out);
		 * out.close(); } catch (Exception e) { e.printStackTrace(); }
		 * 
		 * //new
		 * 
		 * 
		 * Sheet s = workbook.createSheet(); for (int i=0; i<applicants1.size(); i++) {
		 * Row r = s.createRow(i); r.createCell(0).setCellValue( (RichTextString)
		 * applicants1.get(i) ); r.createCell(1).setCellValue( (RichTextString)
		 * applicants1.get(i) ); r.createCell(2).setCellValue( (RichTextString)
		 * applicants1.get(i) ); }
		 * 
		 * try { FileOutputStream outputStream = new FileOutputStream(filePath);
		 * workbook.write(outputStream); workbook.close(); } catch
		 * (FileNotFoundException e) { e.printStackTrace(); } catch (IOException e) {
		 * e.printStackTrace(); }
		 * 
		 * System.out.println("Done");
		 */

		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		List<Users> names = authenticationService.getNamesof();
		role.getRole_name();
		List<ApplicantInfo> applicants = visaapplicationservice.listbydate(offset, maxResults, param1, param2);
		Long c = (long) applicants.size();
		if (c == 0) {
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
		}
		Long count = visaapplicationservice.countpagination();
		model.addAttribute("user", user);
		model.addAttribute("count", c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/visa_report");
		return modelview;
	}
	// Report for payment

	@RequestMapping(value = "/list_fee_report", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView visa_fee_report(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false) String officer, Model model, Integer offset,
			@RequestParam(value = "param1", required = false) Date param1,
			@RequestParam(value = "param2", required = false) Date param2, Integer maxResults,
			HttpServletRequest request, RedirectAttributes attributes) {
		// Session session =sessionFactory.getCurrentSession();
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		System.out.println("inside checking");
		Roles role = authenticationService.get_role(user.getRole_id());
		List<Users> names = authenticationService.getNamesof();
		role.getRole_name();
		/* original */ /*
						 * List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
						 */
		/* working */ /*
						 * List<ApplicantInfo> applicants =
						 * visaapplicationservice.listpagination(offset, maxResults);
						 */
		List<ApplicantInfo> applicants = visaapplicationservice.listbydate_visa_payment(offset, maxResults, param1,
				param2);
		Long c = (long) applicants.size();
		if (c == 0) {
			System.out.println("inside zero");
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			// attributes.addFlashAttribute("message","No Records Found.");
		}
		model.addAttribute("user", user);
		// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
		// role.getRole_name());
		model.addAttribute("count", c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/visa_fee_report");
		return modelview;

	}

	@RequestMapping(value = "/report", method = RequestMethod.GET)
	public ModelAndView report(HttpServletRequest request) {
		ModelAndView modelAndView = new ModelAndView("report/report_index");
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelAndView.addObject("user", user);
		return modelAndView;
	}

	@RequestMapping(value = "/visa_processed", method = RequestMethod.GET)
	public ModelAndView visa_processed(HttpServletRequest request) {
		ModelAndView modelAndView = new ModelAndView("report/report_processed_index_payment");
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelAndView.addObject("user", user);
		return modelAndView;
	}

	@RequestMapping(value = "/payment_report", method = RequestMethod.GET)
	public ModelAndView payment_report(HttpServletRequest request) {
		ModelAndView modelAndView = new ModelAndView("report/report_index_payment");
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelAndView.addObject("user", user);
		return modelAndView;
	}

	@RequestMapping(value = "/report_bydate", method = RequestMethod.GET)
	public ModelAndView report_bydate(HttpServletRequest request) {
		ModelAndView modelAndView = new ModelAndView("report/report_index_bydate");
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelAndView.addObject("user", user);
		return modelAndView;

	}

	@RequestMapping(value = "/report_bydate_overall", method = RequestMethod.GET)
	public ModelAndView report_bydate_overall(HttpServletRequest request) {
		ModelAndView modelAndView = new ModelAndView("report/report_overall");
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelAndView.addObject("user", user);
		return modelAndView;

	}

	@RequestMapping(value = "/report_bydate_immigration", method = RequestMethod.GET)
	public ModelAndView report_bydate_immi(HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		List<Flight_info> flights = arrivalservice.getallFlights();
		ModelAndView modelAndView = new ModelAndView("report/report_index_bydate_immigration");
		modelAndView.addObject("flights", flights);
		modelAndView.addObject("user", user);
		return modelAndView;
	}

	// Direct Visa Entry

	@RequestMapping(value = "/visaentry", method = RequestMethod.GET)
	public ModelAndView addvisa(Model model, HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		// Roles role=authenticationService.get_role(user_id);
		if (role.getRole_name().equals("clerk")) {
			return new ModelAndView("redirect:/visa/listapplications");

		}
		ModelAndView modelview = new ModelAndView("visa-entry-direct");
		List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();
		modelview.addObject("user", user);
		modelview.addObject("username", user.getName());
		modelview.addObject("visatypes", visaTypes);
		modelview.addObject("newapplicant", new ApplicantInfo());
		logger.info("********************************Direct visa entry get by:::" + user.getName()
				+ "*******************************");
		return modelview;
	}

	@RequestMapping(value = "/visaentry/preview", method = RequestMethod.POST)
	public ModelAndView addvisa_preview(
			@RequestParam(value = "files", required = false, defaultValue = "") MultipartFile files[],
			@RequestParam(value = "doc_type", required = false, defaultValue = "") String[] doc_type,
			@ModelAttribute("newapplicant") @Valid ApplicantInfo applicant, BindingResult result,
			RedirectAttributes attributes, HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		// applicantformvalidator.validate_newvisa(applicant, result);
		if (result.hasErrors()) {
			ModelAndView modelview = new ModelAndView("visa-entry-direct");
			List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();
			Date d = new Date();
			Long category_id = applicant.getVisainfo().getCategory();
			if (category_id != 0) {
				String category = visaapplicationservice.getCategorybyName(category_id);
				System.out.println("CATEGORY ID IN" + category_id);
				category = visaapplicationservice.getCategorybyName(category_id);
				modelview.addObject("category", category);
			}
			modelview.addObject("user", user);
			modelview.addObject("visatypes", visaTypes);
			// modelview.addObject("username", user.getName());
			return modelview;
		}
		Long category_id = applicant.getVisainfo().getCategory();
		// ModelAndView modelview=new ModelAndView("visa-entry-direct-preview");
		String category = visaapplicationservice.getCategorybyName(category_id);
		// modelview.addObject("newapplicant", applicant);
		// modelview.addObject("category",category);
		// visaapplicationservice.saveVisaApplication(applicant);
		// return modelview;
		Long idd = applicant.getId();
		if (idd != null) {
			visaapplicationservice.updateApplicant(applicant);
			ModelAndView modelview = new ModelAndView("visa-entry-direct-preview");
			List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
			// String webappRoot = servletContext.getRealPath("/resources/images/");
			String uploadpath = MediaPath.UploadPath;
			for (int i = 0; i < files.length; i++) {
				if (!files[i].getOriginalFilename().trim().equals("")) {
					MultipartFile multipart = files[i];
					String filename = multipart.getOriginalFilename();
					try {
						multipart.transferTo(new File(uploadpath + filename));
					} catch (IllegalStateException | IOException e) {
						e.printStackTrace();
					}
					DocumentsInfo doc = new DocumentsInfo();
					doc.setDoc_type(doc_type[i]);
					doc.setFile_name(files[i].getOriginalFilename());
					docs.add(doc);
					doc.setApplicant_id(idd);
				}
			}
			if (!docs.isEmpty()) {
				visaapplicationservice.saveDocuments(docs);
			}
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(idd);
			modelview.addObject("user", user);
			modelview.addObject("category", category);
			modelview.addObject("sav_id", idd);
			modelview.addObject("documents", doc);
			modelview.addObject("newapplicant", applicant);
			return modelview;
		} else {
			Long sav_id = visaapplicationservice.saveVisaApplication(applicant);

			List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
			// String webappRoot = servletContext.getRealPath("/resources/images/");
			String uploadpath = MediaPath.UploadPath;
			for (int i = 0; i < files.length; i++) {
				if (!files[i].getOriginalFilename().trim().equals("")) {
					MultipartFile multipart = files[i];
					String filename = multipart.getOriginalFilename();
					try {
						multipart.transferTo(new File(uploadpath + filename));
					} catch (IllegalStateException | IOException e) {
						e.printStackTrace();
					}
					DocumentsInfo doc = new DocumentsInfo();
					doc.setDoc_type(doc_type[i]);
					doc.setFile_name(files[i].getOriginalFilename());
					docs.add(doc);
					doc.setApplicant_id(sav_id);
				}
			}

			// applicantformvalidator.validate_newvisa(applicant, result);
			if (result.hasErrors()) {
				return new ModelAndView("visa-entry-direct");
			}
			if (!docs.isEmpty()) {
				visaapplicationservice.saveDocuments(docs);
			}
			ModelAndView modelview = new ModelAndView("visa-entry-direct-preview");
			ApplicantInfo applicant1 = visaapplicationservice.getapplicant(sav_id);
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(sav_id);
			modelview.addObject("user", user);
			modelview.addObject("category", category);
			modelview.addObject("sav_id", sav_id);
			modelview.addObject("documents", doc);
			modelview.addObject("newapplicant", applicant1);

			return modelview;
		}
	}

	@RequestMapping(value = "/visaentry/preview/submit", method = RequestMethod.POST)
	public ModelAndView visa_submit(@ModelAttribute("newapplicant") @Valid ApplicantInfo applicant,
			HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Date now = new java.util.Date();
		Timestamp current = new java.sql.Timestamp(now.getTime());
		// applicant.setCreate_date(current);
		applicant.setStatus("issued");
		visaapplicationservice.updateApplicant(applicant);
		logger.info("*************************Direct visa entry submitted by:::" + user.getName() + "****STATUS:::   "
				+ applicant.getStatus() + "*************************");
		return new ModelAndView("redirect:/visa/listapplications");

	}

	@RequestMapping(value = "/visaentry/{sav}", method = RequestMethod.GET)
	public ModelAndView visaentry_new_edit(Model model, @PathVariable Long sav, HttpServletRequest request) {
		ModelAndView modelview = new ModelAndView("visa-entry-direct");
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		modelview.addObject("username", user.getName());
		List<VisaTypeInfo> visaTypes = visaapplicationservice.DistinctVisaType();
		Date d = new Date();
		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(sav);
		modelview.addObject("documents", doc);
		ApplicantInfo applicant = visaapplicationservice.getapplicant(sav);
		Long category_id = applicant.getVisainfo().getCategory();
		String category = visaapplicationservice.getCategorybyName(category_id);
		/*
		 * String officer=applicant.getOfficer_name(); String
		 * remarks=applicant.getRemarks(); String
		 * oldremark=applicant.getRemark_details();
		 * System.out.println("last remark in edit"+oldremark);
		 */
		/*
		 * Long duration=applicant.getVisainfo().getDuration(); Long
		 * type=applicant.getVisainfo().getDuration_type(); Long
		 * month=applicant.getVisainfo().getMonths();
		 */
		model.addAttribute("user", user);
		modelview.addObject("cat_id", category_id);
		modelview.addObject("category", category);
		// modelview.addObject("dur", month);
		modelview.addObject("visatypes", visaTypes);
		// modelview.addObject("lastupdated", oldremark);
		modelview.addObject("date", d);
		return modelview.addObject("newapplicant", applicant);
	}

	@RequestMapping(value = "/getvisaLetter", method = RequestMethod.POST)
	public @ResponseBody String getVisaLetter(@RequestParam Long app_id, @RequestParam String visa_no,
			String issued_date, String expiry_date, String sponsor) {

		// List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type);
		ApplicantInfo app = visaapplicationservice.getapplicant(app_id);
		/*
		 * DateFormat df = new SimpleDateFormat("DD-MMM-yyyy"); Date issuedDate = null;
		 * Date expiryDate = null; try { issuedDate = df.parse(issued_date); expiryDate
		 * = df.parse(expiry_date); } catch (ParseException e) { e.printStackTrace(); }
		 * if(app.getVisainfo().getIssued_date() == null) {
		 * app.getVisainfo().setVisa_number(visa_no);
		 * app.getVisainfo().setIssued_date(issuedDate);
		 * app.getVisainfo().setExpiry_date(expiryDate); app.setStatus("issued"); //}
		 */
		VisaTypeInfo typeInfo = visaapplicationservice.getvisatypebyId(app.getVisainfo().getCategory());
		TemplatesInfo template = visaapplicationservice.getTemplatebyId((long) typeInfo.getVisa_template());
		// TemplatesInfo template =
		// visaapplicationservice.getTemplatebyName("visa_letter");
		String final_template = visaapplicationservice.prepareVisaLetter(template.getTemplate(),
				app.getPassport_info().getId(), app.getVisainfo().getId(), visa_no, issued_date, expiry_date, sponsor);
		return final_template;
	}

	// RENEWAL

	@RequestMapping(value = "/getRenewalvisaLetter", method = RequestMethod.POST)
	public @ResponseBody String getRenewalVisaLetter(@RequestParam Long app_id, String issued_date, String expiry_date,
			String sponsor, String visa_num) {
		// List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(visa_type);

		RenewalInfo renew = visarenewalservice.renewal(app_id);
		/*
		 * Date expiry=renew.getVisainfo().getExpiry_date(); String
		 * expiry1=expiry.toString();
		 * System.out.println("EXPIRY DATE OF RENEWAL"+renew.getVisainfo().
		 * getExpiry_date());
		 */
		Long appid = renew.getApplicant_id();
		ApplicantInfo app = visaapplicationservice.getapplicant(appid);
		VisaTypeInfo typeInfo = visaapplicationservice.getvisatypebyId(app.getVisainfo().getCategory());
		TemplatesInfo template = visaapplicationservice.getTemplatebyId((long) typeInfo.getVisa_template());
		// TemplatesInfo template =
		// visaapplicationservice.getTemplatebyName("visa_letter");
		renew.getVisainfo().getId();
		// String final_template =
		// visaapplicationservice.prepareVisaLetter(template.getTemplate(),
		// app.getPassport_info().getId(),
		// renew.getVisainfo().getId(),"","","",sponsor);
		String final_template = visaapplicationservice.renewPrepareVisaLetter(template.getTemplate(),
				renew.getPassport_id(), renew.getVisainfo().getId(), renew.getApplicant_id(), issued_date, expiry_date,
				visa_num);
		return final_template;

	}

	// blacklisted report without flight no

	// GET Methods
	@RequestMapping(value = "/blacklisted_report_without_flightno", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView blacklisted_report(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false) String officer, Model model, Integer offset,
			@RequestParam(value = "param1", required = false) Date param1,
			@RequestParam(value = "param2", required = false) Date param2, Integer maxResults,
			HttpServletRequest request, RedirectAttributes attributes) {
		// Session session =sessionFactory.getCurrentSession();

		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		List<Users> names = authenticationService.getNamesof();
		role.getRole_name();
		/* original */ /*
						 * List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
						 */
		/* working */ /*
						 * List<ApplicantInfo> applicants =
						 * visaapplicationservice.listpagination(offset, maxResults);
						 */
		// List<ApplicantInfo> applicants =
		// visaapplicationservice.listbydate_visa_payment(offset, maxResults, param1,
		// param2);
		List<PassportInfo> applicants = visaapplicationservice.listbydate_blacklist(offset, maxResults, param1, param2);
		Long c = (long) applicants.size();
		if (c == 0) {
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			// attributes.addFlashAttribute("message","No Records Found.");
		}
		Long count = visaapplicationservice.countpagination();
		model.addAttribute("user", user);
		// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
		// role.getRole_name());
		model.addAttribute("count", c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/blacklisted_report");
		return modelview;

	}

	// blacklisted report with flight no

	// GET Methods
	@RequestMapping(value = "/blacklisted_report", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView blacklisted_report2(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false) String officer, Model model, Integer offset,
			@RequestParam(value = "param1", required = false) Date param1,
			@RequestParam(value = "param2", required = false) Date param2,
			@RequestParam(value = "param3", required = false) String param3, Integer maxResults,
			HttpServletRequest request, RedirectAttributes attributes) {
		// Session session =sessionFactory.getCurrentSession();

		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		List<Users> names = authenticationService.getNamesof();
		role.getRole_name();
		/* original */ /*
						 * List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
						 */
		/* working */ /*
						 * List<ApplicantInfo> applicants =
						 * visaapplicationservice.listpagination(offset, maxResults);
						 */
		// List<ApplicantInfo> applicants =
		// visaapplicationservice.listbydate_visa_payment(offset, maxResults, param1,
		// param2);
		List<PassportInfo> applicants = visaapplicationservice.listbydate_blacklist(offset, maxResults, param1, param2);
		Long c = (long) applicants.size();
		if (c == 0) {
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			// attributes.addFlashAttribute("message","No Records Found.");
		}
		Long count = visaapplicationservice.countpagination();
		model.addAttribute("user", user);
		// List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants,
		// role.getRole_name());
		model.addAttribute("count", c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/blacklisted_report");
		return modelview;
	}

	@RequestMapping(value = "/getInvoicetemplate", method = RequestMethod.POST)
	public @ResponseBody String getInvoicetemplate(@RequestParam Long app_id, @RequestParam String in_type) {
		ApplicantInfo app = visaapplicationservice.getapplicant(app_id);
		TemplatesInfo templatesInfo = visaapplicationservice.getTemplatebyName("invoice_template");
		String invoice_template = visaapplicationservice.prepareInvoiceTemplate(templatesInfo.getTemplate(), app,
				in_type);
		return invoice_template;
	}

	// rejected report without flight no

	// GET Methods
	@RequestMapping(value = "/rejected_report_without_flightno", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView rejected_report(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false) String officer, Model model, Integer offset,
			@RequestParam(value = "param1", required = false) Date param1,
			@RequestParam(value = "param2", required = false) Date param2, Integer maxResults,
			HttpServletRequest request, RedirectAttributes attributes) {
		// Session session =sessionFactory.getCurrentSession();
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		List<Users> names = authenticationService.getNamesof();
		role.getRole_name();
		List<PassportInfo> applicants = visaapplicationservice.listbydate_reject(offset, maxResults, param1, param2);
		Long c = (long) applicants.size();
		if (c == 0) {
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
		}
		Long count = visaapplicationservice.countpagination();
		model.addAttribute("user", user);
		model.addAttribute("count", c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/rejected_report");
		return modelview;
	}

	// with d1,d2 and flight
	@RequestMapping(value = "/rejected_report_all", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView rejected_report_all(@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false) String officer, Model model, Integer offset,
			@RequestParam(value = "param1", required = false) Date param1,
			@RequestParam(value = "param2", required = false) Date param2,
			@RequestParam(value = "param3", required = false) String param3, Integer maxResults,
			HttpServletRequest request, RedirectAttributes attributes) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		List<Users> names = authenticationService.getNamesof();
		role.getRole_name();
		List<PassportInfo> applicants = visaapplicationservice.listbydate_reject(offset, maxResults, param1, param2,
				param3);
		Long c = (long) applicants.size();
		if (c == 0) {
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
		}
		Long count = visaapplicationservice.countpagination();
		model.addAttribute("user", user);
		model.addAttribute("count", c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/rejected_report");
		return modelview;
	}

	// only flight no
	@RequestMapping(value = "/rejected_report_withonly_flightno", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView rejected_report_withonly_flightno(
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "officer", required = false) String officer, Model model, Integer offset,
			@RequestParam(value = "param1", required = false) String param1, Integer maxResults,
			HttpServletRequest request, RedirectAttributes attributes) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		List<Users> names = authenticationService.getNamesof();
		role.getRole_name();
		List<PassportInfo> applicants = visaapplicationservice.listbydate_reject_num(offset, maxResults, param1);
		Long c = (long) applicants.size();
		if (c == 0) {
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
		}
		Long count = visaapplicationservice.countpagination();
		model.addAttribute("user", user);
		model.addAttribute("count", c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);
		model.addAttribute("applicantlist", applicants);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/rejected_report");
		return modelview;

	}

	@RequestMapping(value = "/getReevidenceInvoicetemplate", method = RequestMethod.POST)
	public @ResponseBody String getReevidenceInvoicetemplate(@RequestParam Long app_id) {
		ReevidenceInfo reev = visarenewalservice.getReeveidenceDetailsById(app_id);
		ApplicantInfo app = visaapplicationservice.getapplicant(reev.getApplicant_id());
		TemplatesInfo templatesInfo = visaapplicationservice.getTemplatebyName("invoice_template");
		String invoice_template = visaapplicationservice.prepareReevidenceInvoiceTemplate(templatesInfo.getTemplate(),
				reev, app);
		return invoice_template;
	}

	@RequestMapping(value = "/sendvisaemail", method = RequestMethod.POST)
	public @ResponseBody String sendVisaEmail(@RequestParam Long appid, @RequestParam String visa_number,
			@RequestParam String issued_date, @RequestParam String expiry_date) throws FileNotFoundException {
		ApplicantInfo applicant = visaapplicationservice.getapplicant(appid);
		String first_name = "";
		// String visa_number = "";
		String sur_name = "";
		if (applicant.getEmail() == null || applicant.getEmail() == "") {
			return "no";
		} else {
			if (applicant.getPassport_info().getFirst_name() != "") {
				first_name = applicant.getPassport_info().getFirst_name();
			}
			if (applicant.getPassport_info().getSur_name() != "") {
				sur_name = applicant.getPassport_info().getSur_name();
			}
			if (applicant.getVisainfo().getVisa_number() != "") {
				visa_number = applicant.getVisainfo().getVisa_number();
			}

			String webappRoot = servletContext.getRealPath("/resources/templates/");
			String fileName = webappRoot + "welcome.html";
			// String fileName = "templates/welcome.html";
			StringBuilder result = new StringBuilder("");
			// Get file from resources folder
			ClassLoader classLoader = getClass().getClassLoader();
			File file1 = new File(fileName);
			try (Scanner scanner = new Scanner(file1)) {
				while (scanner.hasNextLine()) {
					String line = scanner.nextLine();
					line = line.replace("{{ first_name }}", sur_name + " " + first_name);
					line = line.replace("{{ visa_number }}", visa_number);
					result.append(line).append("\n");
				}
				scanner.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			VisaTypeInfo typeInfo = visaapplicationservice.getvisatypebyId(applicant.getVisainfo().getCategory());
			TemplatesInfo template = visaapplicationservice.getTemplatebyId((long) typeInfo.getVisa_template());
			String final_template = visaapplicationservice.prepareVisaLetter(template.getTemplate(),
					applicant.getPassport_info().getId(), applicant.getVisainfo().getId(), visa_number, issued_date,
					expiry_date, applicant.getSponsor_name());
			/* live */ // final String FILE_NAME = "D:\\docs\\visa_letter"+appid+".pdf";//live
			/* mirror */// final String FILE_NAME = "C:\\docs\\visa_letter"+appid+".pdf";

			final String FILE_NAME = MediaPath.Mail_letter + "visa_letter" + appid + ".pdf";
			// final String FILE_NAME = "/home/admin9/docs/visa_letter"+ appid+".pdf";

			/** mirror **/
			// final_template =
			// final_template.replace("/visa/resources/images/letter_logo.png", "C:\\Program
			// Files (x86)\\Apache Software Foundation\\Tomcat
			// 8.5\\webapps\\visa\\resources\\images\\letter_logo.png");
			// final_template =
			// final_template.replace("/visa/resources/images/signature_1.jpeg",
			// "C:\\Program Files (x86)\\Apache Software Foundation\\Tomcat
			// 8.5\\webapps\\visa\\resources\\images\\signature_1.jpeg");

			final_template = final_template.replace("/visa/resources/images/letter_logo.png",
					MediaPath.UploadPath + "letter_logo.png");
			final_template = final_template.replace("/visa/resources/images/signature_1.jpeg",
					MediaPath.UploadPath + "signature_1.jpeg");

			/** live **/
			// final_template =
			// final_template.replace("/visa/resources/images/letter_logo.png", "C:\\Program
			// Files (x86)\\Apache Software
			// Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\letter_logo.png");
			// final_template =
			// final_template.replace("/visa/resources/images/signature_1.jpeg",
			// "C:\\Program Files (x86)\\Apache Software
			// Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\signature_1.jpeg");

			/** QA **/
			// final_template =
			// final_template.replace("/visa/resources/images/letter_logo.png",
			// "http://172.16.100.33:8080/visa/resources/images/letter_logo.png");
			// final_template =
			// final_template.replace("/visa/resources/images/signature_1.jpeg",
			// "http://172.16.100.33:8080/visa/resources/images/signature_1.jpeg");

			System.out.println("File Name :" + FILE_NAME);
			try {
				OutputStream file = new FileOutputStream(new File(FILE_NAME));
				Document document = new Document();
				PdfWriter writer = PdfWriter.getInstance(document, file);
				StringBuilder htmlString = new StringBuilder();

				/** mirror **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\Tomcat
				// 8.5\\webapps\\visa\\resources\\css\\letter_email.css'/></head><body> "));
//				htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='"
//						+ MediaPath.CssPath + "letter_email.css'/></head><body> "));

				/** live **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\tomcat_new\\webapps\\visa\\resources\\css\\letter_email.css'/></head><body>
				// "));
				/** QA **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css'
				// href='http://172.16.100.33:8080/visa/resources/css/letter_email.css'/></head><body>
				// "));

				htmlString.append(new String(final_template));
				// htmlString.append(new String("<tr><td>JavaCodeGeeks</td><td><a
				// href='examples.javacodegeeks.com'>JavaCodeGeeks</a> </td></tr>"));
				htmlString.append(new String("</body></html>"));
				document.open();
				InputStream is = new ByteArrayInputStream(htmlString.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(writer, document, is);
				document.close();
				file.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String attachName = "visa_letter" + appid + ".pdf";
			String subject = "Visa Approval Notice - " + sur_name + " " + first_name + "";
			File initialFile = new File(FILE_NAME);
			mailSender.send(new MimeMessagePreparator() {
				@Override
				public void prepare(MimeMessage mimeMessage) throws Exception {
					MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
					messageHelper.setTo(applicant.getEmail());
					messageHelper.setSubject(subject);
					messageHelper.setText("", result.toString());
					messageHelper.addAttachment(attachName, initialFile);
					String attachName = "visa_letter" + appid + ".pdf";
				}
			});
			return "ok";
		}
	}

	@RequestMapping(value = "/renewal/sendvisaemail", method = RequestMethod.POST)
	public @ResponseBody String sendRenewalVisaEmail(@RequestParam Long renewalid, @RequestParam String issued_date)
			throws FileNotFoundException {
		RenewalInfo renewalinfo = visarenewalservice.renewal(renewalid);
		ApplicantInfo applicant = visaapplicationservice.getapplicant(renewalinfo.getApplicant_id());
		String first_name = "";
		String visa_number = "";
		String sur_name = "";
		if (applicant.getEmail() == null || applicant.getEmail() == "") {
			return "no";
		} else {
			if (applicant.getPassport_info().getFirst_name() != "") {
				first_name = applicant.getPassport_info().getFirst_name();
			}
			if (applicant.getPassport_info().getSur_name() != "") {
				sur_name = applicant.getPassport_info().getSur_name();
			}
			if (renewalinfo.getVisainfo().getVisa_number() != "") {
				visa_number = renewalinfo.getVisainfo().getVisa_number();
			}
			String webappRoot = servletContext.getRealPath("/resources/templates/");
			String fileName = webappRoot + "welcome.html";
			// String fileName = "templates/welcome.html";
			StringBuilder result = new StringBuilder("");

			// Get file from resources folder
			File file1 = new File(fileName);

			try (Scanner scanner = new Scanner(file1)) {
				while (scanner.hasNextLine()) {
					String line = scanner.nextLine();
					line = line.replace("{{ first_name }}", sur_name + " " + first_name);
					line = line.replace("{{ visa_number }}", visa_number);
					result.append(line).append("\n");
				}
				scanner.close();
			} catch (IOException e) {
				e.printStackTrace();
			}

			VisaTypeInfo typeInfo = visaapplicationservice.getvisatypebyId(renewalinfo.getVisainfo().getCategory());
			TemplatesInfo template = visaapplicationservice.getTemplatebyId((long) typeInfo.getVisa_template());
			String final_template = visaapplicationservice.prepareVisaLetter(template.getTemplate(),
					applicant.getPassport_info().getId(), renewalinfo.getVisainfo().getId(), "", issued_date, "",
					applicant.getSponsor_name());
			/* live */ // final String FILE_NAME =
						// "D:\\docs\\visa_letter_renewal"+renewalid+".pdf";//live
			/* mirror */ // final String FILE_NAME = "C:\\docs\\visa_letter_renewal"+renewalid+".pdf";
			final String FILE_NAME = MediaPath.Mail_letter + "visa_letter_renewal" + renewalid + ".pdf";
			// final String FILE_NAME = "/home/admin9/docs/visa_letter_renewal"+
			// renewalid+".pdf";

			/** mirror **/
			final_template = final_template.replace("/visa/resources/images/letter_logo.png",
					MediaPath.UploadPath + "letter_logo.png");
			final_template = final_template.replace("/visa/resources/images/signature_1.jpeg",
					MediaPath.UploadPath + "signature_1.jpeg");

			/** live **/
			// final_template =
			// final_template.replace("/visa/resources/images/letter_logo.png", "C:\\Program
			// Files (x86)\\Apache Software
			// Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\letter_logo.png");
			// final_template =
			// final_template.replace("/visa/resources/images/signature_1.jpeg",
			// "C:\\Program Files (x86)\\Apache Software
			// Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\signature_1.jpeg");

			/** QA **/
			// final_template =
			// final_template.replace("/visa/resources/images/letter_logo.png",
			// "http://172.16.100.33:8080/visa/resources/images/letter_logo.png");
			// final_template =
			// final_template.replace("/visa/resources/images/signature_1.jpeg",
			// "http://172.16.100.33:8080/visa/resources/images/signature_1.jpeg");
			try {
				OutputStream file = new FileOutputStream(new File(FILE_NAME));
				Document document = new Document();
				PdfWriter writer = PdfWriter.getInstance(document, file);
				StringBuilder htmlString = new StringBuilder();

				/** mirror **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='E:\\Program Files (x86)\\Apache Software
				// Foundation\\Tomcat
				// 8.5\\webapps\\visa\\resources\\css\\letter_email.css'/></head><body> "));
				htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='"
						+ MediaPath.CssPath + "letter_email.css'/></head><body> "));

				/** live **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\tomcat_new\\webapps\\visa\\resources\\css\\letter_email.css'/></head><body>
				// "));
				/** QA **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css'
				// href='http://172.16.100.33:8080/visa/resources/css/letter_email.css'/></head><body>
				// "));

				htmlString.append(new String(final_template));
				// htmlString.append(new String("<tr><td>JavaCodeGeeks</td><td><a
				// href='examples.javacodegeeks.com'>JavaCodeGeeks</a> </td></tr>"));
				htmlString.append(new String("</body></html>"));
				document.open();
				InputStream is = new ByteArrayInputStream(htmlString.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(writer, document, is);
				document.close();
				file.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String attachName = "visa_letter_renewal" + renewalid + ".pdf";
			File initialFile = new File(FILE_NAME);
			String subject = "Visa Approval Notice - " + sur_name + " " + first_name + "";
			mailSender.send(new MimeMessagePreparator() {

				@Override
				public void prepare(MimeMessage mimeMessage) throws Exception {
					MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
					messageHelper.setTo(applicant.getEmail());
					messageHelper.setSubject(subject);
					messageHelper.setText("", result.toString());
					messageHelper.addAttachment(attachName, initialFile);

					String attachName = "visa_letter_renewal" + renewalid + ".pdf";
				}
			});
			return "ok";
		}
	}

	@RequestMapping(value = "/updatePersonalData", method = RequestMethod.POST)
	public @ResponseBody String updatePersonalData(@RequestParam Long app_id, @RequestParam String phone_number,
			@RequestParam String email, @RequestParam String dob, @RequestParam String gender) {
		ApplicantInfo applicant = visaapplicationservice.getapplicant(app_id);
		applicant.setPhone(phone_number);
		applicant.setEmail(email);
		applicant.getPassport_info().setGender(gender);
		if (dob != "") {
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
			try {
				Date date = formatter.parse(dob);
				applicant.getPassport_info().setDob(date);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		visaapplicationservice.updateApplicant(applicant);
		return "ok";
	}

	@RequestMapping(value = "/renewal/invoice/email", method = RequestMethod.POST)
	public @ResponseBody String sendRenewalInvoiceEmail(@RequestParam Long app_id, @RequestParam String in_type,
			@RequestParam String template) {
		// ApplicantInfo app = visaapplicationservice.getapplicant(app_id);
		RenewalInfo renewal = renewalservice.renewal(app_id);
		ApplicantInfo app = visaapplicationservice.getapplicant(renewal.getApplicant_id());
		String first_name = "";
		String sur_name = "";
		if (app.getEmail() == null || app.getEmail() == "") {
			return "no";
		} else {
			if (app.getPassport_info().getFirst_name() != "") {
				first_name = app.getPassport_info().getFirst_name();
			}
			if (app.getPassport_info().getSur_name() != "") {
				sur_name = app.getPassport_info().getSur_name();
			}
			String webappRoot = servletContext.getRealPath("/resources/templates/");
			String fileName = webappRoot + "invoice.html";
			// String fileName = "templates/welcome.html";
			StringBuilder result = new StringBuilder("");
			// Get file from resources folder
			File file1 = new File(fileName);
			try (Scanner scanner = new Scanner(file1)) {

				while (scanner.hasNextLine()) {
					String line = scanner.nextLine();
					line = line.replace("{{ first_name }}", sur_name + " " + first_name);
					result.append(line).append("\n");
				}
				scanner.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			TemplatesInfo templatesInfo = visaapplicationservice.getTemplatebyName("invoice_template");
			// String invoice_template =
			// visaapplicationservice.prepareInvoiceTemplate(templatesInfo.getTemplate(),
			// app, in_type);
			String invoice_template = renewalservice.prepareInvoiceTemplateRenewal(templatesInfo.getTemplate(), app,
					renewal);
			// System.out.println(invoice_template);
			// final String FILE_NAME = "/home/admin9/docs/invoice_renewal"+ app_id+".pdf";
			/** live **/ // final String FILE_NAME = "D:\\docs\\invoice_renewal"+ app_id+".pdf";
			/* mirror */ // final String FILE_NAME = "C:\\docs\\invoice_renewal"+ app_id+".pdf";
			final String FILE_NAME = MediaPath.Mail_letter + "invoice_renewal" + app_id + ".pdf";
			/** live **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "C:\\Program Files (x86)\\Apache Software
			// Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\letter_logo.png");
			/** mirror **/
			invoice_template = invoice_template.replace("/visa/resources/images/letter_logo.png",
					MediaPath.UploadPath + "letter_logo.png");
			/** QA **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "http://172.16.100.33:8080/visa/resources/images/letter_logo.png");
			try {
				OutputStream file = new FileOutputStream(new File(FILE_NAME));
				Document document = new Document();
				PdfWriter writer = PdfWriter.getInstance(document, file);
				StringBuilder htmlString = new StringBuilder();
				/** mirror **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\Tomcat
				// 8.5\\webapps\\visa\\resources\\css\\email.css'/></head><body> "));
				htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='"
						+ MediaPath.CssPath + "email.css'/></head><body> "));

				/** live **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\tomcat_new\\webapps\\visa\\resources\\css\\email.css'/></head><body>
				// "));
				/** QA **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css'
				// href='http://172.16.100.33:8080/visa/resources/css/email.css'/></head><body>
				// "));

				htmlString.append(new String(invoice_template));
				// htmlString.append(new String("<tr><td>JavaCodeGeeks</td><td><a
				// href='examples.javacodegeeks.com'>JavaCodeGeeks</a> </td></tr>"));
				htmlString.append(new String("</body></html>"));
				System.out.println(htmlString);
				document.open();
				InputStream is = new ByteArrayInputStream(htmlString.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(writer, document, is);
				document.close();
				file.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String attachName = "invoice_renewal" + app_id + ".pdf";
			File initialFile = new File(FILE_NAME);
			String subject = "Visa Invoice - " + sur_name + " " + first_name + "";
			mailSender.send(new MimeMessagePreparator() {

				@Override
				public void prepare(MimeMessage mimeMessage) throws Exception {
					MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
					messageHelper.setTo(app.getEmail());
					messageHelper.setSubject(subject);
					messageHelper.setText("", result.toString());

					messageHelper.addAttachment(attachName, initialFile);
					String attachName = "invoice_renewal" + app_id + ".pdf";
				}
			});
			return "ok";
		}
	}

	@RequestMapping(value = "/revidence/invoice/email", method = RequestMethod.POST)
	public @ResponseBody String sendRevidenceInvoiceEmail(@RequestParam Long app_id, @RequestParam String in_type,
			@RequestParam String template) {
		ReevidenceInfo rev = renewalservice.getReeveidenceDetailsById(app_id);
		ApplicantInfo app = visaapplicationservice.getapplicant(rev.getApplicant_id());
		String first_name = "";
		String sur_name = "";
		if (app.getEmail() == null || app.getEmail() == "") {
			return "no";
		} else {
			if (app.getPassport_info().getFirst_name() != "") {
				first_name = app.getPassport_info().getFirst_name();
			}
			if (app.getPassport_info().getSur_name() != "") {
				sur_name = app.getPassport_info().getSur_name();
			}
			String webappRoot = servletContext.getRealPath("/resources/templates/");
			String fileName = webappRoot + "invoice.html";
			// String fileName = "templates/welcome.html";
			StringBuilder result = new StringBuilder("");
			// Get file from resources folder
			File file1 = new File(fileName);
			try (Scanner scanner = new Scanner(file1)) {
				while (scanner.hasNextLine()) {
					String line = scanner.nextLine();
					line = line.replace("{{ first_name }}", sur_name + " " + first_name);
					result.append(line).append("\n");
				}
				scanner.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			TemplatesInfo templatesInfo = visaapplicationservice.getTemplatebyName("invoice_template");
			// String invoice_template =
			// visaapplicationservice.prepareInvoiceTemplate(templatesInfo.getTemplate(),
			// app, in_type);
			// String invoice_template =
			// renewalservice.prepareInvoiceTemplateRenewal(templatesInfo.getTemplate(),
			// app, renewal);
			String invoice_template = visaapplicationservice
					.prepareReevidenceInvoiceTemplate(templatesInfo.getTemplate(), rev, app);
			// System.out.println(invoice_template);
			// final String FILE_NAME = "/home/admin9/docs/invoice_reevidence"+
			// app_id+".pdf";
			/** live **/ // final String FILE_NAME = "D:\\docs\\invoice_reevidence"+ app_id+".pdf";
			/* mirror */// final String FILE_NAME = "C:\\docs\\invoice_reevidence"+ app_id+".pdf";
			final String FILE_NAME = MediaPath.Mail_letter + "invoice_reevidence" + app_id + ".pdf";
			/** live **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "C:\\Program Files (x86)\\Apache Software
			// Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\letter_logo.png");
			/** mirror **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "C:\\Program Files (x86)\\Apache Software Foundation\\Tomcat
			// 8.5\\webapps\\visa\\resources\\images\\letter_logo.png");
			invoice_template = invoice_template.replace("/visa/resources/images/letter_logo.png",
					MediaPath.UploadPath + "letter_logo.png");
			/** QA **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "http://172.16.100.33:8080/visa/resources/images/letter_logo.png");
			try {
				OutputStream file = new FileOutputStream(new File(FILE_NAME));
				Document document = new Document();
				PdfWriter writer = PdfWriter.getInstance(document, file);
				StringBuilder htmlString = new StringBuilder();
				/** mirror **/
				htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='"
						+ MediaPath.CssPath + "email.css'/></head><body> "));
				/** live **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\tomcat_new\\webapps\\visa\\resources\\css\\email.css'/></head><body>
				// "));
				/** QA **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css'
				// href='http://172.16.100.33:8080/visa/resources/css/email.css'/></head><body>
				// "));
				htmlString.append(new String(invoice_template));
				// htmlString.append(new String("<tr><td>JavaCodeGeeks</td><td><a
				// href='examples.javacodegeeks.com'>JavaCodeGeeks</a> </td></tr>"));
				htmlString.append(new String("</body></html>"));
				document.open();
				InputStream is = new ByteArrayInputStream(htmlString.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(writer, document, is);
				document.close();
				file.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String attachName = "invoice_reevidence" + app_id + ".pdf";
			File initialFile = new File(FILE_NAME);
			String subject = "Visa Invoice - " + sur_name + " " + first_name + "";
			mailSender.send(new MimeMessagePreparator() {

				@Override
				public void prepare(MimeMessage mimeMessage) throws Exception {
					MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
					messageHelper.setTo(app.getEmail());
					messageHelper.setSubject(subject);
					messageHelper.setText("", result.toString());

					messageHelper.addAttachment(attachName, initialFile);
					String attachName = "invoice_reevidence" + app_id + ".pdf";
				}

			});

			return "ok";
		}
	}

	@RequestMapping(value = "/send/invoice/email", method = RequestMethod.POST)
	public @ResponseBody String sendInvoiceEmail(@RequestParam Long app_id, @RequestParam String in_type,
			@RequestParam String template) {
		ApplicantInfo app = visaapplicationservice.getapplicant(app_id);
		String first_name = "";
		String sur_name = "";
		if (app.getEmail() == null || app.getEmail() == "") {
			return "no";
		} else {
			if (app.getPassport_info().getFirst_name() != "") {
				first_name = app.getPassport_info().getFirst_name();
			}
			if (app.getPassport_info().getSur_name() != "") {
				sur_name = app.getPassport_info().getSur_name();
			}
			String webappRoot = servletContext.getRealPath("/resources/templates/");
			String fileName = webappRoot + "invoice.html";

			// String fileName = "templates/welcome.html";
			StringBuilder result = new StringBuilder("");

			// Get file from resources folder
			File file1 = new File(fileName);
			try (Scanner scanner = new Scanner(file1)) {
				while (scanner.hasNextLine()) {
					String line = scanner.nextLine();
					line = line.replace("{{ first_name }}", sur_name + " " + first_name);
					result.append(line).append("\n");
				}
				scanner.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			TemplatesInfo templatesInfo = visaapplicationservice.getTemplatebyName("invoice_template");
			String invoice_template = visaapplicationservice.prepareInvoiceTemplate(templatesInfo.getTemplate(), app,
					in_type);
			// System.out.println(invoice_template);
			// final String FILE_NAME = "/home/admin9/docs/visa_invoice_"+ app_id+".pdf";
			/* live */ // final String FILE_NAME = "D:\\docs\\visa_invoice_"+ app_id+".pdf";
			/* mirror */ // final String FILE_NAME = "C:\\docs\\visa_invoice_"+ app_id+".pdf";
			final String FILE_NAME = MediaPath.Mail_letter + "visa_invoice_" + app_id + ".pdf";
			/** live **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "C:\\Program Files (x86)\\Apache Software
			// Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\letter_logo.png");
			/** mirror **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "C:\\Program Files (x86)\\Apache Software Foundation\\Tomcat
			// 8.5\\webapps\\visa\\resources\\images\\letter_logo.png");
			invoice_template = invoice_template.replace("/visa/resources/images/letter_logo.png",
					MediaPath.UploadPath + "letter_logo.png");

			/** QA **/
			// invoice_template =
			// invoice_template.replace("/visa/resources/images/letter_logo.png",
			// "http://172.16.100.33:8080/visa/resources/images/letter_logo.png");
			System.out.println("File Name :" + FILE_NAME);
			try {
				OutputStream file = new FileOutputStream(new File(FILE_NAME));
				Document document = new Document();
				PdfWriter writer = PdfWriter.getInstance(document, file);
				StringBuilder htmlString = new StringBuilder();
				/** mirror **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\Tomcat
				// 8.5\\webapps\\visa\\resources\\css\\email.css'/></head><body> "));
				htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='"
						+ MediaPath.CssPath + "email.css'/></head><body> "));

				/** live **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css' href='C:\\Program Files (x86)\\Apache Software
				// Foundation\\tomcat_new\\webapps\\visa\\resources\\css\\email.css'/></head><body>
				// "));
				/** QA **/
				// htmlString.append(new String("<html><head><link rel='stylesheet'
				// type='text/css'
				// href='http://172.16.100.33:8080/visa/resources/css/email.css'/></head><body>
				// "));
				htmlString.append(new String(invoice_template));
				// htmlString.append(new String("<tr><td>JavaCodeGeeks</td><td><a
				// href='examples.javacodegeeks.com'>JavaCodeGeeks</a> </td></tr>"));
				htmlString.append(new String("</body></html>"));
				System.out.println(htmlString);
				document.open();
				InputStream is = new ByteArrayInputStream(htmlString.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(writer, document, is);
				document.close();
				file.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String attachName = "visa_invoice_" + app_id + ".pdf";
			File initialFile = new File(FILE_NAME);
			String subject = "Visa Invoice - " + sur_name + " " + first_name + "";
			mailSender.send(new MimeMessagePreparator() {

				@Override
				public void prepare(MimeMessage mimeMessage) throws Exception {
					MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
					messageHelper.setTo(app.getEmail());
					messageHelper.setSubject(subject);
					messageHelper.setText("", result.toString());
					messageHelper.addAttachment(attachName, initialFile);
					String attachName = "visa_invoice_" + app_id + ".pdf";
				}

			});

			return "ok";
		}

	}

	@RequestMapping(value = "/visaCategory/byId", method = RequestMethod.POST)
	public @ResponseBody VisaTypeInfo getVisaCategorybyId(@RequestParam Long cat_id) {
		System.out.println("Category Id is :" + cat_id);
		VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(cat_id);
		return vti;
	}

	@RequestMapping(value = "/issueAjax", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> IssueAjax(@RequestParam Long app_id, @RequestParam String visa_no,
			String issued_date, String expiry_date, String sponsor, String generatedTemplate,
			HttpServletRequest request) {
		System.out.println("Applicant  Id is :" + app_id);
		Map<String, String> response = new HashMap<String, String>();
		boolean visaNumberExists = visaapplicationservice.checkVisanoExists(visa_no);
		if (visaNumberExists) {
			// Return Map with Status Code 0
			response.put("status_code", "0");
			response.put("status_message", "Visa Number Exists Already");
			response.put("updated", "false");
		} else {
			Users user = (Users) request.getSession().getAttribute("LOGGEDIN_USER");
			String userName = user.getName();
			DateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
			// Date startDate = df.parse(startDate);
			Date d = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			String da = formatter.format(d);
			Date expiryDate = null;
			Date issuedDate = null;
			try {
				expiryDate = df.parse(expiry_date);
				issuedDate = df.parse(issued_date);
			} catch (ParseException e) {

				e.printStackTrace();
			}
			// boolean is_visano_exist=visaapplicationservice.checkVisanoExists(visa_no);
			ApplicantInfo applicant = visaapplicationservice.getapplicant(app_id);
			String remarks = applicant.getRemarks();
			String oldRemarks = applicant.getRemark_details();
			// applicant.setRemark_details(" " +" - Officer: "+userName+" - Date:
			// "+da+"\n"+oldRemarks);
			applicant.setRemark_details("" + remarks + " - Officer: " + userName + " - Date: " + da
					+ "-Status:Issue Visa" + "\n" + oldRemarks);
			applicant.getVisainfo().setIssued_date(issuedDate);
			applicant.getVisainfo().setExpiry_date(expiryDate);
			applicant.getVisainfo().setVisa_number(visa_no);
			applicant.getVisainfo().setIssued_officer(userName);
			applicant.getVisainfo().setVisa_letter(generatedTemplate);
			applicant.setStatus("issued");
			try {
				Long id = visaapplicationservice.updateApplicant(applicant);
			} catch (DataIntegrityViolationException e) {
				response.put("status_code", "0");
				response.put("status_message", "Visa Number Exists Already");
				response.put("updated", "false");
			} finally {
				int status = visaapplicationservice.updateSequences(applicant.getVisainfo().getVisa_type(),
						applicant.getVisainfo().getClassification(), "issuance_seq");

			}
			// Return Response after Update Visa Number
			// System.out.println("Status :"+ status);

			response.put("status_code", "1");
			response.put("status_message", "Updated Successfully");
			response.put("updated", "true");
		}
		return response;
	}

	@RequestMapping(value = "/issueRenewalAjax", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> issueRenewalAjax(@RequestParam Long app_id, String issued_date,
			String sponsor, String visa_number, String generatedTemplate, HttpServletRequest request) {

		Map<String, String> response = new HashMap<String, String>();
		boolean visaNumberExists = visaapplicationservice.checkVisanoExists(visa_number);
		if (visaNumberExists) {
			// Return Map with Status Code 0
			response.put("status_code", "0");
			response.put("status_message", "Visa Number Exists Already");
			response.put("updated", "false");
		} else {
			Users user = (Users) request.getSession().getAttribute("LOGGEDIN_USER");

			String userName = user.getName();
			DateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
			// System.out.println("String Expiry Date is :"+expiry_date);
			// Date startDate = df.parse(startDate);
			Date d = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			String da = formatter.format(d);

			Date expiryDate = null;
			Date issuedDate = null;
			try {
				// expiryDate = df.parse(expiry_date);
				issuedDate = df.parse(issued_date);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			RenewalInfo renewal = renewalservice.renewal(app_id);
			ApplicantInfo app = visaapplicationservice.getapplicant(renewal.getApplicant_id());
			app.getVisainfo().setIs_renewed(1);
			visaapplicationservice.updateApplicant(app);
			String oldRemarks = renewal.getRemark_details();
			String remarks = renewal.getRemarks();
			// renewal.setRemark_details(" "+" - Officer: "+userName+" - Date:
			// "+da+"\n"+oldRemarks);
			renewal.setRemark_details("" + remarks + " - Officer: " + userName + " - Date: " + da
					+ ",Status:Issue Renewal" + "\n" + oldRemarks);
			renewal.getVisainfo().setIssued_date(issuedDate);
			renewal.getVisainfo().setVisa_number(visa_number);
			renewal.getVisainfo().setVisa_letter(generatedTemplate);
			// renewal.getVisainfo().setExpiry_date(expiryDate);
			// renewal.getVisainfo().setIs_renewed(1);
			renewal.setStatus("renewed");
			try {
				renewalservice.updateVisaRenewal(renewal);
			} catch (DataIntegrityViolationException e) {
				response.put("status_code", "0");
				response.put("status_message", "Visa Number Exists Already");
				response.put("updated", "false");
			} finally {
				visaapplicationservice.updateSequences(renewal.getVisainfo().getVisa_type(),
						renewal.getVisainfo().getClassification(), "renewal_seq");
			}
			// return app_id;
			response.put("status_code", "1");
			response.put("status_message", "Updated Successfully");
			response.put("updated", "true");
		}
		return response;
	}

	@RequestMapping(value = "/CheckActiveVisa", method = RequestMethod.POST)
	@ResponseBody
	public List<ApplicantInfo> CheckActiveVisa(Model model, @RequestParam(value = "pass") String passno,
			HttpServletRequest request, HttpServletResponse response) {

		/* System.out.println("url"+Url.activevisa); */
		// return "OK";
		/*
		 * List<ApplicantInfo> applicantList=visaapplicationservice.search(visano);
		 * System.out.println(applicantList.toString());
		 */

		// ModelAndView model=new ModelAndView("visa_applicationform");
		boolean proceed = visaapplicationservice.checkpassexit(passno);
		System.out.println("result of checking in NEW CONTROLLER:" + proceed);

		if (!proceed) {

			List<ApplicantInfo> appdetails = visaapplicationservice.CheckActiveVisa(passno);

			return appdetails;

		}

		return null;

	}

	@RequestMapping(value = "/invoicepopupAjax", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> invoiceAjax(@RequestParam Long app_id, @RequestParam String remarks,
			@RequestParam String invoice_number, String generatedTemplate, HttpServletRequest request) {
		Map<String, String> response = new HashMap<String, String>();
		int is_invoiced = visaapplicationservice.isInvoicedIssuance(app_id);
		boolean exists = visaapplicationservice.checkInvoiceExists(invoice_number);
		if (is_invoiced == 1) {
			response.put("status_code", "2");
			response.put("status_message", "Invoiced Already");
			response.put("updated", "false");
		} else if (exists) {
			response.put("status_code", "0");
			response.put("status_message", "Invoice Number Exists Already");
			response.put("updated", "false");
		} else {
			Date d = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			String da = formatter.format(d);
			ApplicantInfo applicant = visaapplicationservice.getapplicant(app_id);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			Long category_idd = applicant.getVisainfo().getCategory();
			// String remarks=applicant.getRemarks();
			String officer = applicant.getOfficer_name();
			String oldremark = applicant.getRemark_details();
			applicant.setStatus("invoiced");
			applicant.setRemarks(remarks);
			applicant.getPaymentinfo().setInvoice_letter(generatedTemplate);
			// applicant.setRemark_details(" "+remarks+" - Officer: "+users+" - Date:
			// "+da+"\n"+oldremark);
			applicant.setRemark_details(" " + remarks + " - Officer: " + users + " - Date: " + da
					+ ",Status:Generate Invoice" + "\n" + oldremark);
			// INVOICE
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(applicant.getVisainfo().getCategory());
			String invoice_format = vti.getInvoice_format();
			String visa_type = applicant.getVisainfo().getVisa_type();
			Long countofvisa = visaapplicationservice.getCountofInvoicedinIssued2(visa_type,
					applicant.getVisainfo().getClassification());
			System.out.println("COUNT OF VISA IN INVOICED" + countofvisa);
			String counts = String.format("%04d", countofvisa + 1);

			// String invoice_number=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
			// System.out.println("INVOICE NUMBER IN GEN SUBMIT"+invoice_number);
			applicant.getPaymentinfo().setInvoice_no(invoice_number);
			// INVOICE
			applicant.getPaymentinfo().setIs_invoiced(1);
			visaapplicationservice.updateApplicant(applicant);
			int status = visaapplicationservice.updateSequences(applicant.getVisainfo().getVisa_type(),
					applicant.getVisainfo().getClassification(), "invoice_seq");
			response.put("status_code", "1");
			response.put("status_message", "updated_successfully");
			response.put("updated", "true");
			response.put("inv_num", invoice_number);
		}
		return response;
	}

	// renewal invoice print

	@RequestMapping(value = "/renewal_invoicepopupAjax", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> rev_invoiceAjax(@RequestParam Long app_id, @RequestParam String remarks,
			@RequestParam String invoice_number, HttpServletRequest request) {
		// System.out.println("Remark in invoice"+remarks);
		Map<String, String> response = new HashMap<String, String>();
		int is_invoiced = visaapplicationservice.isInvoicedRenewal(app_id);
		boolean exists = visaapplicationservice.checkInvoiceExists(invoice_number);
		if (is_invoiced == 1) {
			response.put("status_code", "2");
			response.put("status_message", "Invoiced Already");
			response.put("updated", "false");
		} else if (exists) {
			response.put("status_code", "0");
			response.put("status_message", "Invoice Number Exists Already");
			response.put("updated", "false");
		} else {
			Date d = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			String da = formatter.format(d);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			RenewalInfo renewal = renewalservice.renewal(app_id);
			// String remarks=renewal.getRemarks();
			String officer = renewal.getOfficer_name();
			String oldremark = renewal.getRemark_details();
			// ApplicantInfo
			// app=visaapplicationservice.getapplicant(renewal.getApplicant_id());
			renewal.setStatus("re_invoiced");
			renewal.getPaymentinfo().setIs_invoiced(1);
			// renewal.setRemark_details(" "+remarks+" - Officer: "+users+" - Date:
			// "+da+"\n"+oldremark);
			renewal.setRemark_details("" + remarks + " - Officer: " + users + " - Date: " + da
					+ ",Status:Generate Invoice" + "\n" + oldremark);
			// INVOICE
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
			String invoice_format = vti.getInvoice_format();
			String visa_type = renewal.getVisainfo().getVisa_type();
			Long countofvisa = visaapplicationservice.getCountofInvoicedinIssued2(visa_type,
					renewal.getVisainfo().getClassification());
			String counts = String.format("%04d", countofvisa + 1);
			// String invoice_number=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
			renewal.getPaymentinfo().setInvoice_no(invoice_number);
			// INVOICE

			renewalservice.updateVisaRenewal(renewal);
			int status = visaapplicationservice.updateSequences(renewal.getVisainfo().getVisa_type(),
					renewal.getVisainfo().getClassification(), "invoice_seq");
			response.put("status_code", "1");
			response.put("status_message", "updated_successfully");
			response.put("updated", "true");
			response.put("inv_num", invoice_number);
		}

		return response;

	}

	@RequestMapping(value = " /reevidenceInvoiceAjax", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> reevidenceInvoiceAjax(@RequestParam Long app_id, @RequestParam String remarks,
			@RequestParam String invoice_number, HttpServletRequest request) {

		System.out.println("INSIDE REEVIDENCE INVOICE AJAX");
		Map<String, String> response = new HashMap<String, String>();
		boolean exists = visaapplicationservice.checkInvoiceExists(invoice_number);
		int is_invoiced = visaapplicationservice.isInvoicedReevidence(app_id);
		if (is_invoiced == 1) {
			response.put("status_code", "2");
			response.put("status_message", "Invoiced Already");
			response.put("updated", "false");
		} else if (exists) {
			response.put("status_code", "0");
			response.put("status_message", "Invoice Number Exists Already");
			response.put("updated", "false");
		} else {
			Date d = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			String da = formatter.format(d);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users = user.getName();
			ReevidenceInfo reevidence = renewalservice.getReeveidenceDetailsById(app_id);
			String oldremark = reevidence.getRemark_details();
			// reevidence.setRemark_details(" "+remarks+" - Officer: "+users+" - Date:
			// "+da+"\n"+oldremark);
			reevidence.setRemark_details("" + remarks + " - Officer: " + users + " - Date: " + da
					+ ",Status:Generate Invoice" + "\n" + oldremark);

			reevidence.setStatus("invoiced");
			reevidence.setRemarks(remarks);
			// invoice number
			DateFormat dateFormat = new SimpleDateFormat("yy");
			Date date = new Date();
			VisaInfo visa = visaapplicationservice.visadetails(reevidence.getRe_visaid());
			VisaTypeInfo vti = visaapplicationservice.getvisatypebyId(visa.getCategory());
			String invoice_format = "INV-REV";
			System.out.println("visa type" + visa.getVisa_type());
			System.out.println("classi" + visa.getClassification());
			Long countofvisa = renewalservice.getCountofInvoicedinReevidence(visa.getVisa_type(),
					visa.getClassification());
			Long total_count = countofvisa + 1;
			System.out.println("Total Count is :" + total_count);
			String counts = String.format("%04d", countofvisa + 1);
			// String invoice_no=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
			System.out.println("INVOICE_NO IN REEVIDENCE " + invoice_number);
			reevidence.getPaymentinfo().setInvoice_no(invoice_number);
			// invoice number
			renewalservice.updateReevidenceInfo(reevidence);
			response.put("status_code", "1");
			response.put("status_message", "updated_successfully");
			response.put("updated", "true");
			response.put("inv_num", invoice_number);
		}

		return response;

	}

	@RequestMapping(value = "/MonthDifference", method = RequestMethod.POST)
	public @ResponseBody Long MonthDifference(
			@RequestParam(value = "param1") @DateTimeFormat(pattern = "MMddyyyy") Date param1,
			@RequestParam(value = "param2") @DateTimeFormat(pattern = "MMddyyyy") Date param2) {

		System.out.println("INSIDE NEW MONTH DIFF CONTROLLER");
		System.out.println("current date" + param1); // @RequestParam(value="param1")
														// @DateTimeFormat(pattern="MMddyyyy") Date param1,
		System.out.println("outside officer" + param2);
		Calendar startCalendar = new GregorianCalendar();
		// startCalendar.setTime(param1);
		Date today = new Date();
		startCalendar.setTime(today);
		Calendar endCalendar = new GregorianCalendar();
		endCalendar.setTime(param2);

		int diffYear = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
		int diffMonth = diffYear * 12 + endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH);

		/*
		 * LocalDate start= param1; LocalDate end=param2; start =
		 * param1.withDayOfMonth(1); end = end.withDayOfMonth(1);
		 * System.out.println("difference"+(long) Months.monthsBetween(start,
		 * end).getMonths()); return (long) Months.monthsBetween(start,
		 * end).getMonths();
		 */
		// return (long) 5;

		return (long) diffMonth;
	}

	@RequestMapping(value = "/CheckingBanConditions", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> CheckingBanConditions(Model model, @RequestParam(value = "pass") String passno,
			HttpServletRequest request) {
		String black1 = "no";
		String deport1 = "no";
		String ban1 = "no";
		Map<String, String> response = new HashMap<String, String>();
		// System.out.println("INSIDE CHECKING CONTROLLER");
		// System.out.println("PASSPORT_NUMBER:"+passno);
		boolean proceed = visaapplicationservice.checkpassexit(passno);
		System.out.println("result of checking in NEW CONTROLLER:" + proceed);

		boolean black = arrivalservice.isBlacklisted(passno);
		boolean deport = arrivalservice.isDeported(passno, null);
		boolean ban = arrivalservice.isTravelban(passno, null);

		if (black) {
			black1 = "yes";
		}
		if (deport) {
			deport1 = "yes";
		}
		if (ban) {
			ban1 = "yes";
		}
		System.out.println("VALUE OF DEPORT" + deport);
		System.out.println("VALUE OF DEPORT1" + deport1);
		response.put("black", black1);
		response.put("deport", deport1);
		response.put("ban", ban1);

		return response;

	}

	@RequestMapping(value = "/getcategory", method = RequestMethod.POST)
	public @ResponseBody String getCategoryById(@RequestParam(value = "id") Long id) {
		System.out.println("inside category:" + id);
		String category = visaapplicationservice.getCategorybyName(id);
		System.out.println("catgeory value:" + category);
		return category;
	}

	@RequestMapping(value = "/CheckingPassportInUse", method = RequestMethod.POST)
	@ResponseBody
	public boolean CheckingPassportInUse(Model model, @RequestParam(value = "pass") String passno,
			HttpServletRequest request) {
		boolean exists = false;
		System.out.println("INSIDE PASSPORT IN USE CHECKING CONTROLLER");
		System.out.println("PASSPORT_NUMBER:" + passno);
		// boolean proceed=visaapplicationservice.checkpassexit(passno);
		// System.out.println("result of checking in NEW CONTROLLER:"+proceed);
		PassportInfo pass = arrivalservice.getpassportDetails(passno);
		// System.out.println("PASSPOORT ID"+pass.getId());
		if (null != pass) {

			List<ApplicantInfo> app = (List<ApplicantInfo>) visaapplicationservice.getInProgressVisa(pass.getId());
			System.out.println("APPLICANT DATA" + app.size());
			for (ApplicantInfo applicantInfo : app) {
				System.out.println("applicant" + applicantInfo.getId());

			}
			List<RenewalInfo> renewlist = visaapplicationservice.getInProgressRenewVisa(pass.getId());
			List<CancelInfo> cancellist = visaapplicationservice.getInProgressCancelVisa(pass.getId());
			List<ReevidenceInfo> reevidInfo = visaapplicationservice.getInProgressReevidanceVisa(pass.getId());
			System.out.println("ARUN");
			System.out.println("Iss " + app.size());
			System.out.println("Renew" + renewlist.size());
			System.out.println("Cancel" + cancellist.size());
			System.out.println("REevi" + reevidInfo.size());

			// for(ReevidenceInfo info:reevidInfo){
			// System.out.println("IDD : "+info.getId());
			// }

			if (app.size() > 0 || renewlist.size() > 0 || cancellist.size() > 0 || reevidInfo.size() > 0) {
				exists = true;
			}
		}
		return exists;

	}

	@RequestMapping(value = "/searchResult/listapplications/{status}/{officer}", method = RequestMethod.GET)
	public String searchResult_visa_list_application(@PathVariable String status, @PathVariable String officer,
			Model model, Integer offset, Integer maxResults, HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users = user.getName();
		System.out.println("inside BOTH OFFICER AND STATUS" + status + "" + officer);
		role.getRole_name();
		List<Users> names = authenticationService.getNamesof();
		Long count = visaapplicationservice.count_of_officer_and_status(status, officer);
		List<ApplicantInfo> officer_filter = visaapplicationservice
				.getApplicantInfos_byofficerAndStaus_pagination(officer, status, offset, maxResults);
		System.out.println("count" + visaapplicationservice.count_of_officer_and_status(status, officer));
		System.out.println("*******************************************************");
		System.out.println("USER" + user);
		model.addAttribute("searchList", searchList);
		model.addAttribute("user", user);
		model.addAttribute("applicantlist", officer_filter);
		model.addAttribute("username", names);
		model.addAttribute("count", visaapplicationservice.count_of_officer_and_status(status, officer));
		model.addAttribute("fcount", count);
		model.addAttribute("role", role);

		return "list";

	}

	// Save Issuance Existing Visa Letter
	@RequestMapping(value = "/issuance/existing/visaletter", method = RequestMethod.GET)
	public void saveExistingIssuanceLetter() {
		System.out.println("inside save visa letter issuance");
		visaapplicationservice.saveExistingVisaLetterIssuance();
	}

	@RequestMapping(value = "/renewal/existing/visaletter", method = RequestMethod.GET)
	public void saveExistingRenewalLetter() {
		System.out.println("INSIDE RENEWAL EXISTING VISA LETTER");
		visaapplicationservice.saveExistingVisaLetterRenewal();
	}

	@RequestMapping(value = "/renewal/checkstatus", method = RequestMethod.GET)
	@ResponseBody
	public Map<String, String> checkRenewalstatus(@RequestParam("vissnum") int id) {
		System.out.println("Checking the status of the application");
		Map<String, String> response = new HashMap<String, String>();
		List<RenewalInfo> app = visaapplicationservice.CheckstatusOfRenewal(id);
		if (app.size() > 0) {
			for (RenewalInfo info : app) {
				if (!info.getStatus().equals("renewed")) {
					response.put("status", "exists");
				} else {
					response.put("status", "none");
				}
			}
		}

		return response;
	}

	@RequestMapping(value = "/renewal/checkcancelstatus", method = RequestMethod.GET)
	@ResponseBody
	public Map<String, String> checkCAncelstatus(@RequestParam("id") int id) {
		System.out.println("Checking the status of the Cancelled application");
		Map<String, String> response = new HashMap<String, String>();
		List<CancelInfo> app = visaapplicationservice.CheckstatusOfCancel(id);
		System.out.println("ARRAY--" + Arrays.asList(app).size());

		CancelInfo cancelObj = new CancelInfo();
		for (CancelInfo objCancel : app) {
			cancelObj.setStatus(objCancel.getStatus());
			System.out.println("ARRAY-222-------------------" + objCancel.getStatus());
		}

		if (app.size() > 0) {
			if (cancelObj.getStatus().equals(null)) {
				response.put("status", "none");
			}

			else {

				response.put("status", "exists");
			}
		} else {
			response.put("status", "none");
		}

		return response;
	}

	@RequestMapping(value = "/renewal/checkreevidencestatus", method = RequestMethod.GET)
	@ResponseBody
	public Map<String, String> checkReevidencestatus(@RequestParam("id") int id) {
		System.out.println("Checking the status of the Cancelled application");
		Map<String, String> response = new HashMap<String, String>();
		List<ReevidenceInfo> app = visaapplicationservice.CheckstatusOfReevidence(id);
		if (app.size() > 0) {
			for (ReevidenceInfo info : app) {
				if (!info.getStatus().equals("reevidenced")) {
					response.put("status", "exists");
				} else {
					response.put("status", "none");
				}
			}
		}

		return response;
	}

	@RequestMapping(value = "/docUpload", method = RequestMethod.POST)
	public ModelAndView modelviewdocUpload(
			@RequestParam(value = "files", required = false, defaultValue = "") MultipartFile files[],
			@RequestParam(value = "doc_type", required = false, defaultValue = "") String[] doc_type,
			@ModelAttribute("applicantinfo") ApplicantInfo applicant, BindingResult result,
			RedirectAttributes attributes, HttpServletRequest request) {
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		// System.out.println("inside edit "+sav);
		// System.out.println("MEEEEEEEEEGhAMMA"+applicant.getId());

		List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
		System.out.println("Files is " + files.length);
		// String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath = MediaPath.UploadPath;
		System.out.println("Upload Path :" + uploadpath);
		for (int i = 0; i < files.length; i++) {
			if (!files[i].getOriginalFilename().trim().equals("")) {
				MultipartFile multipart = files[i];
				String filename = multipart.getOriginalFilename();
				try {
					multipart.transferTo(new File(uploadpath + filename));
				} catch (IllegalStateException | IOException e) {
					e.printStackTrace();
				}
				System.out.println("Default value is :" + doc_type[i]);
				System.out.println("File is :" + files[i].getOriginalFilename());
				DocumentsInfo doc = new DocumentsInfo();
				doc.setDoc_type(doc_type[i]);
				doc.setFile_name(files[i].getOriginalFilename());
				docs.add(doc);
				doc.setApplicant_id(applicant.getId());

			}

		}
		if (!docs.isEmpty()) {
			visaapplicationservice.saveDocuments(docs);

		}

		// List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(idd);

		ModelAndView modelAndView = new ModelAndView("view");
		ApplicantInfo applicants = visaapplicationservice.getapplicant(applicant.getId());
		Long category_id = applicants.getVisainfo().getCategory();
		String category = visaapplicationservice.getCategorybyName((long) category_id);

		String users = user.getName();
		System.out.println("USER_NAME" + users);

		Long type = applicants.getVisainfo().getDuration_type();

		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(applicant.getId());

		modelAndView.addObject("type", type);
		modelAndView.addObject("user", user);
		modelAndView.addObject("category", category);
		modelAndView.addObject("username", user.getName());
		modelAndView.addObject("documents", doc);
		modelAndView.addObject("id", applicant.getId());
		modelAndView.addObject("status", "sucess");
		modelAndView.addObject("applicantinfo", applicants);
		return modelAndView;

	}

	@RequestMapping(value = "/newappAddmore1/{id}", method = RequestMethod.POST)
	@ResponseBody
	public List<DocumentsInfo> add_morenew(
			@RequestParam(value = "files", required = false, defaultValue = "") MultipartFile files[],
			@RequestParam(value = "doc_type", required = false, defaultValue = "") String[] doc_type,
			@PathVariable Long id,
			@RequestParam(value = "page_path", required = false, defaultValue = "") String page_path) {

		// System.out.println("INSIDE NEW AJAX
		// CONTROLLERRRRRRRRRRRRRRRRRRRRRRRRRRRRRRRRRR");
		System.out.println("Applicant Id is :" + id);
		System.out.println("Page Path:" + page_path);
		// visaapplicationservice.updateApplicant(applicant);
		List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
		System.out.println("Files is " + files.length);
		// String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath = MediaPath.UploadPath;
		System.out.println("Upload Path :" + uploadpath);
		for (int i = 0; i < files.length; i++) {
			if (!files[i].getOriginalFilename().trim().equals("")) {
				MultipartFile multipart = files[i];
				String filename = multipart.getOriginalFilename();
				System.out.println("FileName is " + filename);
				try {
					multipart.transferTo(new File(uploadpath + filename));
				} catch (IllegalStateException | IOException e) {
					e.printStackTrace();
				}
				System.out.println("Default value is :" + doc_type[i]);
				System.out.println("File is :" + files[i].getOriginalFilename());
				DocumentsInfo doc = new DocumentsInfo();
				doc.setDoc_type(doc_type[i]);
				doc.setFile_name(files[i].getOriginalFilename());
				docs.add(doc);
				doc.setApplicant_id(id);
				// doc.setRenewal_id(id);
				docs.add(doc);

			}

		}
		if (docs != null) {
			visaapplicationservice.saveDocuments(docs);
		}

		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);

		// return null;
		ModelAndView modelview = new ModelAndView("redirect:" + page_path);
		modelview.addObject("documents", doc);
		System.out.println("document size:" + doc.size());

		for (DocumentsInfo d : doc) {
			System.out.println(d.getFile_name());
		}
		return doc;

	}

}
