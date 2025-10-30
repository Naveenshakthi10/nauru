package com.nauru.visa.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.DashboardService;

@Controller
@RequestMapping(value="/dashboard")
public class DashboardController {
	
	
	@Autowired
	public DashboardService dashboardservice;
	
	@Autowired
	public AuthenticationService authenticationservice;
	
	
	
	@RequestMapping(value="/index", method=RequestMethod.GET)
	public ModelAndView listUsers(HttpServletRequest request){
		ModelAndView modelview = new ModelAndView("dashboard/dashboard");
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		System.out.println("USER IN VISA GET"+user.getName());
		modelview.addObject("username", user.getName());
		modelview.addObject("user", user);
		
		return modelview;
	}
	
	//Ajax Processs
	@RequestMapping(value="/ajax/getvisaCount", method = RequestMethod.POST)
	  public @ResponseBody ArrayList<Integer> showCountryList(@RequestParam String year){
		ArrayList<Integer> response = dashboardservice.getVisaCount(year);
		return response;
		
	}
	
	@RequestMapping(value="/ajax/getcountbytype", method=RequestMethod.POST)
	public @ResponseBody ArrayList<Integer> getCountByType(@RequestParam String visa_type, @RequestParam String year){
		ArrayList<Integer> response = dashboardservice.getVisaCountByType(visa_type,year);
		return response;
		//return null;
		
	}
	
	
	@RequestMapping(value="/ajax/getcountclassification", method=RequestMethod.POST)
	public @ResponseBody ArrayList<Integer> getCountByclassification(@RequestParam String visa_type, @RequestParam String classification, @RequestParam String year ){
		ArrayList<Integer> response = dashboardservice.getVisaCountbyclass(visa_type, classification,year);
		return response;
		//return null;
		
	}
	
	@RequestMapping(value="/ajax/getaveragebytype", method=RequestMethod.POST)
	public @ResponseBody Long getAverageByType(@RequestParam String visa_type, @RequestParam String year){
		System.out.println("Visa Type is :"+visa_type);
		Long response = dashboardservice.getaverageCounttype(visa_type, year);
		return response;
		//return null;
	}
	
	@RequestMapping(value="/ajax/getpassenger",method=RequestMethod.POST)
	public @ResponseBody ArrayList<Integer> getPassengerCount(@RequestParam Long type , @RequestParam String year){
		System.out.println("Type is :"+type);
		ArrayList<Integer> response = dashboardservice.getPassengerList(type, year);
		return response;
		
	}
	
	@RequestMapping(value="/ajax/getTotal", method=RequestMethod.POST)
	public @ResponseBody ArrayList<Integer>  getTotal(@RequestParam String graph_type, @RequestParam String year){
		System.out.println("Visa Type is :"+graph_type);
		ArrayList<Integer>  response = dashboardservice.getTotal(graph_type, year);
		return response;
		//return null;
	}
	
	

}
