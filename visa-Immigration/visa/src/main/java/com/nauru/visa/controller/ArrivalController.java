package com.nauru.visa.controller;


import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.ArrivalHelper;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.JsonApi;
import com.nauru.visa.models.JsonUtils;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.ScanInfo;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.models.WrapperObjects;
import com.nauru.visa.models.inOut;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.ArrivalService;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.utils.MediaPath;

import org.apache.commons.lang.time.DateUtils;
import org.apache.log4j.Logger;
@Controller
@RequestMapping(value="/arrival")
public class ArrivalController {
	
	
	@Autowired
	public ArrivalService arrivalservice;
	
	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	@Autowired
	ServletContext servletContext;
	
	@Autowired
	public AuthenticationService authenticationService;
	
	@Autowired
	public AdminService adminservice;
	
	@Autowired
	@Resource(name="listSearchArrival")
	Map<String, String> searchList;
	
	private Logger logger=Logger.getLogger(ArrivalController.class);
	
	@InitBinder
    public void initBinder(WebDataBinder binder) {
        CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
        binder.registerCustomEditor(Date.class, editor);
        binder.registerCustomEditor(Timestamp.class, editor);
    }
	
	
	@RequestMapping(value="/search/list",method=RequestMethod.POST)
	public String issuanceSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy){
		System.out.println("Search Value is :"+searchValue);
		System.out.println("Filter By is :"+filterBy);
		List<ArrivalHelper> arrivals = arrivalservice.getArrivalSearchResult(searchValue, filterBy);
		model.addAttribute("arrivals", arrivals);
		model.addAttribute("searchList", searchList);
		model.addAttribute("searchValue", searchValue);
		model.addAttribute("filterBy", filterBy);
		return "arrival/listarrivals";
		
	}
	
	
	@RequestMapping(value="/api/login/{email}/{password}", method=RequestMethod.GET)
	public @ResponseBody Map<String,String> getLogin(@PathVariable String email, @PathVariable String password){
		System.out.println("username is :"+email);
		System.out.println("Password is :"+password);
		//Generate Hash Password 
		String passwordHash = authenticationService.generate_hash(password);	
		Map<String, String> resposneString = new HashMap<String, String>();
		Long user_id = authenticationService.check_login(email.trim().toString(), passwordHash);
		
		if(user_id != null){
			Users  user = authenticationService.getuser(user_id);
			Roles role  = authenticationService.get_role(user.getRole_id());
			resposneString.put("status", "success");
			resposneString.put("status_msg", "User Found");
			resposneString.put("user_id", user.getId().toString());
			resposneString.put("username", user.getName().toString());
			resposneString.put("user_email", user.getEmail().toString());
			resposneString.put("RoleId", user.getRole_id().toString());
			resposneString.put("RoleName", role.getRole_name());
		}else{
			resposneString.put("status", "error");
			resposneString.put("status_msg", "No User found");
			
			
		}
		
		return resposneString;
	}
	
	
	
	@RequestMapping(value="/arrivalform", method=RequestMethod.GET)
	public ModelAndView ArrivalForm(HttpServletRequest request){
		
		ModelAndView modelview = new ModelAndView("arrival/arrival_form");
		ScanInfo scan = arrivalservice.getLastInserted();
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		

		//Get All Flights
		List<Flight_info> flights = visaapplicationservice.getallFlightsIncoming();
		
		/*PassportInfo pass = new PassportInfo();
		try {
			BeanUtils.copyProperties(pass, scan);
		} catch (IllegalAccessException | InvocationTargetException e) {
			
			e.printStackTrace();
		}*/
		//System.out.println("Passport num from scan is "+scan.getPassport_num());
		if(scan == null){
			modelview.addObject("passportinfo", new ScanInfo());
		}else{
			modelview.addObject("passportinfo",scan);
			
		}
		
		//modelview.addObject("passportinfo",scan);
		
		modelview.addObject("user", user);
		modelview.addObject("flights", flights);
		return modelview;
		
	}
	
	@RequestMapping(value="/listrenewals", method=RequestMethod.GET)
	public ModelAndView listRenewals(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		ModelAndView modelview = new ModelAndView("arrivals/listarrivals");
		modelview.addObject("user", user);
		modelview.addObject("role", role);
		logger.info("******************************List arrivals get by:::"+user.getName()+"********************************");
		return modelview;
	}
	
	@RequestMapping(value="/process/arrivalform",params="checkout", method=RequestMethod.POST)
	public ModelAndView processform(@ModelAttribute("passportinfo") @Valid PassportInfo passport, BindingResult result, HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		if(result.hasErrors()){
			System.out.println(result.toString());
		}
		ModelAndView modelview=new ModelAndView("arrival/arrival_form");
		modelview.addObject("user", user);
		return modelview;
	}
	
	//POST for Direct Checkout
	@RequestMapping(value="/arrivalform",params="checkout", method=RequestMethod.POST)
	public ModelAndView checkoutArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,@RequestParam("flight_no") String flight_no,@RequestParam(value="visa_id",required=false) Long visa_id,BindingResult result,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
		PassportInfo passinfo = arrivalservice.getpassportDetails(passport.getPassport_num());
		Long passportId;
		if(passinfo != null){
			passportId = passinfo.getId();
		}else{
			passportId = arrivalservice.SavePassportInfo(passport);
		}
		/*Long passportId= null;
		if(passinfo != null){
			if(passinfo.getId() != null){
				 passportId = arrivalservice.SavePassportInfo(passport);
			}else{
				 passportId = passinfo.getId();
				
			}
			
		}*/
		
		PassengerInfo passenger = new PassengerInfo();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		
		passenger.setFlight_num(flight_no);
		passenger.setPassport_id(passportId);
		passenger.setVisa_id(visa_id);
		passenger.setStatus("approved");
		arrivalservice.SavePassengerInfo(passenger);
		
		ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
		modelview.addObject("user", user);
		modelview.addObject("passportinfo", passport);
		return modelview;
	}
	//POST for Eligible 
	@RequestMapping(value="/arrivalform",params="eligible", method=RequestMethod.POST)
	public ModelAndView eligibleArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,@RequestParam("flight_no") String flight_no,@RequestParam(value="visa_id",required=false) Long visa_id,BindingResult result,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		
		List<VisaTypeInfo> visaTypes=visaapplicationservice.DistinctVisaType();
	
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
		PassportInfo passinfo = arrivalservice.getpassportDetails(passport.getPassport_num());
		Long passportId;
		if(passinfo != null){
			 //passportId = arrivalservice.SavePassportInfo(passport);
			passportId = passinfo.getId();
		}else{
			 //passportId = passinfo.getId();
			 passportId = arrivalservice.SavePassportInfo(passport);
			
		}
		PassengerInfo passenger = new PassengerInfo();
		passenger.setFlight_num(flight_no);
		passenger.setPassport_id(passportId);
		passenger.setVisa_id(visa_id);
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		
		//DateFormat dateFormat1 = new SimpleDateFormat("dd-MMM-yy");
		
		passenger.setCreated_date(dateFormat.format(date));
		
		passenger.setStatus("inprogress");
		Long id = arrivalservice.SavePassengerInfo(passenger);
		ModelAndView modelview = new ModelAndView("arrival/applicationform");
		modelview.addObject("passportinfo", passport);
		ApplicantInfo applicant = new ApplicantInfo();
		
		applicant.setPassport_info(passport);
		modelview.addObject("applicantinfo", applicant);
		modelview.addObject("id", id);
		modelview.addObject("visatypes", visaTypes);
		modelview.addObject("user", user);
		logger.info("*******************************Eligiblie for on arrival by:::"+user.getName()+"*******************************************");
		return modelview;
	}
	
	
	
	
	//POST for Onhold
	@RequestMapping(value="/arrivalform",params="onhold", method=RequestMethod.POST)
	public ModelAndView onholdArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,@RequestParam("flight_no") String flight_no,@RequestParam(value="visa_id",required=false) Long visa_id,BindingResult result,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
		PassportInfo passinfo = arrivalservice.getpassportDetails(passport.getPassport_num());
		Long passportId;
		if(passinfo != null){
			passportId = passinfo.getId();
		}else{
			passportId = arrivalservice.SavePassportInfo(passport);
		}
		PassengerInfo passenger = new PassengerInfo();
		
		passenger.setPassport_id(passportId);
		passenger.setFlight_num(flight_no);
		passenger.setVisa_id(visa_id);
		passenger.setStatus("onhold");
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		arrivalservice.SavePassengerInfo(passenger);
		
		ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
		modelview.addObject("user", user);
		modelview.addObject("passportinfo", passport);
		return modelview;
	}
	
	//POST for Rejected
	@RequestMapping(value="/arrivalform",params="rejected", method=RequestMethod.POST)
	public ModelAndView rejectedArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,@RequestParam("flight_no") String flight_no,@RequestParam(value="visa_id",required=false) Long visa_id,BindingResult result,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		if(result.hasErrors()){
		}
		PassportInfo passinfo = arrivalservice.getpassportDetails(passport.getPassport_num());
		Long passportId;
		if(passinfo != null){
			passportId = passinfo.getId();
		}else{
			passportId = arrivalservice.SavePassportInfo(passport);
		}
		PassengerInfo passenger = new PassengerInfo();
		
		passenger.setPassport_id(passportId);
		passenger.setFlight_num(flight_no);
		passenger.setVisa_id(visa_id);
		passenger.setStatus("rejected");
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		Long id = arrivalservice.SavePassengerInfo(passenger);
		
		ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
		modelview.addObject("passportinfo", passport);
		modelview.addObject("id", id);
		//System.out.println("Executed Checkout Controller");
		modelview.addObject("user", user);
		logger.info("********************************* On arrival Rejected By:::"+user.getName()+"************************************");
		return modelview;
	}
	
	//For Cancel
	@RequestMapping(value="/arrivalform",params="cancel", method=RequestMethod.POST)
	public ModelAndView cancelArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,@RequestParam("flight_no") String flight_no,BindingResult result,HttpServletRequest request){
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
		modelview.addObject("user", user);
		return modelview;
		
	}
	
	/*
	@RequestMapping(value="/list", method=RequestMethod.GET)
	public ModelAndView listArrivals(){
		ModelAndView modelview = new ModelAndView("arrival/listarrivals");
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		System.out.println("Renewals is :"+arrivals.toString());
		modelview.addObject("arrivals", arrivals);
		return modelview;
	}
	*/
	
	
	@RequestMapping(value="/list", method=RequestMethod.GET)
	public ModelAndView listArrivals(@RequestParam(value="Status",required=false) String Status, HttpServletRequest request){
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("arrival/listarrivals");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivals);
			modelview.addObject("role", role);
			modelview.addObject("searchList", searchList);
			return modelview;
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("arrival/listarrivals");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivalstatus);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("arrival/listarrivals");
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		System.out.println("Renewals is :"+arrivals.toString());
		Collections.reverse(arrivals);
		modelview.addObject("user", user);
		modelview.addObject("arrivals", arrivals);
		modelview.addObject("role", role);
		return modelview;
		}
	}
	
	
	
	
	@RequestMapping(value="/arrivalapplication", method=RequestMethod.GET)
	public ModelAndView application_form(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		ModelAndView modelview = new ModelAndView("arrival/applicationform");
		modelview.addObject("user", user);
		logger.info("******************************** Arrival application Get By:::"+user.getName()+"****************************************");
		return modelview;
	}
	
	@RequestMapping(value="/arrivalapplication/preview",method=RequestMethod.POST)
	public ModelAndView processPreviewApplication(@ModelAttribute("applicantinfo") @Valid ApplicantInfo applicant, BindingResult result,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
		ModelAndView modelview = new ModelAndView("arrival/applicationformpreview");
		modelview.addObject("applicantinfo", applicant);
		modelview.addObject("user", user);
		return modelview;
	}
	
	@RequestMapping(value="/api/getapplicant", method=RequestMethod.GET)
	public @ResponseBody ApplicantInfo getApplicant(){
		ApplicantInfo app = visaapplicationservice.getapplicant((long) 1);
		return app;
	}
	
	@RequestMapping(value="/api/arrivalapplication/submit/{id}",method=RequestMethod.POST)
	public @ResponseBody ApplicantInfo submitArrivalApplicationApi(@PathVariable Long id , @RequestBody ApplicantInfo applicant,HttpServletRequest request){
		
		System.out.println("INSIDE ONARRIVAL API POST");
		System.out.println("COUNTRY CODE"+applicant.getPassport_info().getNationality());
		CountryInfo country=new CountryInfo();
		if(null !=applicant.getPassport_info().getNationality()){
		System.out.println("inside code not null");
		country=adminservice.getCountryNamebyCode(applicant.getPassport_info().getNationality());
		System.out.println("country name:"+country.getCountry());
		}
		//Long user_id = (Long) request.getSession().getAttribute("USERID");
		//Users user = authenticationService.getuser(user_id);
		System.out.println("Surname is :"+applicant.getPassport_info().getSur_name());
		System.out.println("middle Name is :"+applicant.getPassport_info().getMiddle_name());
		System.out.println("Id is :"+id);
		System.out.println("applicant name is"+applicant.getEmail());
		PassengerInfo passenger = arrivalservice.getPassenger(id);
		Date date = new Date();
		//Long user_id = (Long) request.getSession().getAttribute("USERID");
		//Users user = authenticationService.getuser(user_id);
		Date issueDate = DateUtils.truncate(applicant.getVisainfo().getIssued_date(), Calendar.DATE);
		applicant.getVisainfo().setIssued_date(issueDate);
		System.out.println("****************Issued date::::"+applicant.getVisainfo().getIssued_date());
		applicant.setArrival_date(applicant.getVisainfo().getIssued_date());
		applicant.setDeparture_date(applicant.getVisainfo().getExpiry_date());
		applicant.setStatus("issued");
		//applicant.setOfficer_name("clerk");
		applicant.getVisainfo().setRequest_date(date);
		applicant.getVisainfo().setApply_type(2);
		applicant.getVisainfo().setIsEntered(1);

		System.out.println("before setting"+country.getCountry());
		String countryname=country.getCountry();
		//applicant.getPassport_info().setCountry_name(countryname);
		
		String visa_type = applicant.getVisainfo().getVisa_type();
		System.out.println("visa type:"+visa_type);
		String classification = applicant.getVisainfo().getClassification();
		System.out.println("Classification is :"+classification);
		//String visa_type_name = visaapplicationservice.visaTypeName(visa_type);
		DateFormat dateFormat = new SimpleDateFormat("yy");
		
		/*System.out.println(dateFormat.format(date));
		Long last_visanumber = arrivalservice.getLastVisaNumber();
		Long visa_num = last_visanumber+1;
		TemplatesInfo tmInfo = visaapplicationservice.getTemplatebyName("visa_number_format");
		String visa_format = tmInfo.getTemplate();
		String visaNumber = visa_format+"/"+dateFormat.format(date)+"/"+visa_type+"/"+visa_num;
		//String visaNumber = "NR/"+dateFormat.format(date)+"/"+visa_type+visa_num;
		applicant.getVisainfo().setVisa_number(visaNumber);*/
		DateFormat dateFormat1 = new SimpleDateFormat("yy");
		Date date1 = new Date();
		System.out.println("YEAR ONLY"+dateFormat.format(date1));
		VisaTypeInfo vt = visaapplicationservice.getvisatypebyId(applicant.getVisainfo().getCategory());
		String visa_format = vt.getVisa_number_format();
	    Long countofvisa=visaapplicationservice.getCountofIssuedVisa(applicant.getVisainfo().getVisa_type(), applicant.getVisainfo().getClassification());
		System.out.println("COUNT OF VISA"+countofvisa);
		String counts=String.format("%04d",countofvisa+1);
		System.out.println("APPENDING COUNT IS"+counts);
		String visaNumber = visa_format+"-"+dateFormat.format(date)+"-"+counts;
		System.out.println("visa number"+visaNumber);
		applicant.getVisainfo().setVisa_number(visaNumber);
		
		/*//DURATION
				Long other=applicant.getVisainfo().getDuration();
				if(other!=null)
				{
					
				
				if(other==0)
				{
					Long dur_type=applicant.getVisainfo().getDuration_type();
					Long dur_mon=applicant.getVisainfo().getMonths();
					if(dur_type==0)
					{
					Long year= dur_mon*12;
					applicant.getVisainfo().setDuration(year);
					}
					if(dur_type==1)
					{
						applicant.getVisainfo().setDuration(dur_mon);
					}
				}
				}*/
		Long app_id = visaapplicationservice.saveVisaApplication(applicant);
		int status = visaapplicationservice.updateSequences(applicant.getVisainfo().getVisa_type(), applicant.getVisainfo().getClassification(), "issuance_seq");
		passenger.setStatus("approved");
		passenger.setVisa_id(applicant.getVisainfo().getId());
		//passenger.setChecking_officer("clerk");
		arrivalservice.updatePassenger(passenger);
		ApplicantInfo app = visaapplicationservice.getapplicant(app_id);
		app.getPassport_info().setCountry_name(countryname);
		Long updated=visaapplicationservice.updateApplicant(app);
		System.out.println("country name after saving"+app.getPassport_info().getCountry_name());
		return app;
	}
	
	@RequestMapping(value="/api/get/{id}",method=RequestMethod.GET)
	public @ResponseBody ApplicantInfo getApplicant(@PathVariable Long id){
		System.out.println("Path variable Id is :"+id);
		ApplicantInfo info = visaapplicationservice.getapplicant(id);
		return info;
	}
	
	@RequestMapping(value="/arrivalapplication/submit/{id}", method=RequestMethod.POST)
	public ModelAndView submitArrivalApplication(@PathVariable Long id , @ModelAttribute("applicantinfo") @Valid ApplicantInfo applicant, BindingResult result,HttpServletRequest request){
		
		if(result.hasErrors()){
			System.out.println(result.toString());
			System.out.println("Has Errors");
		}
		PassengerInfo passenger = arrivalservice.getPassenger(id);
		Date date = new Date();
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		applicant.setArrival_date(applicant.getVisainfo().getIssued_date());
		applicant.setDeparture_date(applicant.getVisainfo().getExpiry_date());
		applicant.setStatus("issued");
		applicant.setOfficer_name(user.getName());
		applicant.getVisainfo().setRequest_date(date);
		applicant.getVisainfo().setApply_type(2);
		String visa_type = applicant.getVisainfo().getVisa_type();
		System.out.println("visa type:"+visa_type);
		//String visa_type_name = visaapplicationservice.visaTypeName(visa_type);
		DateFormat dateFormat = new SimpleDateFormat("MMM");
		Long last_visanumber = arrivalservice.getLastVisaNumber();
		Long visa_num = last_visanumber+1;
		System.out.println(dateFormat.format(date));
		TemplatesInfo tmInfo = visaapplicationservice.getTemplatebyName("visa_number_format");
		String visa_format = tmInfo.getTemplate();
		String visaNumber = visa_format+"/"+dateFormat.format(date)+"/"+visa_type+"/"+visa_num;
		//String visaNumber = "NR/"+dateFormat.format(date)+"/"+visa_type+visa_num;
		applicant.getVisainfo().setVisa_number(visaNumber);
		
/*		Long app_id = visaapplicationservice.updateApplicant(applicant);
*/		
		
		
		//DURATION
				Long other=applicant.getVisainfo().getDuration();
				if(other!=null)
				{
					
				
				if(other==0)
				{
					Long dur_type=applicant.getVisainfo().getDuration_type();
					Long dur_mon=applicant.getVisainfo().getMonths();
					if(dur_type==0)
					{
					Long year= dur_mon*12;
					applicant.getVisainfo().setDuration(year);
					}
					if(dur_type==1)
					{
						applicant.getVisainfo().setDuration(dur_mon);
					}
				}
				}
		
		
		
		
		
		
		Long app_id = visaapplicationservice.saveVisaApplication(applicant);

	
		System.out.println("Passenger Info is :"+passenger.getId());
		passenger.setStatus("approved");
		passenger.setVisa_id(applicant.getVisainfo().getId());
		passenger.setChecking_officer(user.getName());
		arrivalservice.updatePassenger(passenger);
		logger.info("******************************Arrival Application Submitted by:::"+user.getName()+"******************************");
		return new ModelAndView("redirect:/arrival/arrivalapplication/viewIssue/"+app_id);
	}
	@RequestMapping(value="/arrivalapplication/viewIssue/{id}", method=RequestMethod.GET)
	public ModelAndView viewIssuedVisa(@PathVariable Long id,@RequestParam String visa_no,HttpServletRequest request){
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
	
		ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
		String visa_type = applicant.getVisainfo().getVisa_type();
		System.out.println("visa type:"+visa_type);
		//String visa_type_name = visaapplicationservice.visaTypeName(visa_type);
		DateFormat dateFormat = new SimpleDateFormat("MMM");
		Date date = new Date();
		System.out.println(dateFormat.format(date));
		
		TemplatesInfo tmInfo = visaapplicationservice.getTemplatebyName("visa_number_format");
		String visa_format = tmInfo.getTemplate();
		String visaNumber = visa_format+"/"+dateFormat.format(date)+"/"+visa_type+"/"+applicant.getId();
		//String visaNumber = "NR/"+dateFormat.format(date)+"/"+visa_type+"/"+applicant.getId();
		applicant.getVisainfo().setVisa_number(visaNumber);
		visaapplicationservice.updateApplicant(applicant);
		ApplicantInfo applicant_info = visaapplicationservice.getapplicant(id);
		
		ApplicantInfo app = visaapplicationservice.getapplicant(id);
		TemplatesInfo template =  visaapplicationservice.getTemplatebyName("visa_letter");
		  
		String final_template = visaapplicationservice.prepareVisaLetter(template.getTemplate(), app.getPassport_info().getId(), app.getVisainfo().getId(),visa_no,"","","");
		
		ModelAndView mv = new ModelAndView("arrival/issuevisa");
		mv.addObject("visa_template", final_template);
		mv.addObject("username", user.getName());
		mv.addObject("applicantinfo", applicant_info);
		mv.addObject("user", user);
		return mv;
		
	}
	@RequestMapping(value="/isvisarequired", method=RequestMethod.POST)
	public @ResponseBody boolean isVisaRequired(@RequestParam String passport_num,@RequestParam String nationality){
		System.out.println("Passport Number : "+passport_num);
		System.out.println("Nationality is :"+nationality);
		boolean found = arrivalservice.visa_required(nationality);
		return found;
		
	}
	
	//@api
	@RequestMapping(value="/api/isvisarequired", method=RequestMethod.POST)
	public @ResponseBody boolean isVisaRequiredApi(@RequestBody JsonApi jsonapi){
		System.out.println("Passport Number : "+jsonapi.getPassport_num());
		System.out.println("Nationality is :"+jsonapi.getNationality());
		boolean found = arrivalservice.visa_required(jsonapi.getNationality());
		return found;
		
	}
	
	//@api
	@RequestMapping(value="/api/getvisadetails", method=RequestMethod.POST)
	public @ResponseBody List<Map<String, Object>> getVisaDetailsApi(@RequestBody JsonApi jsonApi){
		System.out.println("Passport Number :"+jsonApi.getPassport_num());
		System.out.println("Nationality is :"+jsonApi.getNationality());
		return arrivalservice.getVisaDetails(jsonApi.getPassport_num(), jsonApi.getNationality());
		
	}
	
	
	@RequestMapping(value="/getvisadetails", method=RequestMethod.POST)
	public @ResponseBody List<Map<String, Object>> getVisaDetails(@RequestParam String passport_num,@RequestParam String nationality){
		System.out.println("Passport Number :"+passport_num);
		System.out.println("Nationality is :"+nationality);
		return arrivalservice.getVisaDetails(passport_num, nationality);

		
	}
	
	//@api
	@RequestMapping(value="/api/isblacklisted", method=RequestMethod.POST)
	public @ResponseBody boolean isBlacklistedAPi(@RequestBody JsonApi jsonapi){
		System.out.println("Passport Number :"+jsonapi.getNationality());
		System.out.println("Nationality is :"+jsonapi.getPassport_num());
		boolean blackListed = arrivalservice.isBlacklisted(jsonapi.getPassport_num());
		return blackListed;
	}
	
	@RequestMapping(value="/api/isdeported", method=RequestMethod.POST)
	public @ResponseBody boolean isDeported(@RequestBody JsonApi jsonapi){
		System.out.println("Passport Number is :"+jsonapi.getPassport_num());
		System.out.println("Nationality is :"+jsonapi.getNationality());
		boolean isDeported = arrivalservice.isDeported(jsonapi.getPassport_num(), jsonapi.getNationality());
		return isDeported;
	}
	
	@RequestMapping(value="/api/isbanned", method=RequestMethod.POST)
	public @ResponseBody boolean isBanned(@RequestBody JsonApi jsonapi){
		System.out.println("Passport Number is :"+jsonapi.getPassport_num());
		System.out.println("Nationality is :"+jsonapi.getNationality());
		boolean isBanned = arrivalservice.isTravelban(jsonapi.getPassport_num(), jsonapi.getNationality());
		return isBanned;
	}
	
	
	@RequestMapping(value="/isblacklisted", method=RequestMethod.POST)
	public @ResponseBody boolean isBlacklisted(@RequestParam String passport_num,@RequestParam String nationality){
		System.out.println("Passport Number :"+passport_num);
		System.out.println("Nationality is :"+nationality);
		
		boolean blackListed = arrivalservice.isBlacklisted(passport_num);
		
		return blackListed;
		
	}
	
	@RequestMapping(value="/eligibleforOnarrival", method=RequestMethod.POST)
	public @ResponseBody boolean eligibleforOnarrival(@RequestParam String passport_num , @RequestParam String nationality){
		System.out.println("Passport Number :"+passport_num);
		System.out.println("Nationality is :"+nationality);
		
		boolean isEligible = arrivalservice.eligibleOnArrival(passport_num, nationality);
		System.out.println("Is Country is Eligible for OnArrival:"+isEligible);
		
		return isEligible;
		
	}
	
	//@api
	@RequestMapping(value="/api/eligibleforOnarrival", method=RequestMethod.POST)
	public @ResponseBody boolean eligibleforOnarrivalApi(@RequestBody JsonApi jsonapi){
		System.out.println("Passport Number :"+jsonapi.getPassport_num());
		System.out.println("Nationality is :"+jsonapi.getNationality());
		
		boolean isEligible = arrivalservice.eligibleOnArrival(jsonapi.getPassport_num(), jsonapi.getNationality());
		System.out.println("Is Country is Eligible for OnArrival:"+isEligible);
		
		return isEligible;
		
	}
	@RequestMapping(value="/api/getwrapper", method=RequestMethod.GET)
	public @ResponseBody WrapperObjects getwrappermodels(){
		PassportInfo passport = new PassportInfo();
		PassengerInfo passenger = new PassengerInfo();
		passport = arrivalservice.getpassportDetails("k7113636");
		passenger.setChecking_officer("Clerk");
		passenger.setFlight_num("UTRSJSK");
		passenger.setHoldType(1);
		passenger.setStatus("sttatus");
		passenger.setIr_image("poda.png");
		passenger.setUv_image("sanju.png");
		passenger.setVisible_image("bithiyil.png");
		WrapperObjects wo = new WrapperObjects();
		wo.setPassenger(passenger);
		wo.setPassport(passport);
		return wo;
	}
	
	@RequestMapping(value="/api/savepassengers", method=RequestMethod.POST)
	public @ResponseBody Long saveOverRidePassenger(@RequestBody WrapperObjects wrapperobject){
		System.out.println("Inside Over Ride Passengers");
		System.out.println(wrapperobject.getPassport().getDob());
		System.out.println("IR Image value:"+wrapperobject.getPassenger().getIr_image());
		System.out.println("VISIBLE Image value:"+wrapperobject.getPassenger().getVisible_image());
		System.out.println("UV Image value:"+wrapperobject.getPassenger().getUv_image());
		System.out.println("flight value:"+wrapperobject.getPassenger().getFlight_num());
		PassportInfo passinfo =  arrivalservice.getpassportDetails(wrapperobject.getPassport().getPassport_num());
		Long passportId;
		Long visaid;
		String status="";
		String createDate="";
		int type;
		if(passinfo != null){
			System.out.println(" Passport Info is Not Null");
			System.out.println("passport is :"+passinfo.getId());
			passportId = passinfo.getId();
		}else{
			System.out.println("Passport Info is Null");
			CountryInfo conty =arrivalservice.getCountyByCode(wrapperobject.getPassport().getNationality());
			if (conty != null)
			wrapperobject.getPassport().setCountry_name(conty.getCountry());
			passportId = arrivalservice.SavePassportInfo(wrapperobject.getPassport());
		}
		PassengerInfo passenger = wrapperobject.getPassenger();
	//	passenger.setVisible_image();
		passenger.setPassport_id(passportId);
		inOut inout= new inOut();
		System.out.println("status"+wrapperobject.getPassenger().getStatus());
		System.out.println("type"+wrapperobject.getPassenger().getType());
		status=wrapperobject.getPassenger().getStatus();
		type=wrapperobject.getPassenger().getType();
		createDate=wrapperobject.getPassenger().getCreated_date();
		//visaid=wrapperobject.getPassenger().getVisa_id();
		//System.out.println("outgoing visaid:"+visaid);
		/*VisaInfo visaInfo =  arrivalservice.getVisaByID(passenger.getVisa_id());
        System.out.println("visa details:"+visaInfo.getId());
        System.out.println("visa type:"+visaInfo.getVisa_type());
        System.out.println("visa category:"+visaInfo.getCategory());
        */
        
       
        
		if(status.equals("approved") && type==0){
            System.out.println("inside in");
            inout.setPassport_id(passportId);
            inout.setIn_passen(1);
            inout.setIn_date(new Date());
            inout.setVisa_id(wrapperobject.getPassenger().getVisa_id());
            Long id=arrivalservice.SaveinOutPassengers(inout);
            
            System.out.println("Visa Id is :"+wrapperobject.getPassenger().getVisa_id());
            if(wrapperobject.getPassenger().getVisa_id() != null){
            	System.out.println("Setting is entered as 1");
            	isentered(wrapperobject.getPassenger().getVisa_id());
        	}

        }
        if(status.equals("approved") && type==1){
        	//wrapperobject.getPassenger().getVisa_id()
        	if(wrapperobject.getPassenger().getVisa_id() != null){
        		setVisaExpired(wrapperobject.getPassenger().getVisa_id());
        	}
        	
        	inOut inOut2 =arrivalservice.getinOutBypassportID(passportId);
        	if(null == inOut2){
        		 inout.setPassport_id(passportId);
                 inout.setIn_passen(1);
                 inout.setIn_date(new Date());
                 inout.setOut_passen(1);
                 inout.setOut_date(new Date());
                 inout.setStatus(1);
                 Long iddd = arrivalservice.SaveinOutPassengers(inout);
        	}else{
        		
        		 System.out.println("inside out");
                 inOut2.setPassport_id(passportId);
                 inOut2.setOut_passen(1);
                 inOut2.setOut_date(new Date());
                 inOut2.setStatus(1);
                 Long idd=arrivalservice.updateinOutPassengers(inOut2);
                // Long id=arrivalservice.SaveinOutPassengers(inOut2);
        		
        	}
           
        }
      
       System.out.println("cretaed DAte"+createDate);     
		//passenger.setType(type);
        if (createDate==null) {
        	DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    		Date date = new Date();
    		passenger.setCreated_date(dateFormat.format(date));
        }else {
        	passenger.setCreated_date(createDate);
        }
     Flight_info fl=  arrivalservice.getFlightType( passenger.getFlight_num());
     if(fl!=null)
    	 passenger.setFlight_name(fl.getFlight_name());
//		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//		Date date = new Date();
//		passenger.setCreated_date(dateFormat.format(date));
		Long id = arrivalservice.SavePassengerInfo(passenger);
		
		return id;
		
	}

	@RequestMapping(value="/api/savepassengers/{status}/{type}/{flight_num}", method=RequestMethod.POST)
	public @ResponseBody Long savePassengers(@RequestBody PassportInfo passport, @PathVariable String status, @PathVariable int type, @PathVariable String flight_num){
		System.out.println("Status is :"+status);
		PassportInfo passinfo = arrivalservice.getpassportDetails(passport.getPassport_num());
		Long passportId;
		if(passinfo != null){
			System.out.println(" Passport Info is Not Null");
			System.out.println("passport is :"+passinfo.getId());
			passportId = passinfo.getId();
		}else{
			System.out.println("Passport Info is Null");
			passportId = arrivalservice.SavePassportInfo(passport);
		}
		PassengerInfo passenger = new PassengerInfo();
		
		passenger.setPassport_id(passportId);
		if(status.equals("rejected")){
			passenger.setStatus("rejected");
		}
		if(status.equals("checkout")){
			passenger.setStatus("approved");
		}
		if(status.equals("onhold")){
			passenger.setStatus("onhold");
		}
		if(status.equals("eligible")){
			passenger.setStatus("inprogress");
		}
		if(status.equals("overstayed")){
			passenger.setStatus("overstayed");
		}
		passenger.setType(type);
		passenger.setFlight_num(flight_num);
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		Long id = arrivalservice.SavePassengerInfo(passenger);
		
		return id;
	}
	
	/*//@api to save Scanned Details
	@RequestMapping(value="/api/savepassengers/{status}/{type}/{flight_num}", method=RequestMethod.POST)
	public @ResponseBody Long savePassengers(@RequestBody PassportInfo passport, @PathVariable String status, @PathVariable int type, @PathVariable String flight_num){
		System.out.println("Status is :"+status);
		
		PassportInfo passinfo = arrivalservice.getpassportDetails(passport.getPassport_num());
		Long passportId;
		if(passinfo != null){
			System.out.println(" Passport Info is Not Null");
			System.out.println("passport is :"+passinfo.getId());
			passportId = passinfo.getId();
		}else{
			System.out.println("Passport Info is Null");
			passportId = arrivalservice.SavePassportInfo(passport);
		}
		PassengerInfo passenger = new PassengerInfo();
		
		passenger.setPassport_id(passportId);
		if(status.equals("rejected")){
			passenger.setStatus("rejected");
		}
		if(status.equals("checkout")){
			passenger.setStatus("approved");
		}
		if(status.equals("onhold")){
			passenger.setStatus("onhold");
		}
		if(status.equals("eligible")){
			passenger.setStatus("inprogress");
		}
		if(status.equals("overstayed")){
			passenger.setStatus("overstayed");
		}
		passenger.setType(type);
		passenger.setFlight_num(flight_num);
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		Long id = arrivalservice.SavePassengerInfo(passenger);
		
		return id;
	}*/
	
	//Issue visa from Passenger List - OnArrival
	@RequestMapping(value="/passengerlist/issuevisa/{id}", method=RequestMethod.GET)
	public ModelAndView ListIssueVisa(@PathVariable Long id,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		List<VisaTypeInfo> visaTypes=visaapplicationservice.DistinctVisaType();
		ModelAndView mv = new ModelAndView("arrival/applicationform");
		PassengerInfo passenger = arrivalservice.getPassenger(id);
		
		if(passenger.getPassport_id() != null){
			PassportInfo passportInfo = arrivalservice.getPassportrow(passenger.getPassport_id());
			mv.addObject("passportinfo", passportInfo);
			ApplicantInfo applicant = new ApplicantInfo();
			applicant.setPassport_info(passportInfo);
			mv.addObject("applicantinfo", applicant);
			mv.addObject("id", id);
			System.out.println("Executed Eligible Controller");
			mv.addObject("visatypes", visaTypes);
			mv.addObject("user", user);
		}
	//	logger.info("**********************************************Passenger list issue visa:::"+user.getName()+"**********************************************");
		return mv;
	}
	
	@RequestMapping(value="/passengerlist/view/{id}", method=RequestMethod.GET)
	public ModelAndView viewPassenger(@PathVariable Long id,HttpServletRequest request){
		System.out.println("Id id :"+id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		ModelAndView mv = new ModelAndView("arrival/viewpassenger");
		PassengerInfo passenger = arrivalservice.getPassenger(id);
		System.out.println("PassportId is :"+passenger.getPassport_id());
		System.out.println("Passenger create date:"+passenger.getCreated_date());
		if(passenger.getPassport_id() != null){
			PassportInfo passportInfo = arrivalservice.getPassportrow(passenger.getPassport_id());
			System.out.println("Passport Id is :"+passportInfo.getId());
			mv.addObject("passportinfo", passportInfo);
		}
		if(passenger.getVisa_id() != null){
			VisaInfo visaInfo =  arrivalservice.getVisaByID(passenger.getVisa_id());
			String category=visaapplicationservice.getCategorybyName(visaInfo.getCategory());
			mv.addObject("category",category);
			mv.addObject("visa", visaInfo);
		}
		mv.addObject("user", user);
		mv.addObject("passenger", passenger);
		return mv;
		
	}
	
	@RequestMapping(value="/passengerlist/edit/{status}/{id}", method=RequestMethod.GET)
	public ModelAndView editPassenger(@PathVariable Long id, @PathVariable String status, HttpServletRequest request){
		System.out.println("Status is : "+status);
		System.out.println("Id is :"+id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		PassengerInfo passenger = arrivalservice.getPassenger(id);
		ModelAndView mv = new ModelAndView("arrival/updateoverstayed");
		if(passenger.getPassport_id() != null){
			PassportInfo passportInfo = arrivalservice.getPassportrow(passenger.getPassport_id());
			System.out.println("Passport Id is :"+passportInfo.getId());
			mv.addObject("passportinfo", passportInfo);
		}
		if(passenger.getVisa_id() != null){
			VisaInfo visaInfo =  arrivalservice.getVisaByID(passenger.getVisa_id());
			mv.addObject("visa", visaInfo);
		}
		//mv.addObject("passportinfo", passenger);
		return mv;
	}
	
	
	@RequestMapping(value="/passengerlist/edit/onhold/{id}", method=RequestMethod.GET)
	public ModelAndView editOnholdPassenger(@PathVariable Long id,HttpServletRequest request){
		System.out.println("Id id :"+id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		ModelAndView mv = new ModelAndView("arrival/editonholdpassenger");
		PassengerInfo passenger = arrivalservice.getPassenger(id);
		System.out.println("PassportId is :"+passenger.getPassport_id());
		
		if(passenger.getPassport_id() != null){
			PassportInfo passportInfo = arrivalservice.getPassportrow(passenger.getPassport_id());
			System.out.println("Passport Id is :"+passportInfo.getId());
			mv.addObject("passportinfo", passportInfo);
		}
		
		PassportInfo passportInfo = arrivalservice.getPassportrow(passenger.getPassport_id());
		List<Map<String, Object>> details = getVisaDetails(passportInfo.getPassport_num(), passportInfo.getNationality());
		//Map<String, Object> visa_details = (Map<String, Object>) getVisaDetails(passportInfo.getPassport_num(), passportInfo.getNationality());
		if(details.size() > 1){
			Map<String, Object> visa_details = details.get(0);
		
		
		if(visa_details != null){
			System.out.println("Map size is :"+visa_details.isEmpty());
			if(visa_details.size() > 0){
				System.out.println("Empty visa Detaisl");
				System.out.println("Visa "+visa_details.get("id"));
				Long visa_id =  Integer.toUnsignedLong((int) visa_details.get("id"));
				passenger.setVisa_id(visa_id);
				arrivalservice.updatePassenger(passenger);
				System.out.println("Non Empty visa Detaisl");
				
			}
			
		}
		}
		
		PassengerInfo passenger1 = arrivalservice.getPassenger(id);
		if(passenger1.getVisa_id() != null){
			VisaInfo visaInfo =  arrivalservice.getVisaByID(passenger.getVisa_id());
			mv.addObject("visa", visaInfo);
		}
		mv.addObject("user", user);
		mv.addObject("passenger", passenger);
		mv.addObject("id", id);
		logger.info("********************************** On arrival edit  get by :::"+user.getName()+"Status:::"+passenger.getStatus()+"******************************************************");
		return mv;
		
	}
	
	@RequestMapping(value="/passengerlist/edit/onhold/{id}", method=RequestMethod.POST)
	public ModelAndView processeditOnholdPassenger(@PathVariable Long id,@RequestParam("status") String status, 
			@RequestParam("reason") String Reason, @RequestParam(value="file", required=false) MultipartFile file, HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		PassengerInfo pass = arrivalservice.getPassenger(id);
		if (null !=file) {
			String originalFilename = file.getOriginalFilename();
			String modifiedFilename = "docu"+originalFilename;
//		    File destinationFile = new File(servletContext.getRealPath("/resources/images")+  File.separator + modifiedFilename);
		    File destinationFile = new File(MediaPath.UploadPath+  File.separator + modifiedFilename);
		    try {
				file.transferTo(destinationFile);
				pass.setDocumentupload(modifiedFilename);
			} catch (IllegalStateException | IOException e) {
				System.out.println("socius"+e);
				e.printStackTrace();
			}
		} else {
			//return "You failed to upload because the file was empty.";
			System.out.println("You failed to upload because the file was empty");
		}
		inOut inout = new inOut();
		
	    if(status.equals("approved") && pass.getType()==0){
            System.out.println("inside in");
            inout.setPassport_id(pass.getPassport_id());
            inout.setIn_passen(1);
            inout.setIn_date(new Date());
            Long id1=arrivalservice.SaveinOutPassengers(inout);

        }
        if(status.equals("approved") && pass.getType()==1){
        	inOut inOut2 =arrivalservice.getinOutBypassportID(pass.getPassport_id());
        	if(null == inOut2){
        		 inout.setPassport_id(pass.getPassport_id());
                 inout.setIn_passen(1);
                 inout.setIn_date(new Date());
                 inout.setOut_passen(1);
                 inout.setOut_date(new Date());
                 inout.setStatus(1);
        	}else{
        		
        		 System.out.println("inside out");
                 inOut2.setPassport_id(pass.getPassport_id());
                 inOut2.setOut_passen(1);
                 inOut2.setOut_date(new Date());
                 inOut2.setStatus(1);
                 Long idd=arrivalservice.updateinOutPassengers(inOut2);
                //Long id=arrivalservice.SaveinOutPassengers(inOut2);
        	}
           
        }
	
		pass.setReason(Reason);
		pass.setStatus(status);
		arrivalservice.updatePassenger(pass);
		logger.info("****************************** On arrival edit  submitted by:::"+user.getName()+"Status:::"+pass.getStatus()+"*******************************");
		return new ModelAndView("redirect:/arrival/list");
		
	}
	
	
	
	
	
	
	@RequestMapping(value="/restsample", method=RequestMethod.GET)
	public @ResponseBody PassportInfo getPassportDetails(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		PassportInfo passport = new PassportInfo();
		passport.setPassport_num("0123467");
		passport.setSur_name("J V");
		passport.setFirst_name("John");
		passport.setMiddle_name("Bush");
		passport.setNationality("India");
		//return passport;
		ModelAndView modelview = new ModelAndView("arrival/arrival_form");
		modelview.addObject("passportinfo",passport);
		modelview.addObject("user", user);
		//return modelview;
		return passport;
		
	}
	



	@RequestMapping(value="/onarrival/update", method=RequestMethod.POST)
	public @ResponseBody Long postOnarrivalDetails(@RequestBody ScanInfo scan) throws ParseException{
		System.out.println("Inside Post Arrival");
		System.out.println("Passport Number is"+ scan.getPassport_num());
		System.out.println("Image file is :"+scan.getVisible_image());
		//SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		//Date date = formatter.parse(scan.getDob());
		/*-77356800 scan.getArrival_dob()*/
		
		/*String unixSeconds = "-77356800";
		Date date = new Date(Long.valueOf(unixSeconds)*1000L); // *1000 is to convert seconds to milliseconds
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // the format of your date
		//sdf.setTimeZone(TimeZone.getTimeZone("GMT-4")); // give a timezone reference for formating (see comment at the bottom
		String formattedDate = sdf.format(date);
		System.out.println(formattedDate);
		Date date1 = sdf.parse(formattedDate);*/
		scan.setDob(scan.getArrival_dob());
		Long id = arrivalservice.saveScanInfo(scan);
		return id;
		
	}
	
	@RequestMapping(value="/restsample/post", method=RequestMethod.POST)
	public @ResponseBody  Long postPassportDetails(@RequestBody ScanInfo scan){
		/*ModelAndView mv = new ModelAndView("redirect:/arrival/list");
		return mv;*/
		//String webappRoot = servletContext.getRealPath("/resources/images/");
		
		String uploadpath=MediaPath.UploadPath;
		System.out.println("Enetered in Post Controller");
		System.out.println("Passport Number is"+ scan.getPassport_num());
		//return pass;
		System.out.println("Image file is :"+scan.getVisible_image());
		HashMap<String, String> map = new  HashMap<String, String>();
		map.put("visible", scan.getVisible_image());
		map.put("uv", scan.getUv_image());
		map.put("ir", scan.getIr_image());
		
		
		for(Entry<String, String> entry : map.entrySet()) {
		    String key = entry.getKey();
		    String value = entry.getValue();
		    if( value  != null){
		    	
		    	byte[] imageBytes = javax.xml.bind.DatatypeConverter.parseBase64Binary(value.split(",")[1]);
			    try {
					BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(imageBytes));
					File imageFile = new File(uploadpath+scan.getPassport_num()+key+"_image.png");
					System.out.println("Image File is :"+imageFile.toString());

					ImageIO.write(bufferedImage, "png", imageFile);
					if(key == "visible")
						scan.setVisible_image(scan.getPassport_num()+key+"_image.png");
					if(key == "uv")
						scan.setUv_image(scan.getPassport_num()+key+"_image.png");
					if(key == "ir")
						scan.setIr_image(scan.getPassport_num()+key+"_image.png");
		    	
		    
		    
		    
				
			} catch (IOException e) {
				e.printStackTrace();
			}
		    }

		}
		/*
		String base64Image = scan.getVisible_image().split(",")[1];
		String UVImage = scan.getUv_image().split(",")[1];
		String IRImage = scan.getIr_image().split(",")[1];
		
		// Convert the image code to bytes.
		byte[] imageBytes = javax.xml.bind.DatatypeConverter.parseBase64Binary(base64Image);
		byte[] UVBytes = javax.xml.bind.DatatypeConverter.parseBase64Binary(UVImage);
		byte[] IRBytes = javax.xml.bind.DatatypeConverter.parseBase64Binary(IRImage);
		
		

		try {
			BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(imageBytes));
			File imageFile = new File(webappRoot+scan.getPassport_num()+key+"_image.png");
			System.out.println("Image File is :"+imageFile.toString());

			ImageIO.write(bufferedImage, "png", imageFile);
			scan.setVisible_image(scan.getPassport_num()+"_image.png");
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		*/
		Long id = arrivalservice.saveScanInfo(scan);
		return id;
	}
	
	
	@RequestMapping(value="/checkdb", method=RequestMethod.POST)
	public @ResponseBody boolean checkDbChange(){
		/*System.out.println("Passport Number :"+passport_num);
		System.out.println("Nationality is :"+nationality);
		
		boolean blackListed = arrivalservice.isBlacklisted(passport_num);*/
		boolean available = arrivalservice.pollDB();
		
		
		return available;
		
	}
	
	
	//@api Category List
	@RequestMapping(value="/api/getvisatypes", method=RequestMethod.GET)
	public @ResponseBody List<VisaTypeInfo> getAllVisaTypes(){
		
		List<VisaTypeInfo> visaTypes=visaapplicationservice.DistinctVisaType();
		return visaTypes;
		
	}
	
	
	@RequestMapping(value="/api/getcategory", method=RequestMethod.POST)
	public @ResponseBody List<VisaTypeInfo> getCategorybyType(@RequestBody Map<String, String> requestData){
		 System.out.println("Search Value is "+requestData.get("visa_type"));
		 System.out.println("Classification is :"+requestData.get("classification"));
		  //List<VisaTypeInfo> type_list  = visaapplicationservice.getVisaType(requestData.get("visa_type"));
		 List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(requestData.get("visa_type"), requestData.get("classification"));
		  return type_list;
	}
	
	
	
	
	@RequestMapping(value="/incoming_list_report", method=RequestMethod.GET)
	public ModelAndView incominglistArrivals(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
		
		System.out.println("INSIDE CONTROLLER of REport");
		
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		
		System.out.println("flight no"+param3);
		
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/incoming_report");
		//	List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			
			
				System.out.println("inside param not null");
				
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2,param3);
			
			Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 model.addAttribute("message", "No Records Found!");
				 modelview.addObject("user",user);
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			 modelview.addObject("user",user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
			
			
				
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/incoming_report");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("arrivals", arrivalstatus);
			model.addAttribute("user", user);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/incoming_report");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2,param3);
		
		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		
		Collections.reverse(arrivals);

		modelview.addObject("arrivals", arrivals);
		return modelview;
		
		}
	}
	
	
	
	
	@RequestMapping(value="/incoming_list_report_without_flightno", method=RequestMethod.GET)
	public ModelAndView incominglistArrivals2(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
		
		System.out.println("INSIDE CONTROLLER of REport without flight");
		
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		
		System.out.println("flight no"+param3);
		
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/incoming_report");
		//	List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			
			
				System.out.println("inside param not null");
				
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2);
			
			Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 modelview.addObject("user",user);
				 model.addAttribute("message", "No Records Found!");
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			 modelview.addObject("user",user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
			
			
				
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/incoming_report");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("arrivals", arrivalstatus);
			 modelview.addObject("user",user);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/incoming_report");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2);
		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 model.addAttribute("message", "No Records Found!");
			 modelview.addObject("user",user);
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		
		Collections.reverse(arrivals);
		 modelview.addObject("user",user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		
		}
	}
	
	
//only flight no
	
	
	
	@RequestMapping(value="/incoming_list_report_byflight", method=RequestMethod.GET)
	public ModelAndView incominglistArrivals3(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3,HttpServletRequest request,RedirectAttributes attributes){
		
		System.out.println("INSIDE CONTROLLER of REport only flight");
		
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		
		System.out.println("flight no"+param3);
		
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/incoming_report");
		//	List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			
			
				System.out.println("inside param not null");
				
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);
			
			Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 model.addAttribute("message", "No Records Found!");
				 modelview.addObject("user",user);
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			System.out.println("FLIGHT ONLY LIST is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			 modelview.addObject("user",user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
			
			
				
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/incoming_report");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("arrivals", arrivalstatus);
			 modelview.addObject("user",user);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/incoming_report");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);
		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 model.addAttribute("message", "No Records Found!");
			 modelview.addObject("user",user);
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		
		Collections.reverse(arrivals);
		 modelview.addObject("user",user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		
		}
	}
	
	
	
	
	
	
	
	//out going with flight no:
	@RequestMapping(value="/outgoing_list_report", method=RequestMethod.GET)
	public ModelAndView outgoinglistArrivals(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value="param3",required=false) String param3, Integer maxResults,HttpServletRequest request,RedirectAttributes attributes){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/outgoing_report");
			//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2,param3);

	Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 model.addAttribute("message", "No Records Found!");
				 modelview.addObject("user",user);
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/outgoing_report");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivalstatus);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/outgoing_report");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2,param3);

		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 modelview.addObject("user",user);
			 model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		Collections.reverse(arrivals);
		modelview.addObject("user", user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		}
	}
	
	// outgoing without out flight no
	@RequestMapping(value="/outgoing_list_report_without_flightno", method=RequestMethod.GET)
	public ModelAndView outgoinglistArrivals2(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value="param3",required=false) String param3, Integer maxResults,HttpServletRequest request,RedirectAttributes attributes){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/outgoing_report");
			//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2);

	Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 model.addAttribute("message", "No Records Found!");
				 modelview.addObject("user",user);
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/outgoing_report");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivalstatus);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/outgoing_report");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2);

		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 modelview.addObject("user",user);
			 model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		Collections.reverse(arrivals);
		modelview.addObject("user", user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		}
	}
	
	
	//out going with only flight no
	
	@RequestMapping(value="/outgoing_list_report_byflight", method=RequestMethod.GET)
	public ModelAndView outgoinglistArrivals3(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value="param3",required=false) String param3, Integer maxResults,HttpServletRequest request,RedirectAttributes attributes){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		System.out.println("INSIDE OUT GOING ONLY FLIGHT NO");
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/outgoing_report");
			//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);

			
		  
				
			
	Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 model.addAttribute("message", "No Records Found!");
				 modelview.addObject("user",user);
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/outgoing_report");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivalstatus);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/outgoing_report");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);

		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 modelview.addObject("user",user);
			 model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		Collections.reverse(arrivals);
		modelview.addObject("user", user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		}
	}
	
	
	
	
	
    //on hold with flight no
	@RequestMapping(value="/onhold_report", method=RequestMethod.GET)
	public ModelAndView blacklisted_report(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3, Integer maxResults,HttpServletRequest request,RedirectAttributes attributes){
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/onhold_list");
			//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2,param3);

	Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 modelview.addObject("user",user);
				 model.addAttribute("message", "No Records Found!");
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/onhold_list");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivalstatus);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/onhold_list");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2,param3);

		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 modelview.addObject("user",user);
			 model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		Collections.reverse(arrivals);
		modelview.addObject("user", user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		}
	}
	
	
	//onhold without flight no
	@RequestMapping(value="/onhold_report_without_flightno", method=RequestMethod.GET)
	public ModelAndView blacklisted_report2(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3, Integer maxResults,HttpServletRequest request,RedirectAttributes attributes){
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/onhold_list");
			//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2);

	Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 modelview.addObject("user",user);
				 model.addAttribute("message", "No Records Found!");
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/onhold_list");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivalstatus);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/onhold_list");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydate( param1, param2);

		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 modelview.addObject("user",user);
			 model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		Collections.reverse(arrivals);
		modelview.addObject("user", user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		}
	}
	
	
	//ON-HOLD WITH ONLY FLIGHT
	@RequestMapping(value="/onhold_report_byflight", method=RequestMethod.GET)
	public ModelAndView blacklisted_report3(@RequestParam(value="Status",required=false) String Status,Model model, Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2,@RequestParam(value= "param3",required=false) String param3, Integer maxResults,HttpServletRequest request,RedirectAttributes attributes){
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		String status1=Status;
		System.out.println("Arrival status:"+Status);
		if(status1==null)
		{
			System.out.println("inside frst if");
			ModelAndView modelview = new ModelAndView("report/onhold_list");
			//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);

	Long c=(long) arrivals.size();
			
			if(c==0)
			{
				System.out.println("inside zero");
				 modelview.addObject("user",user);
				 model.addAttribute("message", "No Records Found!");
				//attributes.addFlashAttribute("message","No Records Found.");
				
			}
			
			
			
			System.out.println("Renewals is :"+arrivals.toString());
			
			Collections.reverse(arrivals);
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivals);
			return modelview;
		}
		else if(!status1.trim().equals(null))
		{
			System.out.println("inside else if ");
			List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
			List<ArrivalHelper> arrivalstatus=arrivalservice.getbyStatus(arrivals,Status);
			ModelAndView modelview = new ModelAndView("report/onhold_list");
			Collections.reverse(arrivalstatus);	
			modelview.addObject("user", user);
			modelview.addObject("arrivals", arrivalstatus);
			return modelview;
		}
		else
		{
			System.out.println("inside else");
		ModelAndView modelview = new ModelAndView("report/onhold_list");
		//List<ArrivalHelper> arrivals = arrivalservice.getAllArrivals();
		
		List<ArrivalHelper> arrivals = arrivalservice.getAllArrivalsbydateFlight(param3);

		Long c=(long) arrivals.size();
		
		if(c==0)
		{
			System.out.println("inside zero");
			 modelview.addObject("user",user);
			 model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
			
		}
		
		
		System.out.println("Renewals is :"+arrivals.toString());
		Collections.reverse(arrivals);
		modelview.addObject("user", user);
		modelview.addObject("arrivals", arrivals);
		return modelview;
		}
	}
	
	
	
	
	
	
	
	@RequestMapping(value="/onarrival/extend/{id}", method=RequestMethod.GET)
	public ModelAndView ExtendOnArrival(@PathVariable Long id,HttpServletRequest request){
		System.out.println("Applicant Id is :"+id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		ApplicantInfo appinfo = visaapplicationservice.getapplicant(id);
		ModelAndView mv = new ModelAndView("arrival/extendvisa");
		mv.addObject("passport_info", appinfo.getPassport_info());
		mv.addObject("visainfo", appinfo.getVisainfo());
		mv.addObject("id", id);
		logger.info("******************************************On arrival extension get by:::"+user.getName()+"**************************************");
		return mv;
	}
		@RequestMapping(value="/onarrival/extend/{id}", method=RequestMethod.POST)
	public ModelAndView processExtendOnArrival(@PathVariable Long id , @ModelAttribute VisaInfo visa, @RequestParam("new_expiry_date") String new_expiry_date,HttpServletRequest request) throws ParseException  {
		System.out.println("Applicant ID  is"+id);
		System.out.println("Visa Id is"+visa.getId());
		System.out.println("Visa Number us :"+visa.getVisa_number());
		System.out.println("Visa Expiry Date uis:"+visa.getExpiry_date());
		System.out.println("New Visa Expiry Date is :"+new_expiry_date);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		ApplicantInfo appinfo = visaapplicationservice.getapplicant(id);
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		Date expiry=appinfo.getVisainfo().getExpiry_date();
		Date new_ex_date = formatter.parse(new_expiry_date);
		appinfo.getVisainfo().setNew_expiry_date(expiry);
		appinfo.getVisainfo().setExpiry_date(new_ex_date);
		visaapplicationservice.updateVisaInfo(appinfo.getVisainfo());
		logger.info("******************************** On arrival extension submitted by:::"+user.getName()+"********************************");
		return new ModelAndView("redirect:/visa/listapplications");
		
	}
	
		@RequestMapping(value="/api/getvisatype/byid", method=RequestMethod.POST)
		public @ResponseBody Long getVisaTypeById(@RequestBody Map<String, String> requestData){
			System.out.println("Search Value is "+requestData.get("visa_type"));
			System.out.println("Search Value is "+requestData.get("visa_type"));
			String visatype = requestData.get("visa_type");
			String category =  requestData.get("category");
			Long id = arrivalservice.getCategoryID(visatype, category);
			return id;
		}
		
		/*@RequestMapping(value="/api/getflights/{type}", method=RequestMethod.GET)
		public @ResponseBody List<Flight_info> getFlightsInfo(@PathVariable Long type){
			System.out.println("Type is :"+type);
			List<Flight_info> flights = new ArrayList<Flight_info>();
			if(type == 0){
				flights = visaapplicationservice.getallFlightsIncoming();
			}
			if(type == 1){
				flights = visaapplicationservice.getallFlightsOutcoming();
			}
			return flights;
			
		}*/
		
		@RequestMapping(value="/api/getusers",method=RequestMethod.GET)
		public @ResponseBody List<Users> getUserInfo(){
			List<Users> allUsers = new ArrayList<Users>();
			allUsers=adminservice.getAllUsers();
			return allUsers;
			
		}
		
		@RequestMapping(value="/api/getflights", method=RequestMethod.GET)
		public @ResponseBody List<Flight_info> getFlightsInfo(){
			List<Flight_info> flights = new ArrayList<Flight_info>();
			flights = arrivalservice.getallFlights();
			return flights;
			
		}
		
		@RequestMapping(value="/api/getflighttype/{flight_num}", method=RequestMethod.GET)
		public @ResponseBody String getFlightType(@PathVariable String flight_num){
			System.out.println("Flight Number is :"+flight_num);
			String flight_type = null;
			Flight_info flight = arrivalservice.getFlightType(flight_num);
			
			if(flight.getType() == 0){
				flight_type = "Incoming";
			}
			if(flight.getType() == 1){
				flight_type = "Outgoing";
			}
			System.out.println("flight type:"+flight_type);
			return flight_type;
		}
		
		
		@RequestMapping(value="/api/overstayed/status", method = RequestMethod.POST)
		public @ResponseBody Map<String, Integer> getOverstayStatus(@RequestBody JsonUtils jsonUtils){
			
			System.out.println("Passport Number is :"+jsonUtils.getPassport_num());
			System.out.println("Visa Number is :"+jsonUtils.getVisa_num());
			Map<String, Integer> response = new HashMap<String, Integer>();
			PassportInfo passport = arrivalservice.getpassportDetails(jsonUtils.getPassport_num());
			VisaInfo visa = arrivalservice.getVisaByNumber(jsonUtils.getVisa_num());
			int status = arrivalservice.getOverstayedStatus(passport.getId(), visa.getId());
			response.put("status", status);
			return response;
			
		}
		
		@RequestMapping(value="/api/checkblacklisted/byconditions", method=RequestMethod.POST)
		public @ResponseBody boolean checkBlacklistedByConditions(@RequestBody Map<String, String> details){
			boolean result = arrivalservice.blacklistedConditions(details.get("firstName"), details.get("lastName"), details.get("dob"));
			return result;
			
		}
	
		//Direct Immigration
		
		@RequestMapping(value="/directimmigration",method=RequestMethod.GET)
		public ModelAndView direct_immi(Model model,HttpServletRequest request)
		{
			System.out.println("inside direct entry");
			WrapperObjects immigration=new WrapperObjects();
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			ModelAndView modelAndview= new ModelAndView("arrival/direct_immigration");
			modelAndview.addObject("user", user);
			modelAndview.addObject("immigration", immigration);
			logger.info("****************************** Direct Immigration submitted by:::"+user.getName()+"**************************************");
			return modelAndview; 
			
		}
	
		
		@RequestMapping(value="/directimmigration/preview",method=RequestMethod.POST)
		public ModelAndView direct_immi_preview(@ModelAttribute("immigration") @Valid WrapperObjects immigration,@RequestParam("file") MultipartFile file,BindingResult result,HttpServletRequest request)
		{
			
			System.out.println("TYPE value in preview:"+immigration.getPassenger().getType());
			String visa_num=request.getParameter("visano");
			String status_in=request.getParameter("status1");
			System.out.println("STATUS in preview"+status_in);
			System.out.println("visa number in preview:"+visa_num);
			System.out.println("inside preview controroller");
			System.out.println("visa number"+immigration.getPassport().getAddress());
			PassportInfo passinfo =  arrivalservice.getpassportDetails(immigration.getPassport().getPassport_num());
			VisaInfo visa=arrivalservice.getVisaByNumber(visa_num);
			Long passportId;
			Long visaid;
			String status="";
			int type;
			
			System.out.println("inside direct immigration preview entry");
		    System.out.println("pass number"+immigration.getPassport().getPassport_num());
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			
			Long pid=immigration.getPassenger().getId();
			System.out.println("passenger id:"+pid);
			
			/*if(pid!=null){
				System.out.println("ID not null");
				PassengerInfo passengerInfo=arrivalservice.getPassenger(pid);
				PassportInfo passportInfo=arrivalservice.getPassportrow(passengerInfo.getPassport_id());
				immigration.setPassenger(passengerInfo);
				immigration.setPassport(passportInfo);
				
				
				
				Long id=arrivalservice.updatePassenger(immigration.getPassenger());
				System.out.println("inside pid value");
				if(passinfo != null){
					System.out.println(" Passport Info is Not Null");
					System.out.println("passport is :"+passinfo.getId());
					passportId = passinfo.getId();
				}else{
					System.out.println("Passport Info is Null");
					passportId = arrivalservice.SavePassportInfo(immigration.getPassport());
				}
				
				immigration.getPassenger().setPassport_id(passportId);
				
				
				if(null !=visa){
					System.out.println(" visa Info is Not Null");
					System.out.println("visa id is :"+visa.getId());
					visaid = visa.getId();
					immigration.getPassenger().setVisa_id(visa.getId());
				}else{
					immigration.getPassenger().setVisa_id(null);
				}
				
				
				
				if(result.hasErrors()){
						System.out.println("System has errors"+result.toString());
						//return new ModelAndView("admin/travelbaned_list");
					}
					String webappRoot = servletContext.getRealPath("/resources/images/");
					if(!file.getOriginalFilename().trim().equals("")){
						MultipartFile multipart = file;
						String filename = multipart.getOriginalFilename();
						System.out.println("FileName is "+filename);
						try {
							multipart.transferTo(new File(webappRoot + filename));
						} catch (IllegalStateException | IOException e) {
							e.printStackTrace();
						}
						immigration.getPassenger().setDocumentupload(filename);
					}
					
					
					
					
					
					ModelAndView modelAndview= new ModelAndView("arrival/direct_immigration_preview");
					modelAndview.addObject("user", user);
					modelAndview.addObject("id",id);
					modelAndview.addObject("visano",visa_num);
					modelAndview.addObject("immigration", immigration);
					return modelAndview; 
					
			}
			*/
			//else
			//{
			System.out.println("inside else in preview , id null");
			if(passinfo != null){
				System.out.println(" Passport Info is Not Null");
				System.out.println("passport is :"+passinfo.getId());
				passportId = passinfo.getId();
			}else{
				System.out.println("Passport Info is Null");
				passportId = arrivalservice.SavePassportInfo(immigration.getPassport());
				System.out.println("pass id:"+immigration.getPassport().getId());
			}
			
			immigration.getPassenger().setPassport_id(passportId);
			
			
			if(null !=visa){
				System.out.println(" visa Info is Not Null");
				System.out.println("visa id is :"+visa.getId());
				visaid = visa.getId();
				immigration.getPassenger().setVisa_id(visa.getId());
			}else{
				immigration.getPassenger().setVisa_id(null);
			}
			
			if(result.hasErrors()){
					System.out.println("System has errors"+result.toString());
					//return new ModelAndView("admin/travelbaned_list");
				}
				String webappRoot = servletContext.getRealPath("/resources/images/");
				if(!file.getOriginalFilename().trim().equals("")){
					MultipartFile multipart = file;
					String filename = multipart.getOriginalFilename();
					System.out.println("FileName is "+filename);
					try {
						multipart.transferTo(new File(webappRoot + filename));
					} catch (IllegalStateException | IOException e) {
						e.printStackTrace();
					}
					immigration.getPassenger().setDocumentupload(filename);
				}
				
				
				
				System.out.println("file name is"+immigration.getPassenger().getDocumentupload());
				DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date date = new Date();
				immigration.getPassenger().setCreated_date(dateFormat.format(date));
			
				
				
				
				
			//Long id=arrivalservice.SavePassengerInfo(immigration.getPassenger());
			ModelAndView modelAndview= new ModelAndView("arrival/direct_immigration_preview");
			
			//PassengerInfo passengerInfo=arrivalservice.getPassenger(id);
			//PassportInfo passportInfo=arrivalservice.getPassportrow(passengerInfo.getPassport_id());
			//System.out.println("pass id:"+passportInfo.getId());
			//System.out.println("visa address:"+passportInfo.getAddress());
			//System.out.println("last type value in preview submit ::: "+passengerInfo.getType());
			//immigration.setPassenger(passengerInfo);
			//immigration.setPassport(passportInfo);
			System.out.println("issued _date:"+immigration.getPassport().getPassport_issueddate());
			modelAndview.addObject("user", user);
			//modelAndview.addObject("id",id);
			modelAndview.addObject("visano",visa_num);
			modelAndview.addObject("immigration", immigration);
			return modelAndview; 
			
			//}
			
			
			
			
			
		}
		
		
		@RequestMapping(value="/directimmigration/preview/submit", params="dir_submit",method=RequestMethod.POST)
		public ModelAndView direct_immi_preview_submit(@ModelAttribute("immigration") @Valid WrapperObjects immigration,BindingResult result,HttpServletRequest request)
		{
			System.out.println("TyPE value in submit:"+immigration.getPassenger().getType());
			System.out.println("passenger id in submit:"+immigration.getPassenger().getId());
			//Long id=immigration.getPassenger().getId();
			System.out.println("inside immigration submit");
			System.out.println("visa number in direct submit"+immigration.getPassport().getAddress());
			System.out.println("file name is direct submit"+immigration.getPassenger().getDocumentupload());
			String status="";
			int type;
			status=immigration.getPassenger().getStatus();
			type=immigration.getPassenger().getType();
			System.out.println("Type value in direct immi:"+type);
			inOut inout= new inOut();
			
	        if(status.equals("approved") && type==1){
	            System.out.println("inside in");
	            inout.setPassport_id(immigration.getPassenger().getPassport_id());
	            inout.setIn_passen(1);
	            inout.setIn_date(new Date());
	            Long id=arrivalservice.SaveinOutPassengers(inout);
	           
	        }
	        if(status.equals("approved") && type==2){
	        	if(immigration.getPassenger().getVisa_id() != null){
	        		setVisaExpired(immigration.getPassenger().getVisa_id());
	        	}
	        	inOut inOut2 =arrivalservice.getinOutBypassportID(immigration.getPassenger().getPassport_id());
	        	
	        	if(null == inOut2){
	        		 System.out.println("INSIDE NULL");

	        		 inout.setPassport_id(immigration.getPassenger().getPassport_id());
	                 inout.setIn_passen(1);
	                 inout.setIn_date(new Date());
	                 inout.setOut_passen(1);
	                 inout.setOut_date(new Date());
	                 inout.setStatus(1);
	            	 Long iddd = arrivalservice.SaveinOutPassengers(inout);
	               

	        	}else{
	        		System.out.println("not null inside out"+inOut2.getPassport_id());
	        		inOut2.setPassport_id(immigration.getPassenger().getPassport_id());
	        		inOut2.setOut_passen(1);
	        		inOut2.setOut_date(new Date());
	        		inOut2.setStatus(1);
	        		Long idd=arrivalservice.updateinOutPassengers(inOut2);
	        		System.out.println("Updated id"+idd);
	        		 
	        		 

	        	}
	           
	        }
	     
	        
	        
	        
			DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date date = new Date();
			immigration.getPassenger().	setCreated_date(dateFormat.format(date));             
			

			int type_value=immigration.getPassenger().getType();
			System.out.println("type value in submit:"+type_value);
			if(type_value==1)
			{System.out.println("inside incomming");
				immigration.getPassenger().setType(0);
					System.out.println("create date in submit"+dateFormat.format(date));
			}
			if(type_value==2){
				System.out.println("inside outgoing ");
				immigration.getPassenger().setType(1);
			}
			
			
			Long id = arrivalservice.SavePassengerInfo(immigration.getPassenger());
			//Long idd = arrivalservice.updatePassenger(immigration.getPassenger());
			

			System.out.println("pass number"+immigration.getPassport().getPassport_num());
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
			modelview.addObject("user", user);
			modelview.addObject("immigration", immigration);
			logger.info("*************************************** Direct immigration submitted by:::"+user.getName()+"********************************");
			return modelview;
			
			
		}
		
	/*	@RequestMapping(value="/directimmigration/{id}",method=RequestMethod.GET)
		public ModelAndView direct_immi_edit(Model model,@PathVariable Long id,HttpServletRequest request)
		{
			System.out.println("inside direct entry edit:"+id);
			WrapperObjects immigration=new WrapperObjects();
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			
			PassengerInfo passengerInfo=arrivalservice.getPassenger(id);
			PassportInfo passportInfo=arrivalservice.getPassportrow(passengerInfo.getPassport_id());
			immigration.setPassenger(passengerInfo);
			immigration.setPassport(passportInfo);
			ModelAndView modelAndview= new ModelAndView("arrival/direct_immigration");
			modelAndview.addObject("user", user);
			//modelAndview.addObject("passenger",passengerInfo);
			modelAndview.addObject("immigration", immigration);
			return modelAndview; 
			
		}*/
		
	
		@RequestMapping(value="/directimmigration/preview/submit",params="edit_arrival",method=RequestMethod.POST)
		public ModelAndView direct_immi_edit(@ModelAttribute("immigration") @Valid WrapperObjects immigration,HttpServletRequest request)
		{
			String visa_no=request.getParameter("visa_num");
			String flight_num=request.getParameter("flight_noo");

			System.out.println("visa number in edit:"+visa_no);
			System.out.println("INSIDE EDIT GET");
			//System.out.println("inside direct entry edit:"+id);
			//WrapperObjects immigration=new WrapperObjects();
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			immigration.getPassenger().setFlight_num(flight_num);
			//PassengerInfo passengerInfo=arrivalservice.getPassenger(id);
			//PassportInfo passportInfo=arrivalservice.getPassportrow(passengerInfo.getPassport_id());
			//immigration.setPassenger(passengerInfo);
			//immigration.setPassport(passportInfo);
			ModelAndView modelAndview= new ModelAndView("arrival/direct_immigration");
			modelAndview.addObject("user", user);
			modelAndview.addObject("flight_no",flight_num);
			modelAndview.addObject("visano", visa_no);
			modelAndview.addObject("immigration", immigration);
			logger.info("*************************************** Direct immigration edit by:::"+user.getName()+"********************************");

			return modelAndview; 
			
		}
	
		
		
public void setVisaExpired(Long visa_id){
	VisaInfo visa = arrivalservice.getVisaByID(visa_id);
	VisaTypeInfo visatype = visaapplicationservice.getvisatypebyId(visa.getCategory());
	System.out.println("catgeory value in arrival:"+visatype.getCategory());
	if(visatype.getCategory().contains("Single")){
		visa.setIs_expired(1);
		arrivalservice.updateVisaInfo(visa);
	}
}

public void isentered(Long visa_id) {
	VisaInfo visa = arrivalservice.getVisaByID(visa_id);
	VisaTypeInfo visatype = visaapplicationservice.getvisatypebyId(visa.getCategory());
	System.out.println("catgeory value in arrival:"+visatype.getCategory());
	if(visatype.getCategory().contains("Single")){
		visa.setIsEntered(1);
		arrivalservice.updateVisaInfo(visa);
	}
	
}

@RequestMapping(value="/api/getcategoryName", method=RequestMethod.POST)
public @ResponseBody String getCategoryName(@RequestBody Long id){
		System.out.println("Id is :"+id);
		String typeInfo  = visaapplicationservice.getCategorybyName(id);
		System.out.println("CATEGORYY API"+typeInfo);
	  //List<VisaTypeInfo> type_list  = visaapplicationservice.getVisaType(requestData.get("visa_type"));
	// List<VisaTypeInfo> type_list = visaapplicationservice.getVisaType(requestData.get("visa_type"), requestData.get("classification"));
	  return typeInfo;
}

@RequestMapping(value="/api/category/name/{id}", method=RequestMethod.GET)
public @ResponseBody String getCatName(@PathVariable Long id){
	System.out.println("ID is :"+id);
	return visaapplicationservice.getCategorybyName(id);
	
}

@RequestMapping(value="/passenger/delete", method=RequestMethod.GET)
/*public ModelAndView deleteSponsor(@PathVariable Long id){*/
public ModelAndView deleteSponsor(@RequestParam (value="id") Long id){
  System.out.println("Sponsor id="+id);
  	Long delete_id = arrivalservice.RemovePassenger(id);
  	return new ModelAndView("redirect:/arrival/list");
	
}

@RequestMapping(value="/api/allUsers", method = RequestMethod.POST)
public @ResponseBody List<Users> getusers(HttpServletRequest request){
	// System.out.println("HAIIIIIIIIIIIIIIIII");
	return authenticationService.getNamesof();
}



		

}
