package com.nauru.visa.controller;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.ScanInfo;
import com.nauru.visa.service.ArrivalService;
import com.nauru.visa.service.VisaApplicationService;

@Controller
@RequestMapping(value="/departure")
public class DepartureController {
	
	@Autowired
	public ArrivalService arrivalservice;
	
	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	
	@RequestMapping(value="/scan", method=RequestMethod.GET)
	public ModelAndView ArrivalForm(){
		
		ModelAndView modelview = new ModelAndView("departure/departure_form");
		ScanInfo scan = arrivalservice.getLastInserted();
		List<Flight_info> flights = visaapplicationservice.getallFlightsOutcoming();
		
		if(scan == null){
			modelview.addObject("passportinfo", new ScanInfo());
		}else{
			modelview.addObject("passportinfo",scan);
			
		}
		modelview.addObject("flights", flights);
		return modelview;
		
	}
	
	@RequestMapping(value="/submit",params="checkout", method=RequestMethod.POST)
	public ModelAndView checkoutArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,BindingResult result,HttpServletRequest request){
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
		System.out.println("INSIDE CHECKOUT");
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
		String flight_no = request.getParameter("flight_no");
		PassengerInfo passenger = new PassengerInfo();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		passenger.setPassport_id(passportId);
		passenger.setFlight_num(flight_no);
		passenger.setStatus("approved");
		passenger.setType(1);
		arrivalservice.SavePassengerInfo(passenger);
		
		ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
		modelview.addObject("passportinfo", passport);
		System.out.println("Executed Checkout Controller");
		return modelview;
	}
	
	
	@RequestMapping(value="/submit",params="overstayed", method=RequestMethod.POST)
	public ModelAndView overstayedArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,BindingResult result, HttpServletRequest request){
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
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
		String flight_no = request.getParameter("flight_no");
		PassengerInfo passenger = new PassengerInfo();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		passenger.setPassport_id(passportId);
		passenger.setType(1);
		passenger.setFlight_num(flight_no);
		passenger.setStatus("overstayed");
		arrivalservice.SavePassengerInfo(passenger);
		
		ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
		modelview.addObject("passportinfo", passport);
		System.out.println("Executed Checkout Controller");
		return modelview;
	}
	
	@RequestMapping(value="/submit",params="onhold", method=RequestMethod.POST)
	public ModelAndView onHoldArrivalForm(@ModelAttribute("passportinfo") @Valid PassportInfo passport,BindingResult result,HttpServletRequest request){
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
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
		String flight_no = request.getParameter("flight_no");
		PassengerInfo passenger = new PassengerInfo();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		passenger.setCreated_date(dateFormat.format(date));
		passenger.setPassport_id(passportId);
		passenger.setType(1);
		passenger.setFlight_num(flight_no);
		passenger.setStatus("onhold");
		arrivalservice.SavePassengerInfo(passenger);
		
		ModelAndView modelview = new ModelAndView("redirect:/arrival/list");
		modelview.addObject("passportinfo", passport);
		System.out.println("Executed Checkout Controller");
		return modelview;
	}

}
