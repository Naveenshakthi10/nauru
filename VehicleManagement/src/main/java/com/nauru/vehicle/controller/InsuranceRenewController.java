package com.nauru.vehicle.controller;

import java.util.List;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.service.InsuranceService;
import com.nauru.vehicle.service.UtilsService;

@Controller
@RequestMapping("/renewInsurance")
public class InsuranceRenewController {

	private final Logger logger = org.slf4j.LoggerFactory.getLogger(this.getClass());

	@Autowired
	private InsuranceService insuranceService;
	@Autowired
	private UtilsService utilservice;

	@RequestMapping(value = { "/renewApplication/{id}" }, method = RequestMethod.GET)
	public ModelAndView applyRenewal(@PathVariable Long id) {
		ModelAndView mv = new ModelAndView();
		// InsuranceRenewInfo insurance=new InsuranceRenewInfo();
		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(id);
		System.out.println("Owner id in renewal get::" + insurance.getOwnerId());
		System.out.println("Vehicle id::" + insurance.getVehicleId());
		List<String> vehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		mv.addObject("insurance", insurance);
		mv.addObject("id", id);
		mv.addObject("vehicletypes", vehicleTypes);
		mv.addObject("classifications", classifications);
		mv.addObject("feetypes", feetypes);
		mv.setViewName("insurancerenewal/renewalApplication");
		return mv;
	}

	@RequestMapping(value = { "/renewApplication" }, method = RequestMethod.POST)
	public ModelAndView applyRenewalpost(@Valid InsuranceMeta insurancemeta) {
		// System.out.println("inside post"+id);
		ModelAndView mv = new ModelAndView("redirect:/insurance/listinsurance");
		// InsuranceRenewInfo insurance=new InsuranceRenewInfo();
		// InsuranceInfo insurance=new InsuranceInfo();
		// insurance.getInsuranceMeta().get(0).setStatus(1);
		// insuranceService.getInsuranceMetabyId(insurancemeta.getId());
		// insurance.setStatus(1);

		// InsuranceMeta imeta = insuranceService.getInsuranceMetabyId(id);
		// System.out.println(imeta.getVehicleId());
		// insurancemeta.setVehicleId(imeta.getVehicleId());
		//// insurancemeta.setOwnerId(imeta.getOwnerId());

		insurancemeta.setType("renewal");
		insurancemeta.setStatus(1);
		// insuranceService.updateInsurance(insurancemeta);
		insuranceService.saveInsuranceMeta(insurancemeta);
		// insuranceService.saveInsurace(insurance);
		return mv;
	}

	@RequestMapping(value = { "/verification/{id}" }, method = RequestMethod.GET)
	public ModelAndView supervisorverify(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Supervisor Approval by" + auth.getName());
		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(id);
		/*
		 * List<VehicleClassification>
		 * classi=utilservice.classificationNamebyId(Integer.valueOf(insurance.
		 * getVehicleId().getClassification())); for(int i = 0; i < classi.size(); i++)
		 * { System.out.println(classi.get(i).getClassification()); }
		 */
		ModelAndView modelview = new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insuranceMeta", insurance);
		modelview.setViewName("insurancerenewal/supervisorApproval");
		return modelview;
	}

	@RequestMapping(value = { "/verification" }, method = RequestMethod.POST)
	public ModelAndView supervisorverify1(@Valid InsuranceMeta insurancemeta, BindingResult binding) {
		int verified = insurancemeta.getIs_verified();

		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(insurancemeta.getId());
		insurancemeta.setPaymentId(insurance.getPaymentId());
		if (verified == 0) {
			insurancemeta.setStatus(2);// manager approval
		} else if (verified == 2) {
			insurancemeta.setStatus(8);// need further details initial
		} else {
			insurancemeta.setStatus(7);// rejected
		}
		// insurancemeta.setReason("");
		String reason = insurancemeta.getReason();
		String new_str = reason.replaceAll(",", " ");
		insurancemeta.setReason(new_str);
		// insuranceService.updateInsurance(insurancemeta);
		insuranceService.updateInsurance(insurancemeta);
		ModelAndView modelview = new ModelAndView("redirect:/insurance/listinsurance");
		return modelview;
	}
}
