package com.nauru.vehicle.controller;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.validation.Valid;

import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.configuration.MediaPath;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.Certificates;
import com.nauru.vehicle.model.FeeTypes;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.model.ownerDetails;
import com.nauru.vehicle.model.vehicleInfo;
import com.nauru.vehicle.repository.AppMetaRepository;
import com.nauru.vehicle.repository.AppMetaRepositoryPage;
import com.nauru.vehicle.repository.RentalInfoRepository;
import com.nauru.vehicle.repository.VehicleInfoRepository;
import com.nauru.vehicle.service.Adminservice;
import com.nauru.vehicle.service.ApplicationService;
import com.nauru.vehicle.service.InvoiceService;
import com.nauru.vehicle.service.PdfGenerator;
import com.nauru.vehicle.service.RentalEditService;
import com.nauru.vehicle.service.UserService;
import com.nauru.vehicle.service.UtilsService;

@Controller
@RequestMapping("/application")
public class ApplicationController {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private AppMetaRepositoryPage AppMetaRepositoryPage;

	@Autowired
	private UtilsService utilservice;

	@Autowired
	private ApplicationService appservice;

	@Autowired
	private PdfGenerator pdfgenerator;

	@Autowired
	private UserService userService;

	@Autowired
	private InvoiceService invoiceservice;

	@Autowired
	private Adminservice adminservice;

	@Autowired
	private VehicleInfoRepository vehiclerepo;

	@Autowired
	private RentalEditService rentalEditService;

	@Autowired
	private AppMetaRepository apprepo;

	@Autowired
	RentalInfoRepository rentalInfoRepository;

	@PersistenceContext
	private EntityManager entitymanager;

	@Autowired
	private ApplicationService applicationService;

	@RequestMapping(value = { "/new" }, method = RequestMethod.GET)
	public ModelAndView newApplication() throws ParseException {

//		DateTimeFormatter dtfS = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//		LocalDate localDateS = LocalDate.now();
//		applicationService.updateExpirity(dtfS.format(localDateS));
//		applicationService.updateRentalExpirityBydate(dtfS.format(localDateS));
//		System.out.println(dtfS.format(localDateS)+"HAIIIIIIIIIIIIIII  Done");

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
		Date validupto = appservice.getEnddate();
		ModelAndView modelview = new ModelAndView();
		AppMeta appmeta = new AppMeta();
		VehicleClassification v1 = new VehicleClassification();
		List<String> regwith = new ArrayList<String>();
		regwith.add("select");
		regwith.add("vinNumber");
		regwith.add("chasisNumber");
		regwith.add("engineNumber");
		regwith.add("frameNumber");
		appmeta.setEnddate(validupto);
		entitymanager.detach(appmeta);

		List<String> allInsClassifications = utilservice.distinctIncCalssification();
		// List<String>
		// allInsClassificationstype=utilservice.getInsDistinctTypeClassification();
		List<String> allClassifications = utilservice.distinctClassification();
		// allclassificationtype=utilservice.getDistinctTypeClassification();
		// modelview.addObject("allclassificationtype", allclassificationtype);
		// modelview.addObject("allInsClassificationstype", allInsClassificationstype);
		// modelview.addObject("validupto",validupto);
		modelview.addObject("userName", userName);
		modelview.addObject("allClassifications", allClassifications);
		modelview.addObject("allInsClassifications", allInsClassifications);
		modelview.addObject("app", appmeta);
		modelview.addObject("appendreg", v1);
		modelview.addObject("appendins", v1);
		modelview.addObject("regwith", regwith);
		modelview.setViewName("application/newapplication");
		return modelview;
	}

	@RequestMapping(value = { "/new" }, method = RequestMethod.POST)
	public ModelAndView PostApplication(@Valid @ModelAttribute("app") AppMeta appmeta, BindingResult result) {
		ModelAndView modelview = new ModelAndView();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String regg = appmeta.getAppmaster().getVehicleId().getRegwith();
		String userName = user.getName() + " " + user.getLastName();
		if (regg.equals("select")) {
			result.rejectValue("appmaster.vehicleId.regwith", "error.app", "Please Select an option");
		}
		if (!regg.equals("select")) {
			if (appmeta.getAppmaster().getVehicleId().getVinNumber().isEmpty()
					&& appmeta.getAppmaster().getVehicleId().getChasisNumber().isEmpty()
					&& appmeta.getAppmaster().getVehicleId().getEngineNumber().isEmpty()
					&& appmeta.getAppmaster().getVehicleId().getFrameNumber().isEmpty()) {
				result.rejectValue("appmaster.vehicleId." + regg + "", "error.app", "Please fill this field");
			}
		}
		// String a1=appmeta.getAppmaster().getVehicleId().getRegwith();
		if (result.hasErrors()) {
			List<String> allInsClassifications = utilservice.distinctIncCalssification();
			List<VehicleClassification> allInsClassificationstype = utilservice
					.getInsDistinctTypeClassification(appmeta.getAppmaster().getVehicleId().getVehicleType());
			List<String> allClassifications = utilservice.distinctClassification();
			List<VehicleClassification> allclassificationtype = utilservice
					.getDistinctTypeClassification(appmeta.getAppmaster().getVehicleId().getReg_vehicleType());
			List<String> regwith = new ArrayList<String>();
			regwith.add("select");
			regwith.add("vinNumber");
			regwith.add("chasisNumber");
			regwith.add("engineNumber");
			regwith.add("frameNumber");
			modelview.addObject("regwith", regwith);
			modelview.addObject("appendreg", allclassificationtype);
			modelview.addObject("appendins", allInsClassificationstype);
			modelview.addObject("allClassifications", allClassifications);
			modelview.addObject("allInsClassifications", allInsClassifications);
			modelview.addObject("userName", userName);
			// modelview.addObject("app", appmeta);
			modelview.setViewName("application/newapplication");

		} else {
			Settings settings = adminservice.getsettings();
			if (settings.getIsApproval() == 0) {
				appmeta.setStatus(3);
			} else {
				appmeta.setStatus(1);
			}
			appmeta.setIsrenewable(1);
			appmeta.setType("newapplication");
			appservice.SaveApplicationMeta(appmeta);
			modelview.setViewName("redirect:/application/list/applications");
		}
		return modelview;
	}

	@RequestMapping(value = "/list/applications", method = RequestMethod.GET)
	public ModelAndView listApplications(
			@PageableDefault(sort = "lastUpdated", direction = Sort.Direction.DESC, size = 20) Pageable pageable,
			@RequestParam(value = "status", required = false, defaultValue = "0") int filterby,
			@RequestParam(value = "type", required = false, defaultValue = "all") String typeBy) {

//		--------Twilio SMS -------
//		SMSService.smsConfique(9, "data from Controller");
//		----------------------

//		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//		LocalDate localDate = LocalDate.now();
//		applicationService.updateExpirity(dtf.format(localDate));
		ModelAndView modelview = new ModelAndView();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		// List<AppMeta> allapplications = (List<AppMeta>)
		// appservice.getAllApplications(pageable);
		if (filterby == 0 && typeBy.equals("all")) {
			Page<AppMeta> allapplications = AppMetaRepositoryPage.findAll(pageable);
			// allapplications.
			modelview.addObject("listapps", allapplications);
		} else if (!typeBy.equals("all") && filterby != 0) {
			if (filterby != 10 && filterby != 11) {
				Page<AppMeta> typePlusfilter = AppMetaRepositoryPage.typebyAndFilter(typeBy, filterby, pageable);
				modelview.addObject("listapps", typePlusfilter);
			} else if (filterby == 10) {
				int expired = 1;
				Page<AppMeta> list = AppMetaRepositoryPage.typebyAndFilterExpired(typeBy, expired, pageable);
				modelview.addObject("listapps", list);
			} else if (filterby == 11) {
				Page<AppMeta> cancelled = AppMetaRepositoryPage.cancelledTypeby(typeBy, pageable);
				modelview.addObject("listapps", cancelled);
			}
		} else if (typeBy.equals("all") && filterby != 0) {
			if (filterby != 10 && filterby != 11) {
				Page<AppMeta> list = AppMetaRepositoryPage.filterby(filterby, pageable);
				modelview.addObject("listapps", list);
			} else if (filterby == 10) {
				int expired = 1;
				Page<AppMeta> list = AppMetaRepositoryPage.filterbyExpired(expired, pageable);
				modelview.addObject("listapps", list);
			} else if (filterby == 11) {
				Page<AppMeta> list = AppMetaRepositoryPage.cancelled(pageable);
				modelview.addObject("listapps", list);
			}

		} else if (!typeBy.equals("all") && filterby == 0) {
			Page<AppMeta> list = AppMetaRepositoryPage.typeby(typeBy, pageable);
			modelview.addObject("listapps", list);
		}

		// Collections.reverse(allapplications);
		logger.info("UserName is in Logger:" + user.getName());
		modelview.addObject("filter", filterby);
		modelview.addObject("type", typeBy);
		modelview.addObject("userName", userName);
		modelview.setViewName("application/listapplications");
		return modelview;
	}

	@RequestMapping(value = "/edit/supervisor/verification/{id}", method = RequestMethod.GET)
	public ModelAndView VerificationbySupervisor(@PathVariable int id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Supervisor Approval by" + auth.getName());
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		AppMeta appmeta = appservice.getAppMetabyId(id);
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<String> insvehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getReg_vehicleType(), "registration");
		List<VehicleClassification> insClassification = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getVehicleType(), "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(appmeta.getPaymentId().getId());
		ModelAndView modelview = new ModelAndView();
		modelview.addObject("userName", userName);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("insvehicleTypes", insvehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("insclassification", insClassification);
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("app", appmeta);
		modelview.setViewName("application/sapproval");
		return modelview;
	}

	@RequestMapping(value = "/edit/supervisor/verification", method = RequestMethod.POST)
	public ModelAndView verificationBySupervisor(@Valid AppMeta appmeta, BindingResult binding) {
		logger.info("Posting values on SuperVisor Verification");
		ModelAndView modelview = new ModelAndView();
		String Vnumber = "";
		String Vnumber1 = "";
		if (binding.hasErrors()) {
			modelview.addObject("app", appmeta);
			modelview.setViewName("application/sapproval");
		} else {
			AppMeta app = appservice.getAppMetabyId(appmeta.getId());
			appmeta.setPaymentId(app.getPaymentId());
			if (appmeta.getSverification() == 1) {
				appmeta.setStatus(7);
			} else {
				appmeta.setStatus(2);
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
			// appmeta.setStatus(2);
			appservice.SaveApplicationMeta(appmeta);
			modelview.setViewName("redirect:/application/list/applications");
		}
		return modelview;
	}

	@RequestMapping(value = "/edit/generate/certificate/{id}", method = RequestMethod.GET)
	public ModelAndView generateCertificate(@PathVariable int id) throws ParseException {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initiated manager Approval by +" + auth.getName());
		AppMeta appmeta = appservice.getAppMetabyId(id);
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		// AppMeta app_meta=appservice.
		/*
		 * int status=6; int countofIssued=appservice.countofIssued(status);
		 * System.out.println("count of applications issued:::"+countofIssued);
		 */
		Settings settings = adminservice.getsettings();
//		-------jeen for policy year -------------
		String invoiceYear = settings.getPolicyYear();
		SimpleDateFormat dt = new SimpleDateFormat("yyyy");
		Date dates = dt.parse(invoiceYear);
		SimpleDateFormat dt1s = new SimpleDateFormat("yy");
		Long policyNumCount = settings.getPolicyNumber() + 1;
		String counts = String.format("%04d", policyNumCount);
		DateFormat dateFormat = new SimpleDateFormat("yyyy");
		Date date = new Date();
		String policyYear = dateFormat.format(date);
		String policy_format = "DOT/CTP/";
		rentalEditService.updateSettingsPolicyYear(policyYear);
		String policyNumber = null;
		if (appmeta.getIsOldRecord() == 1) {
			policyNumber = appmeta.getPolicyNumber();
		} else {
//			policyNumber = policy_format + "" + dateFormat.format(date) + "-" + counts;
			policyNumber = policy_format + "" + dt1s.format(dates) + "-" + counts;
		}
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<String> insvehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> insClassification = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getVehicleType(), "insurance");
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getReg_vehicleType(), "registration");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(appmeta.getPaymentId().getId());
		ModelAndView modelview = new ModelAndView();
		modelview.addObject("userName", userName);
		modelview.addObject("insvehicleTypes", insvehicleTypes);
		modelview.addObject("insclassification", insClassification);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("feetypes", feetypes);
		appmeta.setPolicyNumber(policyNumber);
		modelview.addObject("app", appmeta);
		modelview.setViewName("application/genCertificate");
		return modelview;
	}

	@RequestMapping(value = "/edit/generate/oldcertificate/{id}", method = RequestMethod.GET)
	public ModelAndView generateOldCertificate(@PathVariable int id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initiated manager Approval by +" + auth.getName());
		AppMeta appmeta = appservice.getAppMetabyId(id);
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		String policyNumber = appmeta.getPolicyNumber();
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<String> insvehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> insClassification = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getVehicleType(), "insurance");
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getReg_vehicleType(), "registration");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(appmeta.getPaymentId().getId());
		ModelAndView modelview = new ModelAndView();
		modelview.addObject("userName", userName);
		modelview.addObject("insvehicleTypes", insvehicleTypes);
		modelview.addObject("insclassification", insClassification);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("feetypes", feetypes);
		appmeta.setPolicyNumber(policyNumber);
		modelview.addObject("app", appmeta);
		modelview.setViewName("application/genCertificate");
		return modelview;
	}

	@RequestMapping(value = "/edit/manager/approval/{id}", method = RequestMethod.GET)
	public ModelAndView ManagerApproval(@PathVariable int id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		logger.info("Initated Manager Approval by" + auth.getName());
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		AppMeta appmeta = appservice.getAppMetabyId(id);
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getReg_vehicleType(), "registration");
		List<String> insvehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> insClassification = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getVehicleType(), "insurance");

		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(appmeta.getPaymentId().getId());
		ModelAndView modelview = new ModelAndView();
		modelview.addObject("userName", userName);
		modelview.addObject("insvehicleTypes", insvehicleTypes);
		modelview.addObject("insclassification", insClassification);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("app", appmeta);
		modelview.setViewName("application/mapproval");
		return modelview;
	}

	@RequestMapping(value = "/edit/manager/approval", method = RequestMethod.POST)
	public ModelAndView managerApproval(@Valid AppMeta appmeta, BindingResult binding) {
		logger.info("Posting values on Manager Approval");
		ModelAndView modelview = new ModelAndView();
		if (binding.hasErrors()) {
			modelview.addObject("app", appmeta);
			modelview.setViewName("application/mapproval");
		} else {
			AppMeta app = appservice.getAppMetabyId(appmeta.getId());
			appmeta.setPaymentId(app.getPaymentId());
			if (appmeta.getMapproval() == 1) {
				appmeta.setStatus(7);
			} else {
				appmeta.setStatus(3);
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
			// appmeta.setStatus(3);//generate invoice
			appservice.SaveApplicationMeta(appmeta);
			modelview.setViewName("redirect:/application/list/applications");
		}
		return modelview;
	}

	@RequestMapping(value = "/edit/generate/certificate", method = RequestMethod.POST)
	public ModelAndView postgenerateCertificate(@Valid AppMeta appmeta, BindingResult binding) {
		logger.info("Posting values on SuperVisor Verification");
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		ModelAndView modelview = new ModelAndView();
		if (binding.hasErrors()) {
			modelview.addObject("app", appmeta);
			modelview.setViewName("application/genCertificate");
		} else {
			AppMeta app = appservice.getAppMetabyId(appmeta.getId());
			appmeta.setIsrenewable(app.getIsrenewable());
			appmeta.setOfficerId(uid);
			appmeta.setPaymentId(app.getPaymentId());
			appmeta.setCertificateId(app.getCertificateId());
			appmeta.setStartDate(app.getStartDate());
			appmeta.setEnddate(app.getEnddate());
			appmeta.setStatus(6);// issued
			// appmeta.setIsrenewable(1);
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
			appservice.SaveApplicationMeta(appmeta);
			Settings settings = adminservice.getsettings();
			if (appmeta.getIsOldRecord() == 0) {

				settings.setPolicyNumber(settings.getPolicyNumber() + 1);
				adminservice.saveSettings(settings);
			}
			modelview.setViewName("redirect:/application/list/applications");
		}
		return modelview;
	}

	/*
	 * @RequestMapping(value="/prepare/certificate", method = RequestMethod.POST)
	 * public @ResponseBody Map<String, String> prepareInvoiceTemplate(@RequestParam
	 * Map<String, String> json){ System.out.println("Id is :"+json.get("app_id"));
	 * int app_id = Integer.getInteger(json.get("app_id"));
	 * System.out.println("Register Number is :"+json.get("registerNumber"));
	 * Map<String, String> response = new HashMap<String,String>(); AppMeta appmeta
	 * = appservice.getAppMetabyId(app_id); VehicleClassification classification =
	 * utilservice.getClassificationbyId(Long.parseLong(appmeta.getAppmaster().
	 * getVehicleId().getReg_classification())); String
	 * Table="<p class=\"contents\">This is to certify that the application for registration of motor vehicle by <span><b>"
	 * + appmeta.getAppmaster().getOwnerId().getName()
	 * +"</b></span> has been sighted and the said vehicle \n" +
	 * "                <span><b>"+json.get("registerNumber")+" / "+classification.
	 * getVehicleType().replaceAll(" ",
	 * "")+" - "+classification.getClassification().replaceAll("\\s+",
	 * "")+" / "+appmeta.getAppmaster().getVehicleId().getVehicleMake()+" / "
	 * +appmeta.getAppmaster().getVehicleId().getVehicleModel()+" / "+appmeta.
	 * getAppmaster().getVehicleId().getYearOfManufacture()+" / "+appmeta.
	 * getAppmaster().getVehicleId().getColor()+" / "+appmeta.getAppmaster().
	 * getVehicleId().getFuelType()+" / "+appmeta.getAppmaster().getVehicleId().
	 * getVinNumber() +" / "+
	 * appmeta.getAppmaster().getVehicleId().getEngineNumber()+" / "+appmeta.
	 * getAppmaster().getVehicleId().getChasisNumber()
	 * +"</b></span> has received a Certificate of Roadworthiness from the department of Transport and complies with the requirement of the Motor Traffic Act 1937 and its regulations.</p>\n"
	 * ; response.put("table", Table); return response;
	 * 
	 * }
	 */

	@RequestMapping(value = "/view/{id}", method = RequestMethod.GET)
	public ModelAndView viewApplication(@PathVariable int id,
			@RequestParam(value = "search", required = false, defaultValue = "0") String search) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		// logger.info("Initated Manager Approval by"+auth.getName());
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		AppMeta appmeta = appservice.getAppMetabyId(id);
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<VehicleClassification> classifications = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getReg_vehicleType(), "registration");
		List<String> insvehicleTypes = utilservice.distinctIncCalssification();
		List<VehicleClassification> insClassification = utilservice
				.getClassificationbyType(appmeta.getAppmaster().getVehicleId().getVehicleType(), "insurance");
		InvoiceInfo invoiceInfo = invoiceservice.getInvoiceInfo(Long.parseLong(appmeta.getInvoiceId() + ""));
		Settings settings = adminservice.getsettings();
		int approval = settings.getIsApproval();
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(appmeta.getPaymentId().getId());
		ModelAndView modelview = new ModelAndView();
		if (search.equals("search")) {
			modelview.addObject("SearchModeON", "SearchModeON");
		}

//		if(appmeta.getType().equals("exchange")) {
//			modelview.addObject("type", "exchange");
//			}
		modelview.addObject("userName", userName);
		modelview.addObject("settings", settings);
		modelview.addObject("insvehicleTypes", insvehicleTypes);
		modelview.addObject("insclassification", insClassification);
		modelview.addObject("vehicletypes", vehicleTypes);
		modelview.addObject("classifications", classifications);
		modelview.addObject("feetypes", feetypes);
		modelview.addObject("app", appmeta);
		modelview.addObject("invoice", invoiceInfo);
		modelview.setViewName("application/view");
		return modelview;

	}

	@RequestMapping(value = "/prepare/certificate", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> prepareInvoiceTemplate(@RequestParam Map<String, String> json) {
		Long app_id = new Long(json.get("app_id"));
		// List<AppMeta>
		// getpolicyNumber=appservice.checkPolicyNumberDuplicates(json.get("policyNumber"));
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String officer_name = user.getName() + " " + user.getLastName();
		String designation = user.getDesignation();
		String sign = user.getSignature();
		String Vnumber = "";
		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
		Map<String, String> response = new HashMap<String, String>();
		AppMeta appmeta = appservice.getAppMetabyId(Integer.parseInt(json.get("app_id")));
		if (appmeta.getIsOldRecord() != 1) {
			Date now = new Date();
			Date validupto;
			try {
				validupto = appservice.getEnddate();
				appmeta.setStartDate(now);
				appmeta.setEnddate(validupto);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		// appmeta = appservice.getAppMetabyId(Integer.parseInt(json.get("app_id")));
		String[] regwith = { appmeta.getAppmaster().getVehicleId().getChasisNumber(),
				appmeta.getAppmaster().getVehicleId().getVinNumber(),
				appmeta.getAppmaster().getVehicleId().getFrameNumber(),
				appmeta.getAppmaster().getVehicleId().getEngineNumber() };
		for (int i = 0; i < regwith.length; i++) {
			if (!regwith[i].equals("")) {
				Vnumber = regwith[i];
			}
		}
		// RegistrationMeta rMeta =
		// registrationservice.getRegistrationMetabyId(app_id);json.get("registerNumber")
		VehicleClassification classification = utilservice
				.getClassificationbyId(Long.parseLong(appmeta.getAppmaster().getVehicleId().getReg_classification()));
		String Table = "<p class=\"contents\">This is to certify that the application for registration of motor vehicle by <span><b>"
				+ appmeta.getOwnerId().getName() + "</b>" + "<span><b> / " + appmeta.getOwnerId().getAddress()
				+ "</b></span>" + "</span> has been sighted and the said vehicle \n" + " <span><b>"
				+ appmeta.getAppmaster().getVehicleId().getPlateNumber() + " / "
				+ classification.getVehicleType().replaceAll(" ", "") + " - "
				+ classification.getClassification().replaceAll("\\s+", "") + " / "
				+ appmeta.getAppmaster().getVehicleId().getVehicleMake() + " / "
				+ appmeta.getAppmaster().getVehicleId().getVehicleModel() + " / "
				+ appmeta.getAppmaster().getVehicleId().getYearOfManufacture() + " / "
				+ appmeta.getAppmaster().getVehicleId().getColor() + " / "
				+ appmeta.getAppmaster().getVehicleId().getFuelType() + " / " + Vnumber + "</b>"
				+ "</span> has received a Certificate of Roadworthiness from the department of Transport "
				+ "and complies with the requirement of the Motor Traffic Act 1937 and its regulations." + "</p>\n"
				+ "<div class=\"sign\">" + " <img src=\"/sign/" + user.getSignature() + "\">"
				+ "<h4><strong  >Signature of the REGISTRAR</strong></h4></div><br>"
				+ "<div class=\"details\"><label>Name : </label><span> " + officer_name + "</span>"
				+ "<br><label>Designation : </label><span> " + designation + "</span><br><label>"
				+ "Dated : </label><span>" + dt1.format(appmeta.getStartDate()) + "</span><br></div>";// https://www.santoshsrinivas.com/content/images/2016/12/santosh-self-attestation-signature.png
		/*
		 * response.put("size", String.valueOf(getpolicyNumber.size()));
		 * if(getpolicyNumber.size() > 0) {
		 * 
		 * response.put("message", "Re-generate Policy Number"); }
		 */
		response.put("table", Table);
		return response;
	}

	@RequestMapping(value = "/insurance/prepare/certificate", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> prepareInsuranceCertificate(@RequestParam Map<String, String> json) {
		Long app_id = new Long(json.get("app_id"));
		Long classiId = new Long(json.get("classiId"));
		// boolean policyNumberExists=appservice.
		// List<AppMeta>
		// getpolicyNumber=appservice.checkPolicyNumberDuplicates(json.get("policyNumber"));
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		Map<String, String> response = new HashMap<String, String>();
		// InsuranceMeta insuranceMeta=insuranceService.getInsuranceMetabyId(app_id);
		AppMeta appmeta = appservice.getAppMetabyId(Integer.parseInt(json.get("app_id")));
		Long invoice_id = Long.valueOf(appmeta.getInvoiceId());
//		Long invoice_id = Long.valueOf(appmeta.getInvoiceId().getId());
		InvoiceInfo inv_id = invoiceservice.getInvoiceInfo(invoice_id);
		String RecptNumber = (inv_id == null || inv_id.getReceiptNum().equals("")) ? "-" : inv_id.getReceiptNum();
		String classification = utilservice.classificationNamebyId(Long.parseLong(json.get("classiId")));
		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
		// String startdate=dt1.format(appmeta.getStartDate());
		// String startdat22=appmeta.getStartDate().toString();
		double total_amount = 0.0;
		total_amount = appmeta.getPaymentId().getInspremium();
		String eng_size = appmeta.getAppmaster().getVehicleId().getEngineSize();
		String VnumberCert = "";
		String VnumberCertLabel = "";
		String[] Vnumber = { appmeta.getAppmaster().getVehicleId().getVinNumber(),
				appmeta.getAppmaster().getVehicleId().getChasisNumber(),
				appmeta.getAppmaster().getVehicleId().getFrameNumber(),
				appmeta.getAppmaster().getVehicleId().getEngineNumber() };
		String[] VnumberLabel = { "Vin Number", "Chasis Number", "Frame Number", "Engine Number" };
		for (int i = 0; i < Vnumber.length; i++) {
			if (!Vnumber[i].equals("")) {
				VnumberCert = Vnumber[i];
				VnumberCertLabel = VnumberLabel[i];
			}
		}

		String Table = "<div class=\"pdf_page_first\" style=\"\">" + "<div  class=\"col-xs-12 col-sm-12 \">\n"
				+ "                  <strong>1.POLICY NO:-<span>" + json.get("policyNumber") + "</span> </strong><br>\n"
				+ "                    <strong>2.Description of the vehicle</strong><br>\n" + "                </div>\n"
				+ " <div class=\"row form-group\">\n" + "		<div class=\"col-sm-12\">"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >MAKE & MODEL</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-5\">\n"
				+ "           	<div class=\"box\" >" + appmeta.getAppmaster().getVehicleId().getVehicleMake() + " "
				+ appmeta.getAppmaster().getVehicleId().getVehicleModel() + "</div>\n" + "           </div>\n"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "               <label class=\"control-label\" >BODY TYPE</label>\n" + "			</div>"
				+ "           <div class=\"col-xs-4 col-sm-3\">\n" + "                <div class=\"box\">"
				+ appmeta.getAppmaster().getVehicleId().getBodyType() + "</div>\n" + "           </div>\n"
				+ "   	 </div>\n" + " </div><br><br>" + " <div class=\"row form-group\">\n"
				+ "		<div class=\"col-sm-12\">" + "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >" + VnumberCertLabel + "</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-5\">\n"
				+ "                <div class=\"box\">" + VnumberCert + " </div>\n" + "           </div>\n"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >YEAR OF MANUFACTURE</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-3\">\n"
				+ "                <div class=\"box\">" + appmeta.getAppmaster().getVehicleId().getYearOfManufacture()
				+ "</div>\n" + "        	</div>\n" + "		</div>" + " </div>"
				+ " <div class=\"row form-group\">\n" + "		<div class=\"col-sm-12\">"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >VEHICLE CLASS</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-5\">\n"
				+ "                <div class=\"box\">" + classification + " </div>\n" + "           </div>\n"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >NUMBER PLATE ISSUED</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-3\">\n"
				+ "                <div class=\"box\">" + appmeta.getAppmaster().getVehicleId().getPlateNumber()
				+ "</div>\n" + "        	</div>\n" + "		</div>" + " </div><br>"
				+ " <div class=\"row form-group\">\n" + "		<div class=\"col-sm-12\">"
				+ "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\"control-label\" >ENGINE SIZE</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-5\">\n"
				+ "                 <div class=\"box\" style=\"height:25px!important;\">" + eng_size + " </div>\n"
				+ "           </div>\n" + "			<div class=\"col-xs-2 col-sm-2\">"
				+ "                            <label class=\" control-label\" >VEHICLE PURPOSE</label>\n"
				+ "			</div>" + "           <div class=\"col-xs-4 col-sm-3\">\n"
				+ "                <div class=\"box\">" + appmeta.getAppmaster().getVehicleId().getVehiclePurpose()
				+ "</div>\n" + "        	</div>\n" + "		</div>" + " </div>" + "<strong>3.</strong>\n"
				+ "                        <table class=\"table table-condensed table-responsive table-bordered dark test\">\n"
				+ "                            <tr>\n"
				+ "                                <td class=\" \">NAME OF OWNER/ ORGANIZATION</td>\n"
				+ "                                <td>" + appmeta.getOwnerId().getName() + "</td>\n"
				+ "                            </tr>\n" + "                            <tr>\n"
				+ "                                <td>ADDRESS</td>\n" + "                                <td>"
				+ appmeta.getOwnerId().getAddress() + "</td>\n" + "                            </tr>\n"
				+ "                            <tr>\n" + "                                <td>CONTACT NUMBER</td>\n"
				+ "                                <td>" + appmeta.getOwnerId().getPhoneNumber() + "</td>\n"
				+ "                            </tr>\n" + "                        </table>\n"
				+ " 	<div class=\"row form-group\">\n"
				+ "                            <label class=\"col-xs-4 col-sm-4 control-label\" >PERIOD OF INSURANCE:-FROM </label>\n"
				+ "                            <div class=\"col-xs-3 col-sm-3\">\n"
				+ "                                <div class=\"box insurance\" style=\"margin-left:-18%\">"
				+ dt1.format(appmeta.getStartDate()) + "</div>\n" + "                            </div>\n"
				+ "			<div class=\"col-xs-1 col-sm-1\">"
				+ "                            <label class=\" control-label too\" >TO</label>\n"
				+ "        	</div>\n" + "                            <div class=\"col-xs-3 col-sm-3\">\n"
				+ "                                <div class=\"box to\">" + dt1.format(appmeta.getEnddate())
				+ "</div>\n" + "                            </div>\n"
				+ "                            <label class=\"col-xs-1 col-sm-1 control-label time\"></label>\n"
				+ "                        (5.00 PM)</div>\n"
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
				+ "                                <div class=\"box pDate\">" + dt1.format(appmeta.getStartDate())
				+ "</div>\n" + "                            </div>\n"
				+ "                            <label class=\"col-xs-1 col-sm-1 receipt control-label\" >RECEIPT NO</label>\n"
				+ "                            <div class=\"col-xs-2 col-sm-2\">\n"
				+ "                                <div class=\"box rNum\">" + RecptNumber + "</div>\n"
				+ "                            </div>\n"
				+ "                            <label class=\"col-xs-2 col-sm-2 control-label signedBy\" >Signed By</label>\n"
				+ "                            </div>\n"
				+ "                            <div class=\"col-xs-2 col-sm-2\">\n"
				+ "                                <div class=\"boxSign\">" +

				" 									<img width=\"140px\" height=\"95px\" src=\"/sign/"
				+ user.getSignature() + "\">" +

				"								 </div>\n" + "                            </div>\n"
				+ "                        </div>" + "</div>\n"
//				-----------------------------------------jeen--------------------------------------------------

				+ "<div style=\"\"><table style=\" border: none;\">\n" + "	 \n"
				+ "	 <tr style=\" font-size: small; text-align: justify; border: none;\">\n"
				+ "	 <td style=\"padding: 10px; border: none;\">\n"
				+ "	 <div class=\"\" style=\"margin-bottom: 100px;\">\n" + "            <div class=\"\">\n"
				+ "                <div class=\"col-12\">\n" + "                    <h6><b>\n"
				+ "                        6. WHAT YOU ARE INSURED FOR?\n" + "                 </b>   </h6>\n"
				+ "                </div>\n" + "                <div class=\"col-12\">\n"
				+ "                 <p>   We will indemnify You in respect of:</p>\n" + "                </div>\n"
				+ "                <div class=\"col-12 \">\n"
				+ "              <p>      All liability specified in the Act incurred in respect of the death of or bodily injury\n"
				+ "                    to any persons caused by or arising out of the use of the vehicle on a public road\n"
				+ "                    in Nauru during the period of insurance. We will indemnify you for the use of the\n"
				+ "                    motor vehicle for only one of the following purposes and class of vehicle as shown\n"
				+ "                    above in the policy. The vehicle must not be used for any other purposes unless\n"
				+ "                    the Policy is endorsed and extra premium (if any) paid.\n"
				+ "                    Subject always to the Terms and Conditions of the Policy.</p>\n"
				+ "                </div>\n" + "                <div class=\"col-12 \">\n"
				+ "                    <h6><b>\n"
				+ "                        7. PERSONS OR CLASSES OF PERSONS ENTITLED TO DRIVE AND INSURED UNDER\n"
				+ "                 </b>   </h5>\n" + "                </div>\n"
				+ "                <div class=\"col-12\">\n"
				+ "                  <p> <h6> <b>THIS POLICY.</b></h6></p>\n"
				+ "                    <p>(a) The Owner; and</p>\n"
				+ "                    <p class=\"\">(b) Any person who is driving with the Owner’s consent:</p>\n"
				+ "                </div>\n" + "                <div class=\"col-12 \">\n"
				+ "                    Provided that the person driving holds a driving license permitting him to drive a\n"
				+ "                    vehicle for every purpose for which the use of the above vehicle is limited under\n"
				+ "                    paragraph 6 above or at any time within the period of thirty days immediately prior\n"
				+ "                    to the time of driving has held such a driving license and is not disqualified from\n"
				+ "                    holding or obtaining such license.\n" + "                </div>\n"
				+ "                <div class=\"col-12\">\n" + "                    <h6><b>8. EXCLUSIONS</b></h6>\n"
				+ "                    <p>\n" + "                        <b>This Policy does not cover:</b>\n"
				+ "                    </p>\n" + "                </div>\n" + "                <div class=\"col-12\">\n"
				+ "                    <p style=\"\">\n" + "                        <b>(a)</b>\n"
				+ "                        in the case of a passenger carried for hire or reward in a passenger\n"
				+ "                        vehicle, liability in respect of death or bodily injury related to being\n"
				+ "                        carried in or upon or entering or getting on to or alighting from the\n"
				+ "                        vehicle at the time of the occurrence of the event out of which the\n"
				+ "                        claim arise; or\n" + "                    </p>\n"
				+ "                    <p style=\"\">\n" + "                        <b>(c)</b>\n"
				+ "                        in the case of a relative of the person using the vehicle at the time\n"
				+ "                        with the person so using the vehicle as a member of his family,\n"
				+ "                        liability in respect of the death of or injury; or\n"
				+ "                    </p>\n" + "                    <p style=\"\">\n"
				+ "                        <b>(d)</b>any contractual liability.\n" + "                    </p>\n"
				+ "                </div>\n"
				+ "                <div class=\"col-12 \"><h6><p><b>9. RESTRICTIONS</b></p></h6>\n"
				+ "                    <p>\n" + "<b><u>\n"
				+ "                               <h6> NOTE THAT RESTRICTIONS IMPOSED IN</h6>\n"
				+ "                            </u>\n" + "                        </b>\n"
				+ "                        Sections 5, 6 and 12 of the Act applies to\n"
				+ "                        this Policy.\n" + "                    </p>\n"
				+ "                    <div style=\"display: flex;\n" + "\"class=\"\">\n"
				+ "                        <div class=\"col-2\"><p>1.</p></div>\n"
				+ "                        <div class=\"col-10 \"><p>Section 5 of the Act: Certain conditions of policies\n"
				+ "                            to be of no effect\n"
				+ "                            Any condition in a Policy issued for the purposes of this Act, providing\n"
				+ "                            that no liability shall arise under the policy or that any liability so\n"
				+ "                            arising shall cease, in the event of some specified thing being done\n"
				+ "                            or omitted to be done after the happening of the event giving rise to\n"
				+ "                            a claim under the policy, shall be of no effect in connection with such\n"
				+ "                            liabilities as are required to be covered under this Act:\n"
				+ "                            Provided that nothing in this Act shall be so construed as to render\n"
				+ "                            void any provision in a policy requiring the person insured to repay\n"
				+ "                            to the insurance company any sums which the insurer may have\n"
				+ "                            become liable to pay under the Policy and which have been applied\n"
				+ "                            to the satisfaction of the claims of the third parties.</p>\n"
				+ "                        </div>\n" + "                    </div>\n" + "                </div>"
				+ "                <div class=\"col-12 \">\n"
				+ "                    <div class=\"\" style=\"display: flex;\n" + "\">\n"
				+ "                        <div class=\"col-2\"><p>2.</p></div>\n"
				+ "                        <div class=\"col-10\">\n" +

				"                     <p>       Section 6 of the Act: Avoidance of restrictions on the scope of\n"
				+ "                            policies covering third party risks\n"
				+ "                            Where a certificate of insurance has been delivered under the\n"
				+ "                            provisions of Section 2 (7) of this Act to the person by whom the\n"
				+ "                            policy has been effected, so much of the policy as purports to restrict\n"
				+ "                            the insurance of the person insured thereby in respect of any of the\n"
				+ "                            following matters:\n" +

				"                    </p>    </div>\n" + "                    </div>\n"
				+ "                    <div class=\"\">\n" + "                        <div class=\"col-2\"></div>\n"
				+ "                        <div class=\"col-10\">\n" + "                            <p>\n"
				+ "                                <b>(a)</b>\n"
				+ "                                The age of physical or mental condition of persons driving the\n"
				+ "                                motor vehicle; or\n" + "                            </p>\n"
				+ "                            <p>\n" + "                                <b>(b)</b>\n"
				+ "                                The condition of the motor vehicle; or\n"
				+ "                            </p>\n" + "                            <p>\n"
				+ "                                <b>(c)</b>\n"
				+ "                                The number of persons that the motor vehicle carries: or\n"
				+ "                            </p>\n" + "                            <p>\n"
				+ "                                <b>(d)</b>The weight or physical characteristics of the goods that the motor\n"
				+ "                                vehicle carries; or\n" + "                            </p>\n"
				+ "                            <p>\n" + "                                <b>(e)</b>\n"
				+ "                                The times at which or the areas within which the motor vehicle is\n"
				+ "                                used; or\n" + "                            </p>\n"
				+ "                            <p>\n" + "                                <b>(f)</b>\n"
				+ "                                The horse power or value of the motor vehicle; or\n"
				+ "                            </p>\n" + "                        </div>\n"
				+ "                    </div>\n" + "                </div>\n" + "            </div>\n"
				+ "        </div></td>\n" + "	 <td style=\" border: none; padding: 10px;\">\n"
				+ "	 <div class=\"\" style=\"\">\n" + "            <div class=\"\">\n"
				+ "                <div class=\"col-2\"></div>\n" + "                <div class=\"col-10 \">\n"
				+ "                    <p>\n" + "                        <b>(g)</b>\n"
				+ "                        The carrying on the motor vehicle of any particular apparatus; or\n"
				+ "                    </p>\n" + "                    <p>\n"
				+ "                        <b>(h)</b>The carrying on the motor vehicle of any particular means of\n"
				+ "                        identification other than any means of identification required to be\n"
				+ "                        carried under the provisions of the Act shall, in respect of such\n"
				+ "                        liabilities are as required to be covered under the Act, to be of no\n"
				+ "                        effect:\n" + "                    </p>\n" + "                </div>\n"
				+ "                <div class=\"col-12 mt-1 \">\n" + "                    <p>\n"
				+ "                        Provided that nothing in this section shall require an DOT to pay any\n"
				+ "                        sum in respect of the liability of any person otherwise than in or\n"
				+ "                        towards the discharge of that liability and any sum paid by DOT in or\n"
				+ "                        towards the discharge of the liability of any person which is covered\n"
				+ "                        by the policy by virtue of this section shall be recoverable by DOT\n"
				+ "                        from that person.\n" + "                    </p>\n"
				+ "                </div>\n" + "                <div class=\"col-12 mt-2 \">\n"
				+ "                    <p>Section 12 of the Act:\n" + "                        <b>\n"
				+ "                            <u>Owners to give insurance company notice of all accidents\n"
				+ "                                affecting motor vehicles and of consequent actions.\n"
				+ "                            </u>\n" + "                        </b>\n" + "                    </p>\n"
				+ "                </div>\n" + "            </div>\n" + "            <div style=\"\" class=\"\">\n"
//				+ "                <div class=\"col-2\"><p>(1)</p></div>\n"
				+ "                <div class=\"col-10 \"><p>\n"
				+ "                  (1)&nbsp;&nbsp;&nbsp; On the happening of any accident affecting a motor vehicle and\n"
				+ "                    resulting in the death of a or personal injury to any person, it shall be\n"
				+ "                    the duty of the owner, immediately after such accident, or, if the\n"
				+ "                    owner was not using the motor vehicle at the time of the accident, it\n"
				+ "                    shall be the duty of the person who was so using the vehicle,\n"
				+ "                    immediately after the accident, and of the owner, as soon as he first\n"
				+ "                    becomes aware of the accident, to notify the insurance company of\n"
				+ "                    the fact of the accident, with particulars as to the date, nature and\n"
				+ "                    circumstances, and to give all such other information and to take all\n"
				+ "                    such steps as DOT may reasonably require in relation to, whether or\n"
				+ "                    not any claims have actually been made against the owner or such\n"
				+ "                    other person on account of such accident.</p>\n" + "                </div>\n"
				+ "            </div>\n" + "            <div style=\"\" class=\"\">\n"
//				+ "                <div class=\"col-2\"><p>(2)</p></div>\n"
				+ "                <div class=\"col-10 \"><p>\n"
				+ "                  (2) &nbsp;&nbsp;&nbsp; Notice of every claim or action brought against the owner or made\n"
				+ "                    or brought against any other person who was using the vehicle at the\n"
				+ "                    time on account of any such accident shall be immediately given to\n"
				+ "                    DOT with such particulars as such company may require, in the\n"
				+ "                    former case, by the owner and, in the latter case, by such other\n"
				+ "                    person and, where he has knowledge of claim or action also by the\n"
				+ "                    owner.</p>\n" + "                </div>\n" + "            </div>\n"
				+ "            <div style=\"\" class=\"\">\n"
//				+ "                <div class=\"col-2\"><p>(3)</p></div>\n"
				+ "                <div class=\"col-10 \">\n"
				+ "               <p>  (3) &nbsp;&nbsp; &nbsp; Neither the owner nor any other person shall, without the written\n"
				+ "                    consent of DOT, enter-upon or incur the expense of litigation as to\n"
				+ "                    any matter or thing in respect of which he is indemnified by a\n"
				+ "                    contract of insurance under this Act, nor shall he, without such\n"
				+ "                    consent, make any offer, promise, payment, or settlement, or any\n"
				+ "                    admission of liability as to any such matter.</p>\n" + "                </div>\n"
				+ "            </div>\n" + "            <div style=\"\" class=\"\">\n"
//				+ "                <div class=\"col-2\"><p>(4)</p></div>\n"
				+ "                <div class=\"col-10 \">\n"
				+ "               <p>  (4)&nbsp;&nbsp; &nbsp; If the owner or such other person fails to give any notice or otherwise\n"
				+ "                    fails to comply with the requirements of this section in respect of any\n"
				+ "                    matter, DOT shall be entitled to recover from him as a debt due to it\n"
				+ "                    an amount, equal to the total amount including costs, paid by DOT in\n"
				+ "                    respect of any claim in relation to such matter.</p>\n"
				+ " <p>  <h6><b>10. VEHICLE USE</b></h6></p>\n" + "                <div class=\"col-12\">\n"
				+ "                 	<p>The person insured shall not use the vehicle nor shall the owner permit or allow\n"
				+ "                   	 any person to use the vehicle </p>\n" + "                </div>\n"
				+ "                <div class=\"col-12 \">\n"
				+ "                  <p>  (a) whilst such vehicle is in an unsafe condition,</p>\n"
				+ "                </div>\n" + "                <div class=\"col-12 \">\n"
				+ "                 <p>   (b) to convey any load in excess of that of which it is constructed,</p>\n"
				+ "                </div>\n" + "                <div class=\"col-12 \"><p>\n"
				+ "                    (c) to carry passengers for the hire or reward or in pursuance of a contract of\n"
				+ "                    employment in contravention of the licence issued for the vehicle described\n"
				+ "                    herein.</p>\n" + "                </div>\n" + "                </div>\n"
				+ "  </div>\n" + "             <div>\n" + "                <div class=\"col-12 \"><p>\n"
				+ "                    (d) while any such persons as aforesaid,</p>\n" + "                </div>\n"
				+ "                <div class=\"col-12\">\n" + "                    <div class=\"\">\n"
				+ "                        <div class=\"col-2\"></div>\n"
				+ "                        <div class=\"col-10\">\n" + "                            <p>\n"
				+ "                                i) is under the influence of intoxicating liquor, or\n"
				+ "                            </p>\n" + "                            <p>\n"
				+ "                                ii) is as result of age or some physical or mental condition rendered\n"
				+ "                                incapable of driving such vehicle with safety.\n"
				+ "                            </p>\n" + "                        </div>\n"
				+ "                    </div>\n" + "                </div>\n" + "              </div>\n"
				+ "            <div class=\" mt-2\">\n"

				+ "                <div class=\"col-12\">\n" + "                    <h6><b>\n"
				+ "                        11. CANCELLATION AND VARIATION\n" + "             </b>   </h6>    \n"
				+ "                </div>\n" + "                <div class=\"col-12 mt-1 \">\n"
				+ "                    We may, at any time by giving 14 days written notice to you cancel this Policy.\n"
				+ "                    Notice of cancellation may be delivered personally or posted to You at the address\n"
				+ "                    shown within the Policy Description. After cancellation as aforesaid, we will, on\n"
				+ "                    delivery of the Policy schedule to us, refund the unexpired premium, calculated on\n"
				+ "                    a pro-rata basis.\n" + "                </div>\n"
				+ "                <div class=\"col-12\">\n" + "                  <h6> <b> 12. PROPOSAL</b></h6> \n"
				+ "                    <p class=\"mt-1\">\n"
				+ "                        The statements and answers in the proposal form or any other written submission\n"
				+ "                        provided by You or on Your behalf prior to the original inception date or each\n"
				+ "                        subsequent renewal date must be truthful.\n" + "                    </p>\n"
				+ "                </div>\n" + "            </div>\n" + "        </div></td>\n"

				+ "" + "	 </tr>\n"
				+ "<tr style=\" border: none;\"><td style=\" border: none; \" colspan=\"2\"><div><h5><b>NOTE:-THIS PAGE FORMS PART OF THECOMPULSORY THIRD PARTY INSURANCE POLICY</b></h5></div></td></tr>\n"
				+ "	 </table>" +

				"</div>";
		/*
		 * response.put("size", String.valueOf(getpolicyNumber.size()));
		 * if(getpolicyNumber.size() > 0) {
		 * 
		 * response.put("message", "Re-generate Policy Number"); }
		 */
		response.put("table", Table);
		return response;
	}

	@RequestMapping(value = "/save/certificates", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> saveCertificates(@RequestParam Map<String, String> json) {

		Map<String, String> response = new HashMap<String, String>();
		response.put("type", json.get("type"));
		try {
			AppMeta appmeta = appservice.getAppMetabyId(Integer.parseInt(json.get("id")));
			if (json.get("type").equals("registration")) {
				Certificates certificate = new Certificates();
				certificate.setRegisterCertificate(json.get("certificate"));
				appmeta.setCertificateId(certificate);
			}
			if (json.get("type").equals("insurance")) {
				appmeta.getCertificateId().setInsuranceCertificate(json.get("certificate"));
			}
			Date now = new Date();
			Date validupto = appservice.getEnddate();
			if (appmeta.getIsOldRecord() != 1) {
				appmeta.setStartDate(now);
				appmeta.setEnddate(validupto);
			}
			appservice.SaveApplicationMeta(appmeta);
			response.put("status", "success");
			response.put("certificate_id", String.valueOf(appmeta.getCertificateId().getId()));
		} catch (Exception e) {
			System.out.println("erorr" + e);
		}
		return response;
	}

	@RequestMapping(value = "/add/owner", method = RequestMethod.GET)
	public ModelAndView addOwner() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.addObject("owner", new ownerDetails());
		mv.setViewName("application/addowner");
		return mv;
	}

	@RequestMapping(value = "/add/owner", method = RequestMethod.POST)
	public ModelAndView postOwner(@Valid ownerDetails owner, BindingResult result) {
		ModelAndView mv = new ModelAndView();
		if (result.hasErrors()) {
			mv.addObject("owner", new ownerDetails());
			mv.setViewName("application/addowner");
		} else {
			appservice.SaveOwnerDetails(owner);
			mv.setViewName("redirect:/application/owners/list");
		}
		return mv;
	}

	@RequestMapping(value = "/owners/list", method = RequestMethod.GET)
	public ModelAndView listAllOwners() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		List<ownerDetails> listOwners = appservice.getAllOwners();
		mv.addObject("userName", userName);
		mv.addObject("listOwners", listOwners);
		mv.setViewName("application/listowners");
		return mv;
	}

	@RequestMapping(value = "/edit/owner/{id}", method = RequestMethod.GET)
	public ModelAndView editOwner(@PathVariable int id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		ownerDetails owner = appservice.getownerdetailsbyId(id);
		mv.addObject("userName", userName);
		mv.addObject("owner", owner);
		mv.setViewName("application/editowner");
		return mv;
	}

	@RequestMapping(value = "/view/owner/{id}", method = RequestMethod.GET)
	public ModelAndView viewOwner(@PathVariable int id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		ownerDetails owner = appservice.getownerdetailsbyId(id);
		mv.addObject("userName", userName);
		mv.addObject("owner", owner);
		mv.setViewName("application/viewowner");
		return mv;
	}

	@RequestMapping(value = "/check/isvehicleexists", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> isVehicleExists(@RequestParam Map<String, String> json) {
		Map<String, String> response = new HashMap<String, String>();
		/*
		 * response.put("vinNumber", json.get("vinNumber"));
		 * response.put("chasisNumber", json.get("chasisNumber"));
		 * response.put("engineNumber", json.get("engineNumber"));
		 */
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
		List<AppMeta> getvehicles = appservice.checkvehicleNumberDuplicatesfromApp(json.get("vinNumber"),
				json.get("chasisNumber"), json.get("engineNumber"), json.get("frameNumber"));
		// int vehicleCount = appservice.checkvehiclecount(json.get("vinNumber"),
		// json.get("chasisNumber"), json.get("engineNumber"));
		response.put("size", String.valueOf(getvehicles.size()));
		if (getvehicles.size() > 0) {
			response.put("message", "Vehicle Already Exists with " + numberdetail + "-" + exists);
		}
		return response;
	}

	@RequestMapping(value = "/change/owner", method = RequestMethod.POST)
	public @ResponseBody ownerDetails changeOwner(@RequestParam Map<String, String> json) {
		// ObjectMapper mapper = new ObjectMapper();
		// ownerDetails owner = mapper.convertValue(json, ownerDetails.class);
		ownerDetails owner = new ownerDetails();
		owner.setName(json.get("name"));
		owner.setAddress(json.get("Address"));
		owner.setGender(json.get("gender"));
		owner.setIsOrganisation(Integer.parseInt(json.get("isOrganisation")));
		owner.setPhoneNumber(json.get("phoneNumber"));
		ownerDetails updatedOwner = appservice.saveOwner(owner);
		return updatedOwner;
	}

	@RequestMapping(value = "/searchResult", method = RequestMethod.POST)
	public String issuanceSearchResults(Model model, @RequestParam(value = "searchValue") String searchValue,
			@RequestParam(value = "filterBy") String filterBy) {
		/*
		 * List<ApplicantInfo> applicants =
		 * visaapplicationservice.getApplicantSearchResult(searchValue, filterBy);
		 * model.addAttribute("applicantlist", applicants);
		 * model.addAttribute("searchValue", searchValue);
		 * model.addAttribute("filterBy", filterBy);
		 */

		List<Object[]> searchResult = appservice.listSearch(searchValue, filterBy);
		for (Object[] objects : searchResult) {
			if (searchResult.size() > 0) {
			}
		}
		model.addAttribute("searchValue", searchValue);
		model.addAttribute("filterBy", filterBy);
		model.addAttribute("listapps", searchResult);
		return "application/searchlist";
	}

	@RequestMapping(value = "/pdf/generation", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> generateModelAndView(@RequestParam Map<String, String> json) {

		Map<String, String> response = new HashMap<String, String>();

		String TemplateName = json.get("templateName");
		String new_content = json.get("content");
		new_content = new_content.replaceAll("(<img.*?>)", "$1</img>").replaceAll("(<input.*?>)", "$1</input>");
		new_content = new_content.replaceAll("<br>", "<br></br>");
		json.put("content", new_content);
		String fileName = "";
		try {
			if (!TemplateName.equals("rentalPermitTemplate")) {
				fileName = pdfgenerator.GeneratePdf(TemplateName, json);
			} else {
				json.put("filename", "RentalPermit");
				json.put("mode", "print");
//				fileName = pdfgenerator.GeneratePdf(TemplateName, json);
				fileName = pdfgenerator.GenerateRentalPdf(TemplateName, json);
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (fileName != "") {
			response.put("status", "success");
			response.put("message", "Created successfully");
			response.put("fileName", fileName);
			response.put("location", "/media/");
		}

		ModelAndView mv = new ModelAndView();
		return response;
	}

	@RequestMapping(value = "/check/plateNumberExist", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> isplateNumberExists(@RequestParam Map<String, String> json) {
		Map<String, String> response = new HashMap<String, String>();
		response.put("plateNumber", json.get("plateNumber"));

		List<AppMeta> getduplicates = appservice.checkplateNumberDuplicatesfromApp(json.get("plateNumber"));
		// int vehicleCount = appservice.checkvehiclecount(json.get("vinNumber"),
		// json.get("chasisNumber"), json.get("engineNumber"));
		response.put("size", String.valueOf(getduplicates.size()));
		if (getduplicates.size() > 0) {

			response.put("message", "Vehicle Already Exists with Plate Number-" + json.get("plateNumber"));
		}
		return response;
	}

	@RequestMapping(value = "/test", method = RequestMethod.GET)
	public ModelAndView TestPage() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("pdfTemplates/insuranceTemplate");
		return mv;
	}

	@RequestMapping(value = "/check/policynumExists", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> ispolicyNumberExists(@RequestParam String policynum) {
		Map<String, String> response = new HashMap<String, String>();
		// response.put("plateNumber", json.get("plateNumber"));

		List<AppMeta> getapplication = appservice.checkPolicyNumberDuplicates(policynum);
		// int vehicleCount = appservice.checkvehiclecount(json.get("vinNumber"),
		// json.get("chasisNumber"), json.get("engineNumber"));
		response.put("size", String.valueOf(getapplication.size()));
		if (getapplication.size() > 0) {
			response.put("message", "Policy Number-" + policynum + "already exists");
			response.put("policyNo", policynum);
		}
		return response;
	}

	@RequestMapping(value = "/check/alreadygenerated", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> isAlreadyRegistered(@RequestParam int appid) {
		Map<String, String> response = new HashMap<String, String>();
		// response.put("plateNumber", json.get("plateNumber"));
		AppMeta appStatus = appservice.findOne(appid);
		if (appStatus.getStatus() == 6) {
			response.put("message", "Certificate already generated");
			response.put("status", "1");
			if (appStatus.getStatus() == 6 && appStatus.getIsOldRecord() == 1) {
				response.put("status", "0");
			}
		} else {
			response.put("status", "0");
		}
		return response;
	}

	@RequestMapping(value = "/setinactive", method = RequestMethod.GET)
	public @ResponseBody Map<String, String> setInactive(@RequestParam("appid") int appid,
			@RequestParam("registerRemoveRemark") String cancelRemark, @RequestParam("plateno") String plateno) {
		Map<String, String> response = new HashMap<String, String>();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		AppMeta a1 = appservice.findOne(appid);
		int app = appservice.setApplicationInactive(appid, user.getName() + " " + user.getLastName(), cancelRemark);
		if (a1.getIsrenewable() == 1) {
			AppMeta latestapp = apprepo.findLatestApplication(plateno);
			if (latestapp != null) {
				latestapp.setIsrenewable(1);
				latestapp.setIsTransferred(0);
				// Number "+a1.getAppmaster().getVehicleId().getPlateNumber()+"--", ""));
				latestapp.setRemarks(latestapp.getRemarks().replaceAll(
						"--Transferred to Plate Number " + a1.getAppmaster().getVehicleId().getPlateNumber() + "--",
						""));
				appservice.SaveApplicationMeta(latestapp);

			}
		}
		if (app == 1) {

			response.put("message", "Application Cancelled Successfully");
			response.put("title", "Cancelled");
			response.put("status", "success");
		} else {
			response.put("message", "Application Cancellation failed");
			response.put("title", "Failed");
			response.put("status", "failed");

		}
		return response;
	}
	/*
	 * @RequestMapping(value="/setrenewable", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public List<Integer> SetRenewableApplications() {
	 * 
	 * List<Integer> renewable=new ArrayList<Integer>() ; renewable.add(1);
	 * List<AppMeta> applications=appservice.getAllApplications(); for(AppMeta app :
	 * applications) {
	 * System.out.println(app.getAppmaster().getVehicleId().getPlateNumber());
	 * 
	 * vehicleInfo
	 * vehicle=vehiclerepo.findOne((app.getAppmaster().getVehicleId().getId()));
	 * 
	 * AppMeta resultapp=apprepo.findLatestApplication(vehicle.getPlateNumber());
	 * System.out.println(resultapp.getAppmaster().getVehicleId().getId());
	 * resultapp.setIsrenewable(1);
	 * //renewable.add(resultapp.getAppmaster().getVehicleId().getId());
	 * appservice.SaveApplicationMeta(resultapp); }
	 * 
	 * System.out.println(renewable.size()); return renewable;
	 * 
	 * }
	 */

	@RequestMapping(value = { "/oldApplicationSubmit/{id}" }, method = RequestMethod.GET)
	public ModelAndView applyRenewal(@PathVariable int id) throws ParseException {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		AppMeta app_meta = appservice.getAppMetabyId(id);
		// VehicleClassification
		// regpremium=appservice.getDifferencefees(Long.parseLong(app_meta.getAppmaster().getVehicleId().getReg_classification()));
		// VehicleClassification
		// inspremium=appservice.getDifferencefees(Long.parseLong(app_meta.getAppmaster().getVehicleId().getClassification()));
		// app_meta.setEnddate(validupto);
		// app_meta.getPaymentId().setFees(regpremium.getFees());
		// app_meta.getPaymentId().setInspremium(inspremium.getFees());
		// entitymanager.detach(app_meta);
		List<String> vehicleTypes = utilservice.distinctClassification();
		List<String> insvehicleTypes = utilservice.distinctIncCalssification();
		// List<VehicleClassification> classifications =
		// utilservice.getClassificationbyType(app_meta.getAppmaster().getVehicleId().getReg_vehicleType(),
		// "registration");
		// List<VehicleClassification>
		// insClassification=utilservice.getClassificationbyType(app_meta.getAppmaster().getVehicleId().getVehicleType(),
		// "insurance");
		List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(app_meta.getPaymentId().getId());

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
		// mv.addObject("classifications", classifications);
		// mv.addObject("insclassification", insClassification);
		mv.addObject("feetypes", feetypes);
		mv.setViewName("application/editapplication");

		return mv;
	}

	@RequestMapping(value = { "/oldApplicationSubmit" }, method = RequestMethod.POST)
	public ModelAndView applyRenewalpost(@Valid @ModelAttribute("app") AppMeta appmeta, BindingResult result,
			@RequestParam("aid") int appid) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		if (result.hasErrors()) {
			List<String> vehicleTypes = utilservice.distinctClassification();
			List<String> insvehicleTypes = utilservice.distinctIncCalssification();
			// List<VehicleClassification> classifications =
			// utilservice.getClassificationbyType(app.getAppmaster().getVehicleId().getReg_vehicleType(),
			// "registration");
			// List<VehicleClassification>
			// insClassification=utilservice.getClassificationbyType(app.getAppmaster().getVehicleId().getVehicleType(),
			// "insurance");
			List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(appmeta.getPaymentId().getId());
			mv.addObject("userName", userName);
			mv.addObject("vehicletypes", vehicleTypes);
			mv.addObject("insvehicleTypes", insvehicleTypes);
			// mv.addObject("feetypes", feetypes);
			mv.addObject("app", appmeta);
			List<String> regwith = new ArrayList<String>();
			regwith.add("select");

			regwith.add("vinNumber");
			regwith.add("chasisNumber");
			regwith.add("engineNumber");
			regwith.add("frameNumber");

			mv.addObject("regwith", regwith);
			mv.setViewName("application/editapplication");
			List<FieldError> errors = result.getFieldErrors();
			for (FieldError error : errors) {
				System.out.println(error.getObjectName() + " - " + error.getDefaultMessage());
			}

		} else {
//		//	appmeta.setId(appid);
			appmeta.setIsOldRecord(1);
//			appmeta.setIsInActive(0);
			appmeta.setPaymentId(appservice.findOne(appmeta.getId()).getPaymentId());
			// appmeta.setStatus(3);//generate invoice
			appservice.SaveApplicationMeta(appmeta);
			mv.setViewName("redirect:/application/edit/generate/certificate/" + appmeta.getId());
		}
		return mv;
	}

	@RequestMapping(value = "/datechange")
	public @ResponseBody Map<String, String> dateChange(@RequestParam("currentDate") Date currentDate)
			throws ParseException {
		Date date = new Date();
		SimpleDateFormat formate = new SimpleDateFormat("dd-MMM-yyyy");
		String currentDateValalidate = formate.format(currentDate);
		String validateDate = formate.format(date);
//		if(currentDateValalidate.)
//		{
//		}

		Map<String, String> response = new HashMap<String, String>();
		Date validDate = applicationService.getEnddateFromGiven(currentDate);
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		String strDate = formatter.format(validDate);
		response.put("status", strDate);
		return response;
	}

	@RequestMapping(value = { "/transfer/application/{id}" }, method = RequestMethod.GET)
	public ModelAndView applyTransfer(@PathVariable int id) throws ParseException {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();

		AppMeta app_meta = appservice.getAppMetabyId(id);

		// Date validupto=appservice.getEnddate();
		VehicleClassification regpremium = appservice
				.getDifferencefees(Long.parseLong(app_meta.getAppmaster().getVehicleId().getReg_classification()));
		VehicleClassification inspremium = appservice
				.getDifferencefees(Long.parseLong(app_meta.getAppmaster().getVehicleId().getClassification()));

		// app_meta.setEnddate(validupto);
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
		mv.addObject("type", "transfer");
		// mv.addObject("previousplate", "previousplate");

		mv.setViewName("renewals/renewapplication");

		return mv;
	}

	@RequestMapping(value = { "/transfer/application/" }, method = RequestMethod.POST)
	public ModelAndView applyTransferpost(@Valid @ModelAttribute("app") AppMeta appmeta, BindingResult result,
			@RequestParam("aid") int appid, @RequestParam("tid") String type,
			@RequestParam("previousplateno") String prevplate) {
		Date d1 = new Date();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		if (result.hasErrors()) {
			AppMeta app = appservice.getAppMetabyId(appid);
			List<String> vehicleTypes = utilservice.distinctClassification();
			List<String> insvehicleTypes = utilservice.distinctIncCalssification();
			// List<VehicleClassification> classifications =
			// utilservice.getClassificationbyType(app.getAppmaster().getVehicleId().getReg_vehicleType(),
			// "registration");
			// List<VehicleClassification>
			// insClassification=utilservice.getClassificationbyType(app.getAppmaster().getVehicleId().getVehicleType(),
			// "insurance");
			List<FeeTypes> feetypes = utilservice.getFeeTypesbyPaymentId(app.getPaymentId().getId());
			mv.addObject("userName", userName);
			mv.addObject("vehicletypes", vehicleTypes);
			mv.addObject("insvehicleTypes", insvehicleTypes);
			// mv.addObject("classifications", classifications);
			// mv.addObject("insclassification", insClassification);
			mv.addObject("feetypes", feetypes);
			mv.addObject("app", appmeta);
			mv.setViewName("renewals/renewapplication");
		} else {
			AppMeta app = appservice.getAppMetabyId(appid);
			appmeta.setPreviousapp(app);
//			app.setIsrenewable(0);
//			appservice.SaveApplicationMeta(app);
//			app.setRemarks(app.getRemarks()==null ? "" : app.getRemarks() +"\n"+"Transferred to New Plate Number");

			List<AppMeta> apps = appservice.getAppByPlateNo(prevplate);
			int[] ids = new int[apps.size()];
			for (int i = 0; i < apps.size(); i++) {
				ids[i] = apps.get(i).getId();
				// System.out.println(apps.get(i).getId());
			}

			Settings settings = adminservice.getsettings();

			appmeta.setType("transfer");
			appmeta.setIsrenewable(1);
			// appmeta.setRemarks((appmeta.getRemarks()==null ? "" :
			// (appmeta.getRemarks()+"\n"))+d1+" :"+appmeta.getRemarksTemp());
			appmeta.setRemarks(appmeta.getRemarksTemp());
			appmeta.setPreviousplate(prevplate);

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

			appservice.SaveApplicationMeta(appmeta);
			appservice.setTransfferedApps(ids, appmeta.getAppmaster().getVehicleId().getPlateNumber());

			mv.setViewName("redirect:/application/list/applications");
		}

		return mv;
	}

	@RequestMapping(value = { "/changeOwner/{id}" }, method = RequestMethod.GET)
	public ModelAndView changeOwner(@PathVariable int id) throws ParseException {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		AppMeta appmeta = appservice.getAppMetabyId(id);
		// AppMaster appMaster = appservice.getAppMasterbyId(id);

		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.addObject("appMeta", appmeta);
		mv.setViewName("application/ownerChange");
		return mv;
	}

	@RequestMapping(value = "/postChangeOwner", method = RequestMethod.POST)
	public ModelAndView postChangeOwner(@Valid @ModelAttribute("app") AppMeta app, BindingResult result) {

		ModelAndView mv = new ModelAndView();
		if (result.hasErrors()) {
			Date date = new Date();
			SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			User user = userService.findUserByEmail(auth.getName());
			Long uid = user.getId();
			String userName = user.getName() + " " + user.getLastName();
			AppMeta appMeta = appservice.getAppMetabyId(app.getId());
			if (appMeta.getCertificateId() != null) {
				String regCertificate = appMeta.getCertificateId().getRegisterCertificate();
				String insuCertificate = appMeta.getCertificateId().getInsuranceCertificate();
				if (appMeta.getCertificateId().getRegisterCertificate() != null) {
					String regCertificate2 = regCertificate.replaceAll("vehicle by <span><b>(.*?)</b>",
							"vehicle by <span><b>" + app.getOwnerId().getNewOwner() + "</b>");
					String regCertificate3 = regCertificate2.replaceAll("Dated : </label><span>(.*?)</span>",
							"Dated : </label><span>" + dt1.format(app.getStartDate()) + "</span>");
					appMeta.getCertificateId().setRegisterCertificate(regCertificate3);
				}
				if (appMeta.getCertificateId().getInsuranceCertificate() != null) {
					String insuCertificate2 = insuCertificate.replaceAll(
							"<td class=\" \">NAME OF OWNER/ ORGANIZATION</td>\n"
									+ "                                <td>(.*?)</td>",
							"<td class=\" \">NAME OF OWNER/ ORGANIZATION</td>\n"
									+ "                                <td>" + app.getOwnerId().getNewOwner()
									+ "</td>");

					String insuCertificate3 = insuCertificate2.replaceAll("PERIOD OF INSURANCE:-FROM </label>\n"
							+ "                            <div class=\"col-xs-3 col-sm-3\">\n"
							+ "                                <div class=\"box insurance\" style=\"margin-left:-18%\">(.*?)</div>\n"
							+ "                            </div>\n"
							+ "			<div class=\"col-xs-1 col-sm-1\">                            <label class=\" control-label too\">TO</label>\n"
							+ "        	</div>\n" + "                            <div class=\"col-xs-3 col-sm-3\">\n"
							+ "                                <div class=\"box to\">(.*?)</div>",
							"PERIOD OF INSURANCE:-FROM </label>\n"
									+ "                            <div class=\"col-xs-3 col-sm-3\">\n"
									+ "                                <div class=\"box insurance\" style=\"margin-left:-18%\">"
									+ dt1.format(app.getStartDate()) + "</div>\n"
									+ "                            </div>\n"
									+ "			<div class=\"col-xs-1 col-sm-1\">                            <label class=\" control-label too\">TO</label>\n"
									+ "        	</div>\n"
									+ "                            <div class=\"col-xs-3 col-sm-3\">\n"
//									+ "                                <div class=\"box to\">"
									+ dt1.format(app.getEnddate()) + "</div>");

					appMeta.getCertificateId().setInsuranceCertificate(insuCertificate3);
				}
			}

//			===============================Original Code ====Jeen+++++++++++++++++
//			appMeta.setRemarks(appMeta.getRemarks() == null ? " "
//					: appMeta.getRemarks() + " " + date + " : Owner changed from " + app.getOwnerId().getName() + " to "
//							+ app.getOwnerId().getNewOwner() + ", Reason :- " + app.getRemarksTemp());
//			

			String Remark = appMeta.getRemarks() == null ? " "
					: appMeta.getRemarks() + " " + date + " : Owner changed from " + app.getOwnerId().getName() + " to "
							+ app.getOwnerId().getNewOwner() + ", Reason :- " + app.getRemarksTemp();

//			====================================================================================

//			app.setRemarks("demo data");
			appMeta.setStartDate(app.getStartDate());
			appMeta.setEnddate(app.getEnddate());
			// appMeta.getOwnerId().setName(app.getOwnerId().getNewOwner());
			ownerDetails owner = new ownerDetails();
			owner.setAddress(appMeta.getOwnerId().getAddress());
			owner.setCreateDate(appMeta.getOwnerId().getCreateDate());
			owner.setCreatedBy(appMeta.getOwnerId().getCreatedBy());
			owner.setGender(appMeta.getOwnerId().getGender());
			owner.setIsOrganisation(appMeta.getOwnerId().getIsOrganisation());
			owner.setOwnerNumber(appMeta.getOwnerId().getOwnerNumber());
			owner.setPhoneNumber(appMeta.getOwnerId().getPhoneNumber());
			owner.setUpdateBy(appMeta.getOwnerId().getUpdateBy());
			owner.setWriteDate(appMeta.getOwnerId().getWriteDate());
			owner.setName(app.getOwnerId().getNewOwner());
			appMeta.setOwnerId(owner);
			appMeta.setRemarks(Remark);
			appservice.UpdateApplications(appMeta);

			mv.addObject("userName", userName);
			mv.addObject("appMeta", appMeta);
			mv.addObject("successMessage", "succes");
			mv.setViewName("application/ownerChange");
			// mv.setViewName("redirect:/application/view/"+app.getId());
		}

		return mv;
	}

	@RequestMapping(value = "/list/rentalapplications", method = RequestMethod.GET)
	public ModelAndView listrentalApplications(
			@PageableDefault(sort = "id", direction = Sort.Direction.DESC, size = 21) Pageable pageable,
			@RequestParam(value = "status", required = false, defaultValue = "0") int filterby,
			@RequestParam(value = "type", required = false, defaultValue = "all") String typeBy) throws ParseException {
		ModelAndView modelview = new ModelAndView();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
//	==================================Manual trigger DB start-date to end-date ======================================================	
/*		Page<RentalInfo> allapplicationsss = rentalInfoRepository.findAll(pageable);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		applicationService.updateRentalExpirityBydate(dtf.format(localDate));
		for (RentalInfo rent : allapplicationsss) {
			if (rent.getStartDate().equals(rent.getEnddate())) {
				System.out.println("Equal--->>>>>" + rent.getStartDate() + "****" + rent.getEnddate() + "---Name--"
						+ rent.getOwnerId().getName() + "--" + rent.getId());

//			applicationService.updateRentalBydate(date.toString(),rent.getId());
			} else {
				System.out.println("Not Equal-->>>>>" + rent.getStartDate() + "****" + rent.getEnddate() + "-11--Name--"
						+ rent.getOwnerId().getName() + "--" + rent.getId());
			}
		}
		*/
		
		
		/*
		 * List<String> rentalObj=allapplicationsss.getContent().stream()
		 * .filter(rent->!rent.getStartDate().equals(rent.getEnddate())).map(rent->rent.
		 * getOwnerId().getName()) .collect(Collectors.toList());
		 * 
		 * System.out.println("data--------------------->"+Arrays.asList(rentalObj));
		 */
//		===========================================================================================

		if (filterby == 0 && typeBy.equals("all")) {
			Page<RentalInfo> allapplications = rentalInfoRepository.findAll(pageable);
			modelview.addObject("listapps", allapplications);
		} else if (!typeBy.equals("all") && filterby != 0) {
			if (filterby != 10 && filterby != 11) {
				Page<RentalInfo> typePlusfilter = rentalInfoRepository.typebyAndFilter(typeBy, filterby, pageable);
				modelview.addObject("listapps", typePlusfilter);
			} else if (filterby == 10) {
				int expired = 1;
				Page<RentalInfo> list = rentalInfoRepository.typebyAndFilterExpired(typeBy, expired, pageable);
				modelview.addObject("listapps", list);
			} else if (filterby == 11) {
				Page<RentalInfo> cancelled = rentalInfoRepository.cancelledTypeby(typeBy, pageable);
				modelview.addObject("listapps", cancelled);
			}
		} else if (typeBy.equals("all") && filterby != 0) {
			if (filterby != 10 && filterby != 11) {
				Page<RentalInfo> list = rentalInfoRepository.filterby(filterby, pageable);
				modelview.addObject("listapps", list);
			} else if (filterby == 10) {
				int expired = 1;
				Page<RentalInfo> list = rentalInfoRepository.filterbyExpired(expired, pageable);
				modelview.addObject("listapps", list);
			} else if (filterby == 11) {
				Page<RentalInfo> list = rentalInfoRepository.cancelled(pageable);
				modelview.addObject("listapps", list);

			}
		} else if (!typeBy.equals("all") && filterby == 0) {
			Page<RentalInfo> list = rentalInfoRepository.typeby(typeBy, pageable);
			modelview.addObject("listapps", list);

		}
		modelview.addObject("filter", filterby);
		modelview.addObject("type", typeBy);
		modelview.addObject("userName", userName);
		modelview.setViewName("application/listrentalapplications");
		return modelview;
	}

	@RequestMapping(value = "rental/search", method = RequestMethod.POST)
	public String issuanceSearcrenatlhResults(Model model, @RequestParam(value = "searchValue") String searchValue,
			@RequestParam(value = "filterBy") String filterBy) {

		List<RentalInfo> searchResult = appservice.listRentalSearch(searchValue, filterBy);
		model.addAttribute("listapps", searchResult);
		return "application/rentalsearchlist";
	}

	@RequestMapping(value = { "/new/rentalpermit" }, method = RequestMethod.GET)
	public ModelAndView newRentalPermit() throws ParseException {
		Date validupto = appservice.getEnddate();
		AppMeta appmeta = new AppMeta();
		appmeta.setEnddate(validupto);
		ModelAndView mv = new ModelAndView();
		mv.addObject("app", appmeta);
		mv.addObject("rental", new RentalInfo());
		mv.setViewName("application/newrentalpermit");
		return mv;

	}

	@RequestMapping(value = { "/new/permitTransfer" }, method = RequestMethod.GET)
	public ModelAndView newPermitTransfer() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("rental", new RentalInfo());
		mv.setViewName("application/permitTransfer");
		return mv;

	}

	@RequestMapping(value = { "/new/rentalpermit" }, method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> newRentalPermitPost(@RequestBody RentalInfo rental,
			@RequestParam("ids") int[] vehicleids) {

//		ObjectMapper mapper = new ObjectMapper();
//		  String jsonString = mapper.writeValueAsString(rental);
//         logger.info("Search Request: " + jsonString);

		Map<String, String> response = new HashMap<String, String>();

		Date dates = new Date();
		List<InvoiceInfo> duplicates = invoiceservice.checkInvoiceDuplicates(rental.getInvoice().getInvoiceNum());
		if (duplicates.size() > 0) {
			response.put("message", "Invoice Number already exists");
			response.put("status", "0");
		} else {
			List<vehicleInfo> vehicles = appservice.getVehicles(vehicleids);
			rental.setVehicleId(vehicles);
			rental.getInvoice().setType("rental");
			rental.getOwnerId().setIsRentalOwner(1);

			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
			formatter = new SimpleDateFormat("dd MMMM yyyy");
			String strDate = formatter.format(dates);
			rental.setRegDate(strDate);

			rental.getInvoice().setOwnerDetails(rental.getOwnerId());
			rental.setIsrenewable(1);

//			Generate Invoice
			rental.setStatus(4);
//			rental.setStatus(3);

			rental.setSubmitedDate(new Date());
			rental.setType("newapplication");
			rental.setNoOfVehicles(vehicles.size());

			Settings settings = adminservice.getsettings();
			rental.setRentalNumber(String.valueOf(settings.getRentalNumber() + 1));

			appservice.saveRental(rental);

			settings.setRentalNumber(settings.getRentalNumber() + 1);
			settings.setInvoiceNumber(settings.getInvoiceNumber() + 1);
			adminservice.saveSettings(settings);
			response.put("status", "1");
		}
		return response;

	}

//	***********************Jeen************************

	@RequestMapping(value = "/userFileUpload", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> rentalFileUpload(MultipartHttpServletRequest request,
			@RequestParam(value = "phnNo", required = false, defaultValue = "") String phoNo) {
		String filename;
		String newFilename = "rentalSign_" + phoNo;
		MultipartFile multipartFile = request.getFile("file");
		Map<String, String> response = new HashMap<String, String>();
		if (multipartFile != null) {
			filename = multipartFile.getOriginalFilename();

			String extension = FilenameUtils.getExtension(multipartFile.getOriginalFilename());
			String SignatureName = multipartFile.getOriginalFilename().replace(filename, newFilename) + "." + extension;
			if (filename.length() > 0) {
				String path = MediaPath.SignaturePath;
				try {
					multipartFile.transferTo(new File(path + SignatureName));
				} catch (IllegalStateException e) {
					e.printStackTrace();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			response.put("SignatureName", SignatureName);
			return response;
		}
		return null;
	}

//	 ***************************************************************************

	@RequestMapping(value = "/view/rental/{id}", method = RequestMethod.GET)
	public ModelAndView viewRentalApplication(@PathVariable int id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
		RentalInfo rentalinfo = appservice.ViewRental(id);
//		int[] array=rentalinfo.getVehicelId().stream().mapToInt(i->i.getId()).toArray();
		List<AppMeta> appsbyvehicles = appservice
				.getAppByVehicleId(rentalinfo.getVehicleId().stream().mapToInt(i -> i.getId()).toArray());
		ModelAndView modelview = new ModelAndView();
		modelview.addObject("userName", userName);
		modelview.addObject("rentalinfo", rentalinfo);
		modelview.addObject("apps", appsbyvehicles);

		modelview.setViewName("application/viewrental");
		return modelview;
	}

	@RequestMapping(value = "/rental/generate/{id}", method = RequestMethod.GET)
	public ModelAndView generateRentalCertificate(@PathVariable int id) {
		ModelAndView modelview = new ModelAndView();

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
		User users = userService.getUserbyId(user.getId());
		RentalInfo rentalinfo = appservice.ViewRental(id);
		if (rentalinfo.getSverification() == null) {
			rentalinfo.setSverification("0");
			rentalinfo.setMapproval("0");
		}

		List<AppMeta> appsbyvehicles = appservice
				.getAppByVehicleId(rentalinfo.getVehicleId().stream().mapToInt(i -> i.getId()).toArray());
//		int[] array=rentalinfo.getVehicelId().stream().mapToInt(i->i.getId()).toArray();

		modelview.addObject("user", users);
		modelview.addObject("userOun", user);
		modelview.addObject("userName", userName);
		modelview.addObject("rentalinfo", rentalinfo);
		modelview.addObject("apps", appsbyvehicles);
		modelview.setViewName("application/generateRentalCertificate");
		return modelview;

	}

	@RequestMapping(value = "/rental/generate/{id}", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> generateRentalCertificatePost(@PathVariable int id,
			@RequestParam(value = "decision_remarks", required = true, defaultValue = "") String decision_remarks,
			@RequestParam(value = "superVerify", required = false, defaultValue = "") String superVerify,
			@RequestParam(value = "managerApprove", required = false, defaultValue = "") String managerApprove) {

		Map<String, Object> map = new HashMap<String, Object>();
		Map<String, Object> resp = new HashMap<String, Object>();

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
//		long ids=user.getId().toString();
		User users = userService.getUserbyId(user.getId());
//		mv.addObject("userName", userName);
//		mv.addObject("user", users);
		if (superVerify.equals("1") || managerApprove.equals("1")) {
			rentalEditService.updateSupervisor(id, managerApprove, superVerify, decision_remarks);
			resp.put("status", "2");
			return resp;
		}
		Date dates = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
		formatter = new SimpleDateFormat("dd MMMM yyyy");
		String strDate = formatter.format(dates);
		rentalEditService.updateSupervisorApprove(id, decision_remarks, strDate);
		RentalInfo rentalinfo = appservice.ViewRental(id);
//		==========================================
//		RentalInfo rent=rentalEditService.transferId(String.valueOf(id));
//		RentalInfo re=appservice.transferId(String.valueOf(id));
		if (rentalinfo.getRenewIds() != null) {
			RentalInfo rent = appservice.ViewRental(Integer.parseInt(rentalinfo.getRenewIds()));
			if (rent != null) {
				map.put("rentTransfer", rent);
			}
//		else
//		{
//			rent.setBusinessName("nill");
//			rent.getOwnerId().setName("nil");
//			rent.setLicenceNumber("nill");
//			rent.getOwnerId().setCessation_date_transfer("nill");
//			rent.getOwnerId().setReason_cessation_transfer("nil");
//			map.put("rentTransfer", rent);
//		}
		}

//=================================================
//		RentalInfo rent=applicationService.findTransferId(id);
//		User users=userService.getUserbyId();
		// Object[]
		// platenos=rentalinfo.getVehicleId().stream().map(i->i.getPlateNumber()).toArray();

		List<RentalInfo> particulars = new ArrayList<RentalInfo>();
		List<vehicleInfo> vehiclelist = new ArrayList<vehicleInfo>();

		for (int i = 0; i < rentalinfo.getVehicleId().size(); i++) {
			vehiclelist.add(rentalinfo.getVehicleId().get(i));
			if (vehiclelist.size() == 6) {
				RentalInfo r1 = new RentalInfo();
				r1.setVehicleId(new ArrayList<vehicleInfo>(vehiclelist));
				particulars.add(r1);
				vehiclelist.clear();
			}
		}

		if (!vehiclelist.isEmpty()) {
			RentalInfo r1 = new RentalInfo();
			r1.setVehicleId(new ArrayList<vehicleInfo>(vehiclelist));
			particulars.add(r1);
			vehiclelist.clear();
		}
		map.put("id", id);
		map.put("user", users);
		map.put("signPath", "/sign/" + users.getSignature());
		map.put("mode", "generate");
		map.put("rental", rentalinfo);
		map.put("rentalSignPath", "/sign/" + rentalinfo.getUserSignature());
		map.put("particulars", particulars);
		// map.put("platenos", Arrays.toString(platenos).replace("[", "").replace("]",
		// ""));
		try {

			String certificate = pdfgenerator.GenerateRentalCertificate("rentalPermitTemplate", map);
			certificate = certificate.replace("<html>", "").replace("<body>", "").replace("</html>", "")
					.replace("</body>", "");
			certificate = certificate.replaceAll("(?m)^\\s", "");
			resp.put("certificate", certificate);
			resp.put("status", 1);
			return resp;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			resp.put("status", 0);
			return resp;
		}
	}

	@RequestMapping(value = "/rental/save/certificate", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> saveRentalCertificatePost(@RequestParam("id") int appid,
			@RequestParam("certificate") String certificate,
			@RequestParam(value = "superVerify", required = false, defaultValue = "") String superVerify,
			@RequestParam(value = "managerApprove", required = false, defaultValue = "") String managerApprove,
			@RequestParam(value = "decision_remarks", required = false, defaultValue = "") String decision_remarks) {

		Map<String, String> resp = new HashMap<String, String>();

		try {

			certificate = certificate.replaceAll("(?m)^\\s", "");
			RentalInfo rentalinfo = appservice.ViewRental(appid);
			rentalinfo.setCertificate(certificate);
			rentalinfo.setStatus(6);
			appservice.SaveApplicationRentalInfo(rentalinfo);
			resp.put("status", "1");
		} catch (Exception e) {
			resp.put("status", "0");
		}
		return resp;
	}

	@RequestMapping(value = "rental/setinactive", method = RequestMethod.GET)
	public @ResponseBody Map<String, String> setRentalInactive(@RequestParam("appid") int appid,
			@RequestParam("rentalno") String rentalno, @RequestParam("rentalRemoveRemark") String rentalRemoveRemark) {
		Map<String, String> response = new HashMap<String, String>();

		try {
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			User user = userService.findUserByEmail(auth.getName());
			RentalInfo rental = appservice.ViewRental(appid);
			appservice.setRentalPermitInactive(appid, user.getName() + " " + user.getLastName(), rentalRemoveRemark);
			if (rental.getIsrenewable() == 1) {
				RentalInfo latestapp = appservice.findLatestRentalPermit(rentalno);

				if (latestapp != null) {
					latestapp.setIsrenewable(1);
					latestapp.setIsTransferred(0);
					appservice.saveRental(latestapp);

				}
			}

			response.put("message", "Application Cancelled Successfully");
			response.put("title", "Cancelled");
			response.put("status", "success");
		} catch (Exception e) {
//			e.printStackTrace();
//			response.put("message","Application Cancellation failed");
//			response.put("title", "Failed");
//			response.put("status","failed");
		}
		return response;
	}

}
