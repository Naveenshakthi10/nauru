package com.nauru.vehicle.controller;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.InsuranceInfo;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.service.InsuranceService;
import com.nauru.vehicle.service.RegistrationService;
import com.nauru.vehicle.service.UserService;
import com.nauru.vehicle.service.UtilsService;


@Controller
@RequestMapping("/insurance")
public class InsuranceController {

	private final Logger logger=org.slf4j.LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private UserService userService;
	@Autowired
	private InsuranceService insuranceService;
	@Autowired
	private UtilsService utilservice;
	@Autowired
	private RegistrationService registerservice;
	
	@RequestMapping(value= {"/newapplication"}, method=RequestMethod.GET)
	public ModelAndView applyInsurance(){
		logger.info("New Insurance Application");
		ModelAndView modelview=new ModelAndView();
		InsuranceInfo insurance=new InsuranceInfo();
		List<String> allClassifications = utilservice.distinctIncCalssification();
		modelview.addObject("allClassifications", allClassifications);
		modelview.addObject("insurance", insurance);
		modelview.setViewName("insurance/newInsurance");
		return modelview;
		
	}
	
	@RequestMapping(value= {"/newapplication"}, method=RequestMethod.POST)
	public ModelAndView newApplication1(@Valid InsuranceInfo insurance, BindingResult bindingResult) {
		logger.info("New Insurance Application Post");
		ModelAndView modelview=new ModelAndView("redirect:/insurance/listinsurance");
		if (bindingResult.hasErrors()) {
			return new ModelAndView("insurance/newInsurance");
		}
		insurance.getInsuranceMeta().get(0).setStatus(1);
		insurance.getInsuranceMeta().get(0).setType("newapplication");
		insuranceService.saveInsurace(insurance);
		/*
		 * If Settings Enabled for Cloning Cast to RegistrationMeta
		 */
		registerservice.SaveRegistrationMeta(utilservice.MapInsuranceToRegister(insurance.getInsuranceMeta().get(0)));
		return modelview ;
	}
	
	@RequestMapping(value={"/listinsurance"}, method=RequestMethod.GET)
	public ModelAndView listapplication(@RequestParam (value="status", required=false, defaultValue="0") int status){
		ModelAndView modelview=new ModelAndView();
		if(status==0){
			List<InsuranceMeta> allApplications=insuranceService.listAll();
			for(InsuranceMeta insuranceMeta: allApplications){
				//logger.info(insuranceMeta.getOwnerId().getName());
				System.out.println("OWNER ID::"+insuranceMeta.getOwnerId());
			}
			Collections.reverse(allApplications);
			modelview.addObject("applications", allApplications);
			modelview.setViewName("insurance/listofInsurance");
			return modelview;
		}
		else{
			List<InsuranceMeta> allApplications=insuranceService.getStatus(status);
			for(InsuranceMeta insuranceMeta: allApplications){
				logger.info(insuranceMeta.getOwnerId().getName());
			}
			Collections.reverse(allApplications);
			modelview.addObject("applications", allApplications);
			modelview.setViewName("insurance/listofInsurance");
			return modelview;
		}
		//return modelview;
	}
	
	@RequestMapping(value={"/verification/{id}"}, method=RequestMethod.GET)
	public ModelAndView supervisorverify(@PathVariable Long id){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Supervisor Approval by"+auth.getName());
		InsuranceMeta insurance=insuranceService.getInsuranceMetabyId(id);
		/*List<VehicleClassification> classi=utilservice.classificationNamebyId(Integer.valueOf(insurance.getVehicleId().getClassification()));
		for(int i = 0; i < classi.size(); i++) {
            System.out.println(classi.get(i).getClassification());
        }*/
		ModelAndView modelview=new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insuranceMeta", insurance);
		modelview.setViewName("insurance/supervisorApproval");
		return modelview;
	}
	
	
	@RequestMapping(value={"/verification"}, method=RequestMethod.POST)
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
		System.out.println("reason::" + new_str);
		insurancemeta.setReason(new_str);
		// insuranceService.updateInsurance(insurancemeta);
		insuranceService.updateInsurance(insurancemeta);
		ModelAndView modelview = new ModelAndView("redirect:/insurance/listinsurance");
		return modelview;
	}
/****************Need Further Detail*****************/	
	
	@RequestMapping(value={"/verification/needinitial/{id}"}, method=RequestMethod.GET)
	public ModelAndView needdetailinitial(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Supervisor Approval by" + auth.getName());
		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(id);
		ModelAndView modelview = new ModelAndView();
		List<String> vehicleType = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehiceltypes", vehicleType);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insuranceMeta", insurance);
		modelview.setViewName("insurance/needDetail");
		return modelview;

	}
	
	@RequestMapping(value={"/verification/needinitial"}, method=RequestMethod.POST)
	public ModelAndView needDetail(@Valid InsuranceMeta insurancemeta, BindingResult binding) {
		insurancemeta.setStatus(1);
		String reason = insurancemeta.getReason();
		String new_str = reason.replaceAll(",", " ");
		insurancemeta.setReason(new_str);
		insuranceService.updateInsurance(insurancemeta);
		ModelAndView modelview = new ModelAndView("redirect:/insurance/listinsurance");
		return modelview;
	}
	
	@RequestMapping(value={"/verification/mapproval/{id}"}, method=RequestMethod.GET)
	public ModelAndView managerApproval(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Supervisor Approval by" + auth.getName());
		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(id);
		ModelAndView modelview = new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insuranceMeta", insurance);
		modelview.setViewName("insurance/managerApproval");
		return modelview;

	}
	
	@RequestMapping(value={"/verification/mapproval"}, method=RequestMethod.POST)
	public ModelAndView mApproval(@Valid InsuranceMeta insurancemeta, BindingResult binding) {
		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(insurancemeta.getId());
		int is_approved = insurancemeta.getIs_approved();
		insurancemeta.setPaymentId(insurance.getPaymentId());
		if (is_approved == 0) {
			insurancemeta.setStatus(3);
		} else if (is_approved == 2) {
			insurancemeta.setStatus(9);// need further detail final
		} else {
			insurancemeta.setStatus(7);
		}
		String reason = insurancemeta.getReason();
		String new_str = reason.replaceAll(",", " ");
		insurancemeta.setReason(new_str);
		insuranceService.updateInsurance(insurancemeta);
		ModelAndView modelview = new ModelAndView("redirect:/insurance/listinsurance");
		return modelview;

	}
	
	@RequestMapping(value={"/verification/needfinal/{id}"}, method=RequestMethod.GET)
	public ModelAndView needdetailFinal(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Manager Approval by" + auth.getName());
		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(id);
		ModelAndView modelview = new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insuranceMeta", insurance);
		modelview.setViewName("insurance/supervisorApproval");
		return modelview;

	}
	
	
	
	
	@RequestMapping(value= {"/verification/issue/{id}"}, method=RequestMethod.GET)
	public ModelAndView finalIssue(@PathVariable Long id) {
		logger.info("Final Submission");
		ModelAndView modelview = new ModelAndView();
		DateFormat dateFormat = new SimpleDateFormat("yy");
		Date date = new Date();
		String policy_format = "DOT/CTP";
		int i = 0;
		String counts = String.format("%04d", i + 1);
		String policyNumber = policy_format + "/" + dateFormat.format(date) + "/" + counts;
		InsuranceMeta insurance = insuranceService.getInsuranceMetabyId(id);
		int jk = insurance.getStatus();
		// insurance.setPolicyNumber(policyNumber);
		List<String> vehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insuranceMeta", insurance);
		modelview.setViewName("insurance/finalIssue");
		return modelview;

	}
	
	@RequestMapping(value= {"/verification/issue"}, method=RequestMethod.POST)
	public ModelAndView finalIssuesubmit(@Valid InsuranceMeta insurancemeta){
		logger.info("Final Submission");
		ModelAndView modelview=new ModelAndView();
		InsuranceMeta insurance=insuranceService.getInsuranceMetabyId(insurancemeta.getId());
		insurancemeta.setPaymentId(insurance.getPaymentId());
		insurancemeta.setStatus(6);
		insuranceService.updateInsurance(insurancemeta);
		modelview.addObject("iinsuranceMeta", insurancemeta);
		modelview.setViewName("redirect:/insurance/listinsurance");
		return modelview;
		
	}
	
	
	@RequestMapping(value={"view/{id}"}, method=RequestMethod.GET)
	public ModelAndView view(@PathVariable Long id){
		System.out.println("ID::"+id);
		InsuranceMeta insurance=insuranceService.getInsuranceMetabyId(id);
		ModelAndView modelview=new ModelAndView();
		List<String> vehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice.getClassificationbyType(insurance.getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(insurance.getPaymentId().getId());
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insuranceMeta", insurance);
		modelview.setViewName("insurance/viewInsurance");
		return modelview;
		
	}
	
	
	@RequestMapping(value="prepare/certificate", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> prepareInvoiceTemplate(@RequestParam Map<String, String> json) {
		Long app_id = new Long(json.get("app_id"));
		Long classiId = new Long(json.get("classiId"));
		Map<String, String> response = new HashMap<String, String>();
		InsuranceMeta insuranceMeta = insuranceService.getInsuranceMetabyId(app_id);
		String classification = utilservice.classificationNamebyId(Long.parseLong(json.get("classiId")));
		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
		System.out.println(dt1.format(insuranceMeta.getEnddate()));
		double total_amount = 0.0;
		double fees = insuranceMeta.getPaymentId().getFees();
		double amt = insuranceMeta.getPaymentId().getTotalAmount();

		if (amt == 0) {
			total_amount = insuranceMeta.getPaymentId().getFees();
		} else {

			total_amount = amt + fees;
		}

		String Table = "<div class=\"col-xs-12 col-sm-12\">\n"
				+ "                    <strong>1.POLICY NO:-DOT/CTP/2018/<span>" + json.get("policyNumber")
				+ "</span> </strong><br>\n" + "                    <strong>2.Description of the vehicle</strong><br>\n"
				+ "                </div>\n" + " <div class=\"row form-group\">\n" + "		<div class=\"col-sm-12\">"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >MAKE & MODEL</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "           	<div class=\"box\" >" + insuranceMeta.getVehicleId().getVehicleMake() + " "
				+ insuranceMeta.getVehicleId().getVehicleModel() + "</div>\n" + "           </div>\n"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "               <label class=\"control-label\" >BODY TYPE</label>\n" + "			</div>"
				+ "           <div class=\"col-xs-4 col-sm-4\">\n" + "                <div class=\"box\">"
				+ insuranceMeta.getVehicleId().getBodyType() + "</div>\n" + "           </div>\n" + "   	 </div>\n"
				+ " </div>" + " <div class=\"row form-group\">\n" + "		<div class=\"col-sm-12\">"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\" control-label\" >ENGINE NO</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "                <div class=\"box\">" + insuranceMeta.getVehicleId().getEngineNumber() + "</div>\n"
				+ "           </div>\n" + "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >CHASSIS NO</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "                <div class=\"box\">" + insuranceMeta.getVehicleId().getChasisNumber() + "</div>\n"
				+ "           </div>\n" + "       </div>\n" + " </div>" + " <div class=\"row form-group\">\n"
				+ "		<div class=\"col-sm-12\">" + "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >VIN NO</label>\n" + "			</div>"
				+ "           <div class=\"col-xs-4 col-sm-4\">\n" + "                <div class=\"box\">"
				+ insuranceMeta.getVehicleId().getVinNumber() + " </div>\n" + "           </div>\n"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >YEAR OF MANUFACTURE</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "                <div class=\"box\">" + insuranceMeta.getVehicleId().getYearOfManufacture()
				+ "</div>\n" + "        	</div>\n" + "		</div>" + " </div>"
				+ " <div class=\"row form-group\">\n" + "		<div class=\"col-sm-12\">"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >VEHICLE CLASS</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "                <div class=\"box\">" + classification + " </div>\n" + "           </div>\n"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >NUMBER PLATE ISSUED</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "                <div class=\"box\">" + insuranceMeta.getVehicleId().getPlateNumber() + "</div>\n"
				+ "        	</div>\n" + "		</div>" + " </div>" + " <div class=\"row form-group\">\n"
				+ "		<div class=\"col-sm-12\">" + "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >ENGINE SIZE</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "                 <div class=\"box\"> </div>\n" + "           </div>\n"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\" control-label\" >VEHICLE PURPOSE</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-4\">\n"
				+ "                <div class=\"box\">" + insuranceMeta.getVehicleId().getVehiclePurpose() + "</div>\n"
				+ "        	</div>\n" + "		</div>" + " </div>" + "<strong>3.</strong>\n"
				+ "                        <table class=\"table table-condensed table-responsive table-bordered dark test\">\n"
				+ "                            <tr>\n"
				+ "                                <td class=\" \">NAME OF OWNER/ ORGANIZATION</td>\n"
				+ "                                <td>" + insuranceMeta.getOwnerId().getName() + "</td>\n"
				+ "                            </tr>\n" + "                            <tr>\n"
				+ "                                <td>ADDRESS</td>\n" + "                                <td>"
				+ insuranceMeta.getOwnerId().getAddress() + "</td>\n" + "                            </tr>\n"
				+ "                            <tr>\n" + "                                <td>CONTACT NUMBER</td>\n"
				+ "                                <td></td>\n" + "                            </tr>\n"
				+ "                        </table>\n" + " 	<div class=\"row form-group\">\n"
				+ "                            <label class=\"col-xs-4 col-sm-4 control-label\" >PERIOD OF INSURANCE:-FROM</label>\n"
				+ "                            <div class=\"col-xs-3 col-sm-3\">\n"
				+ "                                <div class=\"box insurance\" style=\"margin-left:-25%\">"
				+ dt1.format(insuranceMeta.getStartdate()) + "</div>\n" + "                            </div>\n"
				+ "			<div class=\"col-xs-1 col-sm-1\">"
				+ "                            <label class=\" control-label too\" >TO</label>\n" +

				"        	</div>\n" + "                            <div class=\"col-xs-3 col-sm-3\">\n"
				+ "                                <div class=\"box to\">" + dt1.format(insuranceMeta.getEnddate())
				+ "</div>\n" + "                            </div>\n"
				+ "                            <label class=\"col-xs-1 col-sm-1 control-label time\"></label>\n"
				+ "                        (4.00 PM)</div>\n"
				+ "                        <div class=\"row form-group\">\n"
				+ "                            <label class=\"col-xs-5 col-sm-5 control-label\" >AMOUNT OF PREMIUM PAID FOR ISSUE OF POLICY</label>\n"
				+ "                            <div class=\"col-xs-2 col-sm-2\">\n"
				+ "                                <div class=\"box amountBox\">$" + total_amount + " </div>\n"
				+ "                            </div>\n" + "                        </div>\n"
				+ " <div class=\"row form-group note\">\n"
				+ "                            <label>DEFINITIONS:-</label>\n"
				+ "                            <p>\"vehicle\" means as described above herein.</p>\n"
				+ "                            <p>\"The insurer, DOT, WE\" means <strong>DEPARTMENT OF TRANSPORT</strong>.</p>\n"
				+ "                            <p>\"The insured, You or Yours\" means as described above herein.</p>\n"
				+ "                            <p>\"Period of Cover\" means the \"period\" or \"period of insurance\" specified in the schedule.</p>\n"
				+ "                            <p>\"Premium\" is the consideration for this contract. This may mean the first premium or subsequent renewal or endorsement premium and may include any government levies and charges.</p>\n"
				+ "                            <p>\"Australian dollars(AUD)\" is the currency which this policy is issued.</p>\n"
				+ "                            <p>\"Act\" means the Motor Traffic(Amendment) Act, 2014.</p>\n"
				+ "                            <p>\"PVT/COMM/GOVT\" means PRIVATE/COMMERCIAL/GOVERNMENT.</p>\n"
				+ "                        </div>\n" + "                        <div class=\"row form-grou last\">\n"
				+ "                            <div class=\"sign\">\n"
				+ "                            <label class=\"col-xs-3 col-sm-3 control-label\" >POLICY ISSUED DATE</label>\n"
				+ "                            <div class=\"col-xs-2 col-sm-2\">\n"
				+ "                                <div class=\"box pDate\">" + dt1.format(insuranceMeta.getStartdate())
				+ "</div>\n" + "                            </div>\n"
				+ "                            <label class=\"col-xs-1 col-sm-1 receipt control-label\" >RECEIPT NO</label>\n"
				+ "                            <div class=\"col-xs-2 col-sm-2\">\n"
				+ "                                <div class=\"box rNum\">1001</div>\n"
				+ "                            </div>\n"
				+ "                            <label class=\"col-xs-2 col-sm-2 control-label signedBy\" >Signed By</label>\n"
				+ "                            </div>\n"
				+ "                            <div class=\"col-xs-2 col-sm-2\">\n"
				+ "                                <div class=\"boxSign\"></div>\n"
				+ "                            </div>\n" + "                        </div>";

		response.put("table", Table);
		return response;
	}
	
	
	
}
