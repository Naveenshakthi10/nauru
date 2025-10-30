package com.nauru.vehicle.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.RentIdVehicleldInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.User;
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
import com.nauru.vehicle.serviceImpl.RentalEditServiceImpl;

@Controller
@RequestMapping("/application")
public class RentalEdit {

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
	private AppMetaRepository apprepo;

	@Autowired
	private RentalEditService rentServiceImpl;

	@Autowired
	RentalInfoRepository rentalInfoRepository;

	@Autowired
	private RentalEditService rentService;

	@Autowired
	private RentalEditServiceImpl rentServImpl;

	@PersistenceContext
	private EntityManager entitymanager;

	@RequestMapping(value = "/new/vehicleUpdate", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> newRentalUpdate(@RequestBody RentalInfo rental, BindingResult bindingResult,
			@RequestParam("ids") int[] vehicleids) {
		Map<String, String> response = new HashMap<String, String>();

//		==================================================================
		RentalInfo rentalinfo = appservice.ViewRental(rental.getId());
		Date removeDate = new Date();
		List<AppMeta> appsbyvehicles = appservice
				.getAppByVehicleId(rentalinfo.getVehicleId().stream().mapToInt(i -> i.getId()).toArray());
		List<Integer> appObj = appsbyvehicles.stream().map(p -> p.getAppmaster().getVehicleId().getId())
				.collect(Collectors.toList());

		System.out.println("Generate List::" + appObj);
		System.out.println("Generate List222::" + vehicleids);

		List<Integer> list = new ArrayList<>();
		for (Integer t : vehicleids) {
			list.add(t);
		}
		List<Integer> data = appObj.stream().filter(item -> !list.contains(item)).collect(Collectors.toList());

		System.out.println("data::::::" + data);
		if(vehicleids==null) {
			response.put("status", "1");
			
		}else {
		List<vehicleInfo> vehicles = appservice.getVehicles(vehicleids);
		rental.setVehicleId(vehicles);

		rental.getInvoice().setType("rental");
//		System.out.println("Receipt No------"+rental.getInvoice().getReceiptNum());
//		rental.getInvoice().setReceiptNum(rental.getInvoice().getReceiptNum());
		rental.getOwnerId().setIsRentalOwner(1);
		rental.getInvoice().setOwnerDetails(rental.getOwnerId());
		rental.setIsrenewable(1);
		rental.setStatus(5);
		rental.setSubmitedDate(new Date());
		rental.setType("newapplication");
		rental.setNoOfVehicles(vehicles.size());

		Settings settings = adminservice.getsettings();
		rental.setRentalNumber(String.valueOf(settings.getRentalNumber() + 1));
		appservice.saveRental(rental);
		settings.setRentalNumber(settings.getRentalNumber() + 1);
		settings.setInvoiceNumber(settings.getInvoiceNumber() + 1);
		adminservice.saveSettings(settings);
	}
		String ids = String.valueOf(rental.getId());
		System.out.println("Idsss:::" + ids);
		RentIdVehicleldInfo rent = new RentIdVehicleldInfo();

		if (data == null) {
			response.put("status", "1");
		} else {
			for (Integer vehicle : data) {
				rent.setRentId(ids);
				rent.setStatus("cancelled");
				rent.setRemoveDate(removeDate);
//				rent.setVehicleid(meta.getAppmaster().getVehicleId());
				rent.setVehicleidNew(vehicle);
				rentServiceImpl.saveRental(rent);

			}
			response.put("status", "1");
		}

		return response;

	}

	@RequestMapping(value = "/rental/generateEdit2/{id}", method = RequestMethod.GET)
	public ModelAndView generateRentalCertificate(@PathVariable int id) {
		System.out.println("GGGGGGGGGGGGGGGG:::");
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		System.out.println("USER NAME::" + auth.getName());
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
		RentalInfo rentalinfo = appservice.ViewRental(id);
		List<AppMeta> appsbyvehicles = appservice
				.getAppByVehicleId(rentalinfo.getVehicleId().stream().mapToInt(i -> i.getId()).toArray());

		System.out.println("Date----"+rentalinfo.getStartDate());

		ModelAndView modelview = new ModelAndView();

		modelview.addObject("userName", userName);
		modelview.addObject("rentalinfo", rentalinfo);
		modelview.addObject("apps", appsbyvehicles);

		modelview.setViewName("application/generateRentalCertificateEdit");
		return modelview;

	}

	@RequestMapping(value = "/remove/vehicle", method = RequestMethod.GET)
	public @ResponseBody Map<String, String> setRentalInactive(@RequestParam("vehicleId") int vehicleId,
			@RequestParam("rentalno") int rentalno, @RequestBody RentalInfo rental) {
		Map<String, String> response = new HashMap<String, String>();

		System.out.println(rentalno + ":::::VehicleID:::Value:::" + vehicleId);

		String ids = String.valueOf(rentalno);

//		rentService.removeVehicle(rentalno, vehicleId);
		System.out.println("remove");
		Date removeDate = new Date();
		RentIdVehicleldInfo rent = new RentIdVehicleldInfo();

		rent.setRentId(ids);
		rent.setStatus("canceled");
		rent.setRemoveDate(removeDate);
//		rent.setVehicleid(vehicleId);
		rent.setVehicleidNew(vehicleId);
		rentServiceImpl.saveRental(rent);


		response.put("message", "Application Cancelled Successfully");
		response.put("title", "Cancelled");
		response.put("status", "success");

		return response;
	}

}
