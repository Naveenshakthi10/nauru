package com.nauru.vehicle.controller;

import java.text.ParseException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.nauru.vehicle.model.MiscellaneousFee;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.service.Adminservice;
import com.nauru.vehicle.service.ApplicationService;
import com.nauru.vehicle.service.SearchService;
import com.nauru.vehicle.service.UtilsService;

@Controller
@RequestMapping("/utilities")
public class BaseController {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private UtilsService utilservice;

	@Autowired
	private Adminservice adminservice;

	@Autowired
	private SearchService searchservice;

	@Autowired
	private ApplicationService appservice;

	@RequestMapping(value = { "/get/vehicle/classification/all" }, method = RequestMethod.GET)
	@ResponseBody
	public List<String> getClassification() {

		List<String> allClassifications = utilservice.distinctClassification();
		return allClassifications;
	}

	@RequestMapping(value = { "/get/vehicle/classification/type" }, method = RequestMethod.POST)
	@ResponseBody
	public List<VehicleClassification> getClassificationbyType(@RequestParam String type,
			@RequestParam String appType) {
		// ,@RequestParam String typeName
		// if(typeName.equals("registration"))
		// {
		List<VehicleClassification> vClassification = utilservice.getClassificationbyType(type, appType);
		return vClassification;
		// }
		/*
		 * else{ List<VehicleClassification> vClassification =
		 * utilservice.getClassificationbyInsType(type); for(int i = 0; i <
		 * vClassification.size(); i++) {
		 * System.out.println(vClassification.get(i).getClassification()); } return
		 * vClassification; }
		 */
	}

	@RequestMapping(value = { "/get/misc/fees" }, method = RequestMethod.GET)
	@ResponseBody
	public List<MiscellaneousFee> getMiscFees() {
		return adminservice.listMiscellaneousFee();

	}

	@RequestMapping(value = { "/get/vehicle/classification/id" }, method = RequestMethod.POST)
	@ResponseBody
	public VehicleClassification getVehicleClassificationbyId(@RequestParam Long Id) throws ParseException {

		return appservice.getDifferencefees(Id);
	}

	@RequestMapping(value = { "/get/miscellaneous/fees" }, method = RequestMethod.GET)
	@ResponseBody
	public List<MiscellaneousFee> getMiscellaneousFeeList() {
		return adminservice.listMiscellaneousFee();
	}

	@RequestMapping(value = { "/get/vehicle/plateNumber" }, method = RequestMethod.GET)
	@ResponseBody
	public List<Object> getPlateNumerlike(@RequestParam String key, @RequestParam String searchwith) {
		List<Object> list = searchservice.autoComplete(key, searchwith);
		return list;
	}

	@RequestMapping(value = { "/get/latest/plateNumber" }, method = RequestMethod.GET)
	@ResponseBody
	public List<Object> getPlateNumerlatest(@RequestParam String key) {
		List<Object> list = searchservice.autoCompletelatest(key);
		list.stream().forEach(System.out::println);
		return list;
		// return utilservice.getpaleteNumberLike(plateNumber);
	}

	@RequestMapping(value = { "/get/latest/vehicle" }, method = RequestMethod.GET)
	@ResponseBody
	public List<Object[]> getlatestvehicle(@RequestParam String plate) {
		List<Object[]> list = searchservice.autoCompletePlate(plate);
		return list;
		// return utilservice.getpaleteNumberLike(plateNumber);
	}

	@RequestMapping(value = { "/searchCustomerName" }, method = RequestMethod.GET)
	@ResponseBody
	public List<Object> getCustomerName(@RequestParam String username, @RequestParam String type) {
		List<Object> list = searchservice.autoComplete(username, type);
		return list;
	}

}
