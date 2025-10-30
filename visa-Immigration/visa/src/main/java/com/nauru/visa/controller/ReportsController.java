package com.nauru.visa.controller;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.google.common.net.MediaType;
import com.itextpdf.text.pdf.hyphenation.TernaryTree.Iterator;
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
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.TravelBanInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.ArrivalService;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.ReportsService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaCancelService;
import com.nauru.visa.service.VisaRenewalService;

@SuppressWarnings("deprecation")
@Controller
@RequestMapping(value="/reports")

public class ReportsController   {
	
	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	@Autowired
	public VisaRenewalService renewalservice;
	
	@Autowired
	public AuthenticationService authenticationService;
	
	@Autowired
	public ReportsService reportsService;
	
	@Autowired
	public AdminService adminservice;
	
	@Autowired
	public VisaCancelService visacancelservice;
	
	@Autowired
	public ArrivalService arrivalservice;
	
	
	
	@Autowired
	 ServletContext context;
	
	 private static final int BUFFER_SIZE = 4096;
	 private static final String path="/resources/Downloads/";
     
	
	
	@RequestMapping(value="/list_report", method=RequestMethod.GET)
	@ResponseBody
	public ModelAndView visa_report_application(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
		System.out.println("TESTING");
		System.out.println("outside status"+param1);
		System.out.println("outside officer"+param2);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		List<Users> names=authenticationService.getNamesof();
		role.getRole_name();
		String downloadFolder = context.getRealPath(path);
		String fileName = "Issuance.xls";
		String excelPath = downloadFolder+fileName;
	//	List<ApplicantInfo> applicants = reportsService.getApplicantInfosByCountry(param1, param2);
		List<ApplicantInfo> applicants = reportsService.getApplicantInfosByDate(param1, param2);
		//List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
		String excelLink  = reportsService.prepareIssuanceExcel(applicants, excelPath);
		Long c=(long) applicants.size();
		if(c==0)
		{
			ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			return modelAndView;
		}
		return new ModelAndView("redirect:/download/file/"+fileName);
	}
	
	
	
	
	@RequestMapping(value="/renewal_list_report", method=RequestMethod.GET)
	@ResponseBody
	public  ModelAndView visa_renewal_report_application(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
		System.out.println("outside status"+param1);
		System.out.println("outside officer"+param2);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		List<Users> names=authenticationService.getNamesof();
		role.getRole_name();

		
		String fileName="Renewal_Report.xls";
		String downloadFolder = context.getRealPath(path);
		String excelPath = downloadFolder+fileName;
		//List<RenewalInfo> renewals=reportsService.getRenewalInfos();
		//List<RenewalInfo> renewals = reportsService.getApplicantInfosByCountry(param1, param2);

		List<RenewalInfo> renewals=reportsService.getRenewalInfosByDate(param1, param2);
		String excelLink  = reportsService.prepareRenewalExcel(renewals, excelPath);
		Long c=(long) renewals.size();
		System.out.println("excellink"+excelLink);
		System.out.println("size of excel"+excelLink.length());
		Long size=(long) excelLink.length();
		System.out.println("size"+size);
		System.out.println("RENEWAL SIZE"+c);
		if(c==0)
		{
		  	ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			return modelAndView;
			
		}
		/*if(excelLink.length()==size){
			System.out.println("inside new download");
			ModelAndView mv = new ModelAndView("redirect:/reports/download/pdf/"+filename);
			return mv;

		}*/
		return new ModelAndView("redirect:/download/file/"+fileName);
	}
	
	@RequestMapping(value="/reevidence_list_report", method=RequestMethod.GET)
	@ResponseBody
	public ModelAndView reevidence_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
		System.out.println("outside status"+param1);
		System.out.println("outside officer"+param2);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		List<Users> names=authenticationService.getNamesof();
		role.getRole_name();

		String fileName="Reevidence_Report.xls";
		String downloadFolder = context.getRealPath(path);
		String excelPath = downloadFolder+fileName;
		//List<ReevidenceInfo> rev = reportsService.getReevidenceInfos();
		List<ReevidenceInfo> rev = reportsService.getReevidenceInfosByDate(param1, param2);
		System.out.println("REEVIDENCE LIST"+rev.toString());
		System.out.println("reevidence size"+rev.size());
		String excelLink  = reportsService.prepareReevidenceExcel(rev, excelPath);
		Long c=(long) rev.size();
		if(c==0)
		{
			ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			return modelAndView;
		}
		return new ModelAndView("redirect:/download/file/"+fileName);
	}
	
	//BLACKLISTED REPORT
	@RequestMapping(value="/blacklisted_list_report", method=RequestMethod.GET)
	@ResponseBody
	public ModelAndView blacklisted_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
		System.out.println("outside status"+param1);
		System.out.println("outside officer"+param2);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		List<Users> names=authenticationService.getNamesof();
		role.getRole_name();
		//String excelPath = "/home/admin9/docs/Blacklisted_Report.xls";
		String fileName="Blacklisted_Report.xls";
		String downloadFolder = context.getRealPath(path);
		String excelPath = downloadFolder+fileName;
		//List<BlacklIstedInfo> black = adminservice.getAllBlacklisted();
		List<BlacklIstedInfo> black =reportsService.getBlacklistedInfosByDate(param1, param2);
		System.out.println("REEVIDENCE LIST"+black.toString());
		System.out.println("reevidence size"+black.size());
		String excelLink  = reportsService.prepareBlacklistedExcel(black, excelPath);
		Long c=(long) black.size();
		if(c==0)
		{
			ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			return modelAndView;
		}
		return new ModelAndView("redirect:/download/file/"+fileName);
	}
	
	//DEPORTATION REPORT
	@RequestMapping(value="/deported_list_report", method=RequestMethod.GET)
	@ResponseBody
	public ModelAndView deported_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
		System.out.println("outside status"+param1);
		System.out.println("outside officer"+param2);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		List<Users> names=authenticationService.getNamesof();
		role.getRole_name();
		//String excelPath = "/home/admin9/docs/Deported_Report.xls";
		String fileName="Deported_Report.xls";
		String downloadFolder = context.getRealPath(path);
		String excelPath = downloadFolder+fileName;
		//List<DeportedInfo> deport = adminservice.getAllDeported();
		List<DeportedInfo> deport = reportsService.getDeportedInfosByDate(param1, param2);
		System.out.println("REEVIDENCE LIST"+deport.toString());
		System.out.println("reevidence size"+deport.size());
		String excelLink  = reportsService.prepareDeportedExcel(deport, excelPath);
		Long c=(long) deport.size();
		if(c==0)
		{
			ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			return modelAndView;
		}
		return new ModelAndView("redirect:/download/file/"+fileName);
	}
	
	//TRAVELBAN REPORT
	@RequestMapping(value="/travelbaned_list_report", method=RequestMethod.GET)
	@ResponseBody
	public ModelAndView travelbaned_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
		System.out.println("outside status"+param1);
		System.out.println("outside officer"+param2);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		List<Users> names=authenticationService.getNamesof();
		role.getRole_name();
		//String excelPath = "/home/admin9/docs/Travelbaned_Report.xls";
		String fileName="Travelbaned_Report.xls";
		String downloadFolder = context.getRealPath(path);
		String excelPath = downloadFolder+fileName;
		//List<TravelBanInfo> travel = adminservice.getAllTravelBanned();
		List<TravelBanInfo> travel = reportsService.getTravelbanInfosByDate(param1, param2);
		System.out.println("REEVIDENCE LIST"+travel.toString());
		System.out.println("reevidence size"+travel.size());
		String excelLink  = reportsService.prepareTravelBanedExcel(travel, excelPath);
		Long c=(long) travel.size();
		if(c==0)
		{
			ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
			model.addAttribute("message", "No Records Found!");
			model.addAttribute("user", user);
			return modelAndView;
		}
		return new ModelAndView("redirect:/download/file/"+fileName);
	}
	
	//CANCELLED REPORT
		@RequestMapping(value="/cancel_list_report", method=RequestMethod.GET)
		@ResponseBody
		public ModelAndView cancelleded_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
			System.out.println("outside status"+param1);
			System.out.println("outside officer"+param2);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			List<Users> names=authenticationService.getNamesof();
			role.getRole_name();

			//String excelPath = "/home/admin9/docs/Cancelled_Report.xls";
			String fileName="Cancelled_Report.xls";
			String downloadFolder = context.getRealPath(path);
			String excelPath = downloadFolder+fileName;
			//List<CancelInfo> cancel =reportsService.getCancelInfos();
			List<CancelInfo> cancel =reportsService.getCanelInfosByDate(param1, param2);
			System.out.println("REEVIDENCE LIST"+cancel.toString());
			System.out.println("reevidence size"+cancel.size());
			String excelLink  = reportsService.prepareCancelledExcel(cancel, excelPath);
			Long c=(long) cancel.size();
			if(c==0)
			{
				ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
				model.addAttribute("message", "No Records Found!");
				model.addAttribute("user", user);
				return modelAndView;
			}
			return new ModelAndView("redirect:/download/file/"+fileName);
		}
		
		
		
		//ISSUANCE FEE REPORT
				@RequestMapping(value="/list_fee_report", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView issuance_fee__report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Issuance_Payment_Report.xls";
					String fileName="Issuance_Payment_Report.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<ApplicantInfo> payment =reportsService.listbydate_visa_payment(param1, param2);
					System.out.println("PAYMENT LIST"+payment.toString());
					System.out.println("PAYMENT size"+payment.size());
					String excelLink  = reportsService.prepareIssuancePaymentedExcel(payment, excelPath);
					Long c=(long) payment.size();
					if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_index_payment");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return modelAndView;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);
				}
				
				
				//RENEWAL FEE REPORT
				
				@RequestMapping(value="/renewal_fee_report", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView renewal_fee_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Renewal_Payment_Report.xls";
					String fileName="Renewal_Payment_Report.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<RenewalInfo> renewal_payment =reportsService.renewal_fee_report(param1, param2);
					System.out.println("PAYMENT LIST"+renewal_payment.toString());
					System.out.println("PAYMENT size"+renewal_payment.size());
					String excelLink  = reportsService.prepareRenewalPaymentedExcel(renewal_payment, excelPath);
					Long c=(long) renewal_payment.size();
					if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_index_payment");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return modelAndView;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);
				}
				
				//REEVIDENCE FEE REPORT
				@RequestMapping(value="/reevidencefee_fee_report", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView reevidencefee_fee_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Reevidence_Payment_Report.xls";
					String fileName="Reevidence_Payment_Report.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<ReevidenceInfo> reevidence_payment =reportsService.reevidencefee_fee_report(param1, param2);
					System.out.println("PAYMENT LIST"+reevidence_payment.toString());
					System.out.println("PAYMENT size"+reevidence_payment.size());
					String excelLink  = reportsService.prepareReevidencePaymentedExcel(reevidence_payment, excelPath);
					Long c=(long) reevidence_payment.size();
					if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_index_payment");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return modelAndView;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);
				}
				
				
				@RequestMapping(value="/all_processed_visa", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView all_processed_visa(Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("inside all proceesd");
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Processed_Visa_Report.xls";
					String fileName="Processed_Visa_Report.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<ApplicantInfo> all_processed_visa =reportsService.listbydate_visa_payment(param1, param2);
					System.out.println("PAYMENT LIST"+all_processed_visa.toString());
					System.out.println("PAYMENT size"+all_processed_visa.size());
					String excelLink  = reportsService.prepareIssuanceExcel(all_processed_visa, excelPath);
					Long c=(long) all_processed_visa.size();
					if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_processed_index_payment");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return modelAndView;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);
				}
				
				
				@RequestMapping(value="/active_processed_visa", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView active_processed_visa(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="Active_Visa_Report.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<ApplicantInfo> all_processed_visa =reportsService.active_processed_visa(param1, param2);
					System.out.println("PAYMENT LIST"+all_processed_visa.toString());
					System.out.println("PAYMENT size"+all_processed_visa.size());
					String excelLink  = reportsService.prepareIssuanceExcel(all_processed_visa, excelPath);
					Long c=(long) all_processed_visa.size();
					if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_processed_index_payment");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return modelAndView;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

				}
				

				
				//incoming only flight no
				
				
				
				@RequestMapping(value="/incoming_list_reportby_flight", method=RequestMethod.GET)
				//public ModelAndView incominglistArrivals3(Model model,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
					public ModelAndView incominglistArrivals3(Model model,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){

					System.out.println("INSIDE  new CONTROLLER of REport only flight");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					System.out.println("flight no"+param3);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="Incoming_Report_ByFlight.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					//List<ApplicantInfo> all_processed_visa =reportsService.active_processed_visa(param1, param2);
					List<PassengerInfo> arrivals = reportsService.getAllArrivalsbydateFlight(param3);
					//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);

					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size"+arrivals.size());
					String excelLink  = reportsService.prepareArrivalByFlightExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
						
							
					}
				//incoming with flight,and two dates.
				
				@RequestMapping(value="/incoming_list_report", method=RequestMethod.GET)
				public ModelAndView incominglistArrivals(Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
					
					System.out.println("INSIDE  new CONTROLLER of REport only flight");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					System.out.println("flight no"+param3);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="All_Arrivals_Bydate.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<PassengerInfo> arrivals = reportsService.getAllArrivalsbydate( param1, param2,param3);


					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size"+arrivals.size());
					String excelLink  = reportsService.prepareArrivalByFlightExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
					
						
						
					
				}
				

				//incoming with two dates.
				
				@RequestMapping(value="/incoming_list_report_without_flightno", method=RequestMethod.GET)
				public ModelAndView incominglistArrivalsNoflight(Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
					
					System.out.println("INSIDE  new CONTROLLER of REport no flight");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					System.out.println("flight no"+param3);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="All_Arrivals_Without_Flight.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<PassengerInfo> arrivals = reportsService.getAllArrivalsbydate( param1, param2);


					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size"+arrivals.size());
					String excelLink  = reportsService.prepareArrivalByFlightExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
					
						
						
					
				}
				
				
                 //outgoing only flight no
				
				
				
				@RequestMapping(value="/outgoing_list_report_byflight", method=RequestMethod.GET)
				//public ModelAndView incominglistArrivals3(Model model,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
					public ModelAndView outGoinglistArrivals3(Model model,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){

					System.out.println("INSIDE  new CONTROLLER of REport outgoing only flight");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					System.out.println("flight no"+param3);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="Departure_Report_ByFlight.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					//List<ApplicantInfo> all_processed_visa =reportsService.active_processed_visa(param1, param2);
					List<PassengerInfo> arrivals = reportsService.getAllArrivalsbydateFlight(param3);
					//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);

					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size"+arrivals.size());
					String excelLink  = reportsService.prepareArrivalByFlightExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
						
							
					}
				
				
	             //outgoing with flight,and two dates.
				
				@RequestMapping(value="/outgoing_list_report", method=RequestMethod.GET)
				public ModelAndView outgoinglistArrivals(Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
					
					System.out.println("INSIDE  new CONTROLLER of REport only flight");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					System.out.println("flight no"+param3);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="All_Departure_Bydate.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<PassengerInfo> arrivals = reportsService.getAllArrivalsbydate( param1, param2,param3);


					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size"+arrivals.size());
					String excelLink  = reportsService.prepareArrivalByFlightExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
					
						
						
					
				}
				
				
                //outgoing with two dates.
				
				@RequestMapping(value="/outgoing_list_report_without_flightno", method=RequestMethod.GET)
				public ModelAndView outgoinglistArrivalsNoflight(Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
					
					System.out.println("INSIDE  new CONTROLLER of REport no flight");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					System.out.println("flight no"+param3);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="All_Departure_Without_Flight.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<PassengerInfo> arrivals = reportsService.getAllDeparturebbydate(param1, param2);

					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size"+arrivals.size());
					String excelLink  = reportsService.prepareArrivalByFlightExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
					
						
						
					
				}
				
	//Overstayed Report
				@RequestMapping(value="/overstayer_list_report", method=RequestMethod.GET)
				public ModelAndView overstayer_report(Model model,@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer,@RequestParam(value="param1",required=false) Date param1,@RequestParam(value="param2", required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("Inside overatayer controller");
					
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					String downloadFolder = context.getRealPath(path);
					String fileName="Overstayer_Report.xls";
					String excelPath = downloadFolder+fileName;
										
					List<OverStayedInfo> overstayer=reportsService.getOverStayedInfoByDate(param1, param2);
					String excelLink  = reportsService.prepareOverstayerExcel(overstayer, excelPath);
					System.out.println("vvbb="+overstayer.toString());
					Long c=(long) overstayer.size();
					if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return modelAndView;

					}
					
					return new ModelAndView("redirect:/download/file/"+fileName);
					
				}
				
				@RequestMapping(value="/all_incoming_and_outgoing_list_report", method=RequestMethod.GET)
				public ModelAndView all_arrival_list_report(Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,HttpServletRequest request,RedirectAttributes attributes){
					
					System.out.println("INSIDE  new CONTROLLER of REport inout by date ");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="All_Arrival_and_Departure_Bydate.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<PassengerInfo> arrivals = reportsService.getAllArrivalandDeparturebydate(param1, param2);


					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size hello"+arrivals.size());
					String excelLink  = reportsService.prepareAllArrivalDepartureExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						System.out.println("inside zero");
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
					
						
						
					
				}
				
				
				
				@RequestMapping(value="/all_incoming_and_outgoing_list_currentdate", method=RequestMethod.GET)
				public ModelAndView all_incoming_and_outgoing_list_currentdate(Model model, Integer offset,HttpServletRequest request,RedirectAttributes attributes){
					
					System.out.println("INSIDE  new CONTROLLER of REport inout by date ");
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					//System.out.println("outside status"+param1);
					//System.out.println("outside officer"+param2);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					//String excelPath = "/home/admin9/docs/Active_Visa_Report.xls";
					String fileName="All_Arrival_and_Departure_Currentdate.xls";
					String downloadFolder = context.getRealPath(path);
					String excelPath = downloadFolder+fileName;
					List<PassengerInfo> arrivals = reportsService.getAllArrivalandDeparturebyCurrentdate();


					System.out.println("PAYMENT LIST"+arrivals.toString());
					System.out.println("PAYMENT size"+arrivals.size());
					String excelLink  = reportsService.prepareAllArrivalDepartureExcel(arrivals, excelPath);
					Long c=(long) arrivals.size();
					if(c==0)
					{
						ModelAndView model1= new ModelAndView("report/report_index_bydate_immigration");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return model1;
					}
					return new ModelAndView("redirect:/download/file/"+fileName);

						
					
				}
				
				
				
				
				
				
		//Potential Overstayed Report
				@RequestMapping(value="/potential_overstayer_list_report", method=RequestMethod.GET)
				public ModelAndView potentialoverstayer_report(Model model,HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("Inside overatayer controller");
					
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					String downloadFolder = context.getRealPath(path);
					String fileName="Potential_Overstayer_Report.xls";
					String excelPath = downloadFolder+fileName;
									
					List<OverStayedInfo> overstayer=reportsService.checkPotentialOverStayed();
					System.out.println("POTTENTIAL SIZE:"+overstayer.size());
					String excelLink  = reportsService.preparePotentialOverstayerExcel(overstayer, excelPath);
					System.out.println("vvbb="+overstayer.toString());
					Long c=(long) overstayer.size();
					/*//if(c==0)
					//{
						ModelAndView modelAndView=new ModelAndView("report/report_index_bydate");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						return modelAndView;

					//}
*/					
					return new ModelAndView("redirect:/download/file/"+fileName);
					
				}
				
		//REPORT OVERALL new application
				@RequestMapping(value="/list_report_overall", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView visa_report_application_Ovrall(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("TESTING RENEEWAL REPORT");
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					String downloadFolder = context.getRealPath(path);
					String fileName = "OverallNewApplication.xls";
					String excelPath = downloadFolder+fileName;
					System.out.println("HAIIIIIIIiii ###"+excelPath);
					List<Map<String,Object>> applicants=reportsService.getOverallReportByDateNewApp(param1, param2);
					System.out.println("LAAAAAAAAST");
					 String excelLink  = reportsService.prepareOverallRenewReportExcel(applicants, excelPath);
//					for(Object obj : applicants) {
//						System.out.println(obj[1]);
//					}
				//	Long c=(long) applicants.size();
				//	if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_overall");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						//return modelAndView;
						return new ModelAndView("redirect:/download/file/"+fileName);
					}
				}
				
				
				@RequestMapping(value="/list_report_overallRenew", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView visa_report_application_Ovrall_Renew(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					System.out.println("TESTING RENEEWAL REPORT");
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					List<Users> names=authenticationService.getNamesof();
					role.getRole_name();
					String downloadFolder = context.getRealPath(path);
					String fileName = "OverallRenewApplication.xls";
					String excelPath = downloadFolder+fileName;
					System.out.println("HAIIIIIIIiii ###"+excelPath);
					List<Map<String,Object>> applicants=reportsService.getOverallReportByDateRenew(param1, param2);
					System.out.println("LAAAAAAAAST");
					 String excelLink  = reportsService.prepareOverallRenewReportExcel(applicants, excelPath);
//					for(Object obj : applicants) {
//						System.out.println(obj[1]);
//					}
				//	Long c=(long) applicants.size();
				//	if(c==0)
					{
						ModelAndView modelAndView=new ModelAndView("report/report_overall");
						model.addAttribute("message", "No Records Found!");
						model.addAttribute("user", user);
						//return modelAndView;
						return new ModelAndView("redirect:/download/file/"+fileName);
					}
				//	return new ModelAndView("redirect:/download/file/"+fileName);
				}
				
}
