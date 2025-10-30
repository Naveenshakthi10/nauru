package com.nauru.vehicle.controller;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.model.vehicleInfo;
import com.nauru.vehicle.repository.RentalInfoRepository;
import com.nauru.vehicle.service.Adminservice;
import com.nauru.vehicle.service.ApplicationService;
import com.nauru.vehicle.service.InvoiceService;
import com.nauru.vehicle.service.SearchService;
import com.nauru.vehicle.service.UserService;
import com.nauru.vehicle.service.UtilsService;

@Controller
@RequestMapping("/renewApplication")
public class RenewApplicationController {

	@Autowired
	private UtilsService utilservice;

	@Autowired
	private ApplicationService appservice;

	@Autowired
	private Adminservice adminservice;

	@Autowired
	private UserService userService;

	@Autowired
	private SearchService searchservice;

	@PersistenceContext
	private EntityManager entitymanager;

	@Autowired
	private RentalInfoRepository rentalInfoRepository;

	@Autowired
	private InvoiceService invoiceService;

	@RequestMapping(value = { "{type}/renewApplication/{id}" }, method = RequestMethod.GET)
	public ModelAndView applyRenewal(@PathVariable int id, @PathVariable("type") String type) throws ParseException {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		AppMeta app_meta = appservice.getAppMetabyId(id);
		Date validupto = appservice.getEnddate();
		VehicleClassification regpremium = appservice
				.getDifferencefees(Long.parseLong(app_meta.getAppmaster().getVehicleId().getReg_classification()));
		VehicleClassification inspremium = appservice
				.getDifferencefees(Long.parseLong(app_meta.getAppmaster().getVehicleId().getClassification()));

		app_meta.setEnddate(validupto);
		app_meta.getPaymentId().setFees(regpremium.getFees());
		app_meta.getPaymentId().setInspremium(inspremium.getFees());
		entitymanager.detach(app_meta);
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<String> insvehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(app_meta.getAppmaster().getVehicleId().getReg_vehicleType(), "registration");
		List<VehicleClassification> insClassification = utilservice
				.getClassificationbyType(app_meta.getAppmaster().getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(app_meta.getPaymentId().getId());

		/*
		 * if(app_meta.getAppmaster().getVehicleId().getChasisNumber().isEmpty() &&
		 * app_meta.getAppmaster().getVehicleId().getVinNumber().isEmpty() &&
		 * app_meta.getAppmaster().getVehicleId().getEngineNumber().isEmpty()) {
		 * mv.addObject("oldrecord","oldrecord");
		 */
		List<String> regwith = new ArrayList<String>();
		regwith.add("select");
		regwith.add("vinNumber");
		regwith.add("chasisNumber");
		regwith.add("engineNumber");
		regwith.add("frameNumber");
		mv.addObject("regwith", regwith);
		// }
		mv.addObject("userName", userName);
		mv.addObject("app", app_meta);
		mv.addObject("id", id);
		mv.addObject("vehicletypes", vehicleTypes);
		mv.addObject("insvehicleTypes", insvehicleTypes);
		mv.addObject("classifications", classifications);
		mv.addObject("insclassification", insClassification);
		mv.addObject("feetypes", feetypes);
		mv.addObject("type", "renewal");
		if (type.equals("exchange")) {
			mv.addObject("type", "exchange");
		}
		mv.setViewName("renewals/renewapplication");
		return mv;
	}

	@RequestMapping(value = { "/renewApplication" }, method = RequestMethod.POST)
	public ModelAndView applyRenewalpost(@Valid @ModelAttribute("app") AppMeta appmeta, BindingResult result,
			@RequestParam("aid") int appid, @RequestParam("tid") String type) {
		// System.out.println("inside post"+id);
		System.out.println("Renewal Application Post");
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		if (result.hasErrors()) {
			AppMeta app = appservice.getAppMetabyId(appid);
			List<String> vehicleTypes = utilservice.distinctClassification();
			List<String> insvehicleTypes = utilservice.distinctIncCalssification();
			List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(app.getPaymentId().getId());
			mv.addObject("userName", userName);
			mv.addObject("vehicletypes", vehicleTypes);
			mv.addObject("insvehicleTypes", insvehicleTypes);
			mv.addObject("feetypes", feetypes);
			mv.addObject("app", appmeta);

			mv.setViewName("renewals/renewapplication");
			List<FieldError> errors = result.getFieldErrors();
			for (FieldError error : errors) {
				System.out.println(error.getObjectName() + " - " + error.getDefaultMessage());
			}
		} else {
//			AppMeta app=appservice.getAppMetabyId(appid);
//			app.setIsrenewable(0);
//			appservice.SaveApplicationMeta(app);
			appservice.updateIsreuableAsZero(appid);

			Settings settings = adminservice.getsettings();
			appmeta.setType("renewal");
			appmeta.setIsrenewable(1);
			System.out.println(appmeta.getIsrenewable());
			if (settings.getIsApproval() == 0) {
				appmeta.setStatus(3);
			} else {
				appmeta.setStatus(1);
			}
			if (appmeta.getAppmaster().getVehicleId().getChasisNumber() == null) {
				appmeta.getAppmaster().getVehicleId().setChasisNumber("");
			}
			if (appmeta.getAppmaster().getVehicleId().getEngineNumber() == null) {
				appmeta.getAppmaster().getVehicleId().setEngineNumber("");
			}
			if (appmeta.getAppmaster().getVehicleId().getVinNumber() == null) {
				appmeta.getAppmaster().getVehicleId().setVinNumber("");
			}
			if (appmeta.getAppmaster().getVehicleId().getFrameNumber() == null) {
				appmeta.getAppmaster().getVehicleId().setFrameNumber("");
			}
			if (type.equals("exchange")) {
				appmeta.setType("exchange");
			}
			appservice.SaveApplicationMeta(appmeta);
			mv.setViewName("redirect:/application/list/applications");
		}
		return mv;
	}

	@RequestMapping(value = "/cancel", method = RequestMethod.GET)
	public ModelAndView renewalCancelbutton(@RequestParam("plate") String plate) {
		ModelAndView mv = new ModelAndView();
		List<Object[]> veh = searchservice.getDetails(plate,"");
		mv.addObject("searchappend", veh);
		mv.setViewName("search/searchnew");
		return mv;

	}

	@RequestMapping(value = "/check/isvehicleexists", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> isVehicleExistsRenewal(@RequestParam Map<String, String> json) {
		System.out.println("Checking vehicle exists in renewallll...");
		Map<String, String> response = new HashMap<String, String>();
		/*
		 * response.put("vinNumber", json.get("vinNumber"));
		 * response.put("chasisNumber", json.get("chasisNumber"));
		 * response.put("engineNumber", json.get("engineNumber"));
		 */
		String plateno = json.get("plateNumber");
		String[] vehicleexists = { json.get("vinNumber"), json.get("chasisNumber"), json.get("engineNumber"),
				json.get("frameNumber") };
		String[] number = { "Vin Number", "Chasis Number", "Engine Number", "Frame Number" };
		String numberdetail = "";
		String exists = "";
		for (int i = 0; i < vehicleexists.length; i++) {
			if (!vehicleexists[i].equals("")) {
				exists = vehicleexists[i];
				numberdetail = number[i];
			}
		}
		List<AppMeta> getvehicles = appservice.checkDuplicatesRenewalfromApp(json.get("vinNumber"),
				json.get("chasisNumber"), json.get("engineNumber"), json.get("frameNumber"), plateno);
		// int vehicleCount = appservice.checkvehiclecount(json.get("vinNumber"),
		// json.get("chasisNumber"), json.get("engineNumber"));
		System.out.println(" Vehicle Size is :" + getvehicles.size());
		response.put("size", String.valueOf(getvehicles.size()));
		if (getvehicles.size() > 0) {
			response.put("message", "Vehicle Already Exists with " + numberdetail + "-" + exists);
		}
		return response;
	}

	@RequestMapping(value = { "{type}/renewRentals/{id}" }, method = RequestMethod.GET)
	public ModelAndView applyRenewalrentals(@PathVariable int id, @PathVariable("type") String type)
			throws ParseException {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		System.out.println("inside renewal");
		RentalInfo rentalinfo = appservice.ViewRental(id);
		List<AppMeta> appsbyvehicles = appservice
				.getAppByVehicleId(rentalinfo.getVehicleId().stream().mapToInt(i -> i.getId()).toArray());

		Date validuptos = appservice.getEnddate();
		rentalinfo.setEnddate(validuptos);
		ModelAndView modelview = new ModelAndView();
		modelview.addObject("userName", userName);
		modelview.addObject("rentalinfo", rentalinfo);
		modelview.addObject("apps", appsbyvehicles);
		modelview.addObject("type", "renewal");
		modelview.addObject("previd", rentalinfo.getId());
		if (type.equals("transfer")) {
			Date validupto = appservice.getEnddate();

			AppMeta appmeta = new AppMeta();
			appmeta.setEnddate(validupto);

			modelview.addObject("app", appmeta);
			modelview.addObject("type", "transfer");
		}
		modelview.setViewName("renewals/renewrental");
		return modelview;
	}

	@RequestMapping(value = { "/renewal/rentalpermit" }, method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> newRentalPermitPost(@RequestBody RentalInfo rental,
			@RequestParam("ids") int[] vehicleids, int previd) {

		Map<String, String> response = new HashMap<String, String>();

		List<InvoiceInfo> duplicates = invoiceService.checkInvoiceDuplicates(rental.getInvoice().getInvoiceNum());
		if (duplicates.size() > 0) {
			response.put("message", "Invoice Number already exists");
			response.put("status", "0");

		} else {
			List<vehicleInfo> vehicles = appservice.getVehicles(vehicleids);
			rental.setVehicleId(vehicles);
			rental.getInvoice().setType("rental");
			rental.getOwnerId().setIsRentalOwner(1);
			rental.getInvoice().setOwnerDetails(rental.getOwnerId());
			rental.setIsrenewable(1);
			rental.setStatus(4);
			if (String.valueOf(previd).equals("") || String.valueOf(previd).equals(null)) {
				rental.setRenewIds(null);
			} else {
				rental.setRenewIds(String.valueOf(previd));
			}
			rental.setSubmitedDate(new Date());
//		rental.setType("renewal");
			rental.setNoOfVehicles(vehicles.size());
			appservice.saveRental(rental);
			Settings settings = adminservice.getsettings();
			settings.setInvoiceNumber(settings.getInvoiceNumber() + 1);
			adminservice.saveSettings(settings);
			RentalInfo previous = appservice.ViewRental(previd);
			previous.setIsrenewable(0);
			appservice.saveRental(previous);
			response.put("status", "1");
		}
		return response;
	}
}
