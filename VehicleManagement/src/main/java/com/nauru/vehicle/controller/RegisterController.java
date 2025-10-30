package com.nauru.vehicle.controller;


import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.RegistrationInfo;
import com.nauru.vehicle.model.RegistrationMeta;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.service.ApplicationService;
import com.nauru.vehicle.service.RegistrationService;
import com.nauru.vehicle.service.UtilsService;

@Controller
@RequestMapping("/registrations")
public class RegisterController {
	
	private final Logger logger = LoggerFactory.getLogger(this.getClass());
	
	
	/*@InitBinder
    public void initBinder(WebDataBinder binder) {
        CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
        binder.registerCustomEditor(Date.class, editor);
    }*/
	
	/*protected void initBinder(HttpServletRequest request, ServletRequestDataBinder binder) throws Exception {
	    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	    CustomDateEditor editor = new CustomDateEditor(dateFormat, true);
	    binder.registerCustomEditor(Date.class, editor);
	  }
	*/
	@Autowired
	private RegistrationService registrationservice;
	
	@Autowired
	private ApplicationService applicationservice;
	
	@Autowired
	private UtilsService utilservice;
	
	@RequestMapping(value= {"/application/new"}, method=RequestMethod.GET)
	public ModelAndView newApplication() {
		System.out.println("User register Get");
		logger.info("Initated New Registration Application");
		ModelAndView modelview = new ModelAndView();
		RegistrationMeta registration = new RegistrationMeta();
		List<String> allClassifications = utilservice.distinctClassification();
		modelview.addObject("allClassifications", allClassifications);
		modelview.addObject("registration", registration);
		//modelview.addObject(attributeName, attributeValue)
		modelview.setViewName("registrations/newApplication");
		return modelview;
	}
	
	@RequestMapping(value= {"/application/new/{id}"}, method=RequestMethod.GET)
	public ModelAndView newApplicationwithID(@PathVariable Long id) {
		logger.info("Initated New Registration Application");
		ModelAndView modelview = new ModelAndView();
		RegistrationMeta registration = new RegistrationMeta();
		if(id != null) {
			registration = registrationservice.getRegistrationMetabyId(id);
			List<String> vehicleTypes = utilservice.distinctClassification();
			List<VehicleClassification> classifications = utilservice.getClassificationbyType(registration.getVehicleId().getVehicleType(), "registration");
			//System.out.println("Payment Id is :"+registration.getPaymentId().getId());
			//List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(registration.getPaymentId().getId());
			List<String> allClassifications = utilservice.distinctClassification();
			modelview.addObject("allClassifications", allClassifications);
			modelview.addObject("vehicletypes", vehicleTypes);
			modelview.addObject("classifications", classifications);
			//modelview.addObject("feetypes", feetypes);
		}
		
		modelview.addObject("registration", registration);
		modelview.setViewName("registrations/newApplication");
		return modelview;
	}
	
	@RequestMapping(value= {"/application/new"}, method=RequestMethod.POST)
	public ModelAndView newApplication1(@Valid RegistrationMeta register, BindingResult binding) {
		logger.info("POST New Application");
		logger.info(register.toString());
		System.out.println("User register");
		//register.getRegistrationMeta().get(0).setStatus(1);
		register.setStatus(1);
		registrationservice.SaveRegistrationMeta(register);
		return new ModelAndView("redirect:/registrations/list/applications");
	}
	
	@RequestMapping(value= {"/list/applications"}, method=RequestMethod.GET)
	public ModelAndView listAllApplications() {
		logger.info("Displaying All List Applications");
		ModelAndView modelview = new ModelAndView();
		List<RegistrationMeta> allApplications  = registrationservice.listAll();
		for (RegistrationMeta registrationMeta : allApplications) {
			logger.info(registrationMeta.getOwnerId().getName());
		}
		Collections.reverse(allApplications);
		modelview.addObject("applications", allApplications);
		modelview.setViewName("registrations/listApplications");
		return modelview;
	}
	
	@RequestMapping(value="/application/edit/supervisor/verification/{id}", method=RequestMethod.GET)
	public ModelAndView VerificationbySupervisor(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Supervisor Approval by"+auth.getName());
		RegistrationMeta rMeta = registrationservice.getRegistrationMetabyId(id);
		ModelAndView mv = new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(rMeta.getVehicleId().getReg_vehicleType(), "registration");
		System.out.println("Payment Id is :"+rMeta.getPaymentId().getId());
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(rMeta.getPaymentId().getId());
		mv.addObject("vehicletypes", vehicleTypes);
		mv.addObject("classifications", classifications);
		mv.addObject("feetypes", feetypes);
		mv.addObject("registrationMeta", rMeta);
		mv.setViewName("registrations/sapproval");
		return mv;
	}
	
	@RequestMapping(value="/application/edit/supervisor/verification", method=RequestMethod.POST)
	public ModelAndView verificationBySupervisor(@Valid RegistrationMeta registrationMeta, BindingResult binding) {
		logger.info("Posting values by Supervisor");
		ModelAndView mv = new ModelAndView();
		if(binding.hasErrors()) {
			mv.addObject("registrationMeta", registrationMeta);
			mv.setViewName("registrations/sapproval");
			
		}else {
			System.out.println("Inside Else");
			RegistrationMeta registration = registrationservice.getRegistrationMetabyId(registrationMeta.getId());
			registrationMeta.setPaymentId(registration.getPaymentId());
			if(registrationMeta.getSverification()== 1) {
				registrationMeta.setStatus(7);
			}else if (registrationMeta.getSverification()== 0) {
				registrationMeta.setStatus(2);
			}else {
				registrationMeta.setStatus(8);
			}
			String reason=registrationMeta.getReasonRejection();
			String new_str = reason.replaceAll(","," ");
			registrationMeta.setReasonRejection(new_str);
			System.out.println("Vehicle Type is :"+registrationMeta.getVehicleId().getVehicleType());
			System.out.println("Classification is :"+registrationMeta.getVehicleId().getClassification());
			logger.info("Vehicle Type is :"+registrationMeta.getVehicleId().getVehicleType());
			logger.info("Classification is :"+registrationMeta.getVehicleId().getClassification());
			registrationservice.SaveRegistrationMeta(registrationMeta);
			mv.setViewName("redirect:/registrations/list/applications");
		}
		return mv;
	}
	
	@RequestMapping(value="/application/edit/manager/approval/{id}", method=RequestMethod.GET)
	public ModelAndView ManagerApproval(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initiated Manager Approval by"+auth.getName());
		RegistrationMeta rMeta = registrationservice.getRegistrationMetabyId(id);
		ModelAndView mv = new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(rMeta.getVehicleId().getReg_vehicleType(), "registration");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(rMeta.getPaymentId().getId());
		mv.addObject("feetypes", feetypes);
		mv.addObject("vehicletypes", vehicleTypes);
		mv.addObject("classifications", classifications);
		mv.addObject("registrationMeta", rMeta);
		mv.setViewName("registrations/mapproval");
		return mv;
	}
	
	@RequestMapping(value="/application/edit/manager/approval",method=RequestMethod.POST)
	public ModelAndView managerApproval(@Valid RegistrationMeta registrationMeta, BindingResult binding) {
		logger.info("Posting Values by Manager");
		ModelAndView mv = new ModelAndView();
		if(binding.hasErrors()) {
			mv.addObject("registrationMeta", registrationMeta);
			mv.setViewName("registrations/mapproval");
		}else {
			RegistrationMeta registration = registrationservice.getRegistrationMetabyId(registrationMeta.getId());
			registrationMeta.setPaymentId(registration.getPaymentId());
			if(registrationMeta.getMapproval() == 1) {
				registrationMeta.setStatus(7);
			}else if (registrationMeta.getMapproval() == 0) {
				registrationMeta.setStatus(3);
			}else {
				registrationMeta.setStatus(9);
			}
			String reason=registrationMeta.getReasonRejection();
			String new_str = reason.replaceAll(","," ");
			registrationMeta.setReasonRejection(new_str);
			//registrationMeta.setStatus(3);
			registrationservice.SaveRegistrationMeta(registrationMeta);
			mv.setViewName("redirect:/registrations/list/applications");
		}
		return mv;
	}
	
	
	@RequestMapping(value="/application/edit/generate/certificate/{id}", method=RequestMethod.GET)
	public ModelAndView generateCertificate(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initiated Certificate Generation by"+auth.getName());
		RegistrationMeta rMeta = registrationservice.getRegistrationMetabyId(id);
		ModelAndView mv = new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(rMeta.getVehicleId().getReg_vehicleType(), "registration");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(rMeta.getPaymentId().getId());
		mv.addObject("feetypes", feetypes);
		mv.addObject("vehicletypes", vehicleTypes);
		mv.addObject("classifications", classifications);
		mv.addObject("registrationMeta", rMeta);
		mv.setViewName("registrations/genCertificate");
		return mv;
		
	}
	
	@RequestMapping(value="/application/edit/generate/certificate", method=RequestMethod.POST)
	public ModelAndView postgenrateCertificate(@Valid RegistrationMeta registrationMeta, BindingResult binding) {
		
		logger.info("Posting Values by Manager");
		ModelAndView mv = new ModelAndView();
		if(binding.hasErrors()) {
			mv.addObject("registrationMeta", registrationMeta);
			mv.setViewName("registrations/genVertificate");
		}else {
			RegistrationMeta registration = registrationservice.getRegistrationMetabyId(registrationMeta.getId());
			registrationMeta.setPaymentId(registration.getPaymentId());
			registrationMeta.setStatus(6);
			registrationservice.SaveRegistrationMeta(registrationMeta);
			mv.setViewName("redirect:/registrations/list/applications");
		}
		return mv;
		
	}
	
	
	@RequestMapping(value="/application/view/{id}", method=RequestMethod.GET)
	public ModelAndView viewApplication(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("View Application"+auth.getName());
		RegistrationMeta rMeta = registrationservice.getRegistrationMetabyId(id);
		ModelAndView mv = new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(rMeta.getVehicleId().getReg_vehicleType(), "registration");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(rMeta.getPaymentId().getId());
		mv.addObject("feetypes", feetypes);
		mv.addObject("vehicletypes", vehicleTypes);
		mv.addObject("classifications", classifications);
		mv.addObject("registrationMeta", rMeta);
		mv.setViewName("registrations/view");
		return mv;
	}
	
	
	@RequestMapping(value={"/issuance_apply"}, method = RequestMethod.GET)
	public ModelAndView issuance_apply(){
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("registration", new RegistrationInfo());
		modelAndView.setViewName("/reg_issuance/registr_issuance_apply");
		return modelAndView;
	}
	
	@RequestMapping(value="/application/prepare/certificate", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> prepareInvoiceTemplate(@RequestParam Map<String, String> json){
		System.out.println("Id is :"+json.get("app_id"));
		Long app_id = new Long(json.get("app_id"));
		System.out.println("Register Number is :"+json.get("registerNumber"));
		Map<String, String> response = new HashMap<String,String>();
		AppMeta appmeta = applicationservice.getAppMetabyId(Integer.parseInt(json.get("app_id")));
		RegistrationMeta rMeta = registrationservice.getRegistrationMetabyId(app_id);
		VehicleClassification classification = utilservice.getClassificationbyId(Long.parseLong(appmeta.getAppmaster().getVehicleId().getReg_classification()));
		String Table="<p class=\"contents\">This is to certify that the application for registration of motor vehicle by <span><b>"+ appmeta.getOwnerId().getName() +"</b></span> has been sighted and the said vehicle \n" + 
				"                <span><b>"+json.get("registerNumber")+" / "+classification.getVehicleType().replaceAll(" ", "")+" - "+classification.getClassification().replaceAll("\\s+", "")+" / "+appmeta.getAppmaster().getVehicleId().getVehicleMake()+" / "+appmeta.getAppmaster().getVehicleId().getVehicleModel()+" / "+appmeta.getAppmaster().getVehicleId().getYearOfManufacture()+" / "+appmeta.getAppmaster().getVehicleId().getColor()+" / "+appmeta.getAppmaster().getVehicleId().getFuelType()+" / "+appmeta.getAppmaster().getVehicleId().getVinNumber() +" / "+ appmeta.getAppmaster().getVehicleId().getEngineNumber()+" / "+appmeta.getAppmaster().getVehicleId().getChasisNumber() +"</b></span> has received a Certificate of Roadworthiness from the department of Transport and complies with the requirement of the Motor Traffic Act 1937 and its regulations.</p>\n"  
				;
		response.put("table", Table);
		return response;
	}
	
	
/****************Need Further Detail*****************/	
	
	@RequestMapping(value="/application/edit/needinitial/verification/{id}", method=RequestMethod.GET)
	public ModelAndView needdetailinitial(@PathVariable Long id){
		System.out.println("ID::"+id);
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Supervisor Approval by"+auth.getName());
		RegistrationMeta rMeta=registrationservice.getRegistrationMetabyId(id);
		ModelAndView modelview=new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(rMeta.getVehicleId().getReg_vehicleType(), "registration");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(rMeta.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("registrationMeta", rMeta);
		modelview.setViewName("registrations/needfurtherDetail");
		return modelview;
		
	}
	
	@RequestMapping(value={"/application/edit/needinitial/verification"}, method=RequestMethod.POST)
	public ModelAndView needDetail(@Valid RegistrationMeta rMeta, BindingResult binding){
		
		System.out.println("ID in supervisor submit::"+rMeta.getId());
		RegistrationMeta registration = registrationservice.getRegistrationMetabyId(rMeta.getId());
		rMeta.setPaymentId(registration.getPaymentId());
		rMeta.setStatus(1);
		String reason=rMeta.getReasonRejection();
		String new_str = reason.replaceAll(","," ");
		rMeta.setReasonRejection(new_str);
		registrationservice.SaveRegistrationMeta(rMeta);
		ModelAndView modelview=new ModelAndView("redirect:/registrations/list/applications");
		return modelview ;
	}
	
	@RequestMapping(value={"/application/edit/needfinal/verification/{id}"}, method=RequestMethod.GET)
	public ModelAndView needdetailFinal(@PathVariable Long id){
		System.out.println("ID::"+id);
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Manager Approval by"+auth.getName());
		RegistrationMeta rMeta=registrationservice.getRegistrationMetabyId(id);
		ModelAndView modelview=new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(rMeta.getVehicleId().getReg_vehicleType(), "registration");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(rMeta.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("registrationMeta", rMeta);
		modelview.setViewName("registrations/sapproval");
		return modelview;
		
	}
	
	
	/*
	 * Updated 
	 */
	
}
