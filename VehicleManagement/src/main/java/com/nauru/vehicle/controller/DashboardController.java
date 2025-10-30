package com.nauru.vehicle.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.Dao.ApplicationDao;
import com.nauru.vehicle.model.Dashboard;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.repository.AppMetaRepository;
import com.nauru.vehicle.service.UserService;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

	@Autowired
	ApplicationDao applicationdao;

	@Autowired
	AppMetaRepository AppMetaRepository;

	@Autowired
	private UserService userService;

	@RequestMapping(value = { "/dashboard/charts" }, method = RequestMethod.GET)
	public ModelAndView showCharts() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("dashboard/dashboard");
		return mv;

	}

	@RequestMapping(value = "/getAllCount", method = RequestMethod.POST)
	public @ResponseBody List<Integer> getAllCount(@RequestParam int year) {
		ArrayList<Integer> mylist = new ArrayList<Integer>();

		ArrayList<Dashboard> allapplications = AppMetaRepository.getYearwiseCount(year);
		for (int i = 1; i <= 12; i++) {
			mylist.add(0);
		}
		for (Dashboard dashboardmapper : allapplications) {
			mylist.set(dashboardmapper.getCount() - 1, dashboardmapper.getMonth().intValue());
		}

		return mylist;
	}

	@RequestMapping(value = "/getAllPercentage")
	public @ResponseBody BigDecimal getAllPercentage(@RequestParam int year) {
		BigDecimal percentage = applicationdao.getPercentage(year);

		return percentage;
	}

}
