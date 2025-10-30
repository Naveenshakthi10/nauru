package com.nauru.vehicle.controller;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.validation.Valid;

import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.Form.Password;
import com.nauru.vehicle.Form.SearchTypeBean;
import com.nauru.vehicle.configuration.MediaPath;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.MiscellaneousFee;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.repository.MiscellaneousFeeRepository;
import com.nauru.vehicle.repository.UserRepository;
import com.nauru.vehicle.repository.VehicleClassificationRepository;
import com.nauru.vehicle.service.Adminservice;
import com.nauru.vehicle.service.SearchService;
import com.nauru.vehicle.service.UserService;

@Controller
public class LoginController {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private UserService userService;

	@Autowired
	private SearchService searchservice;

	@Autowired
	ServletContext servletContext;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private Adminservice adminservice;

	@Autowired
	VehicleClassificationRepository vehicleRep;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	private MiscellaneousFeeRepository miscRep;

	/*
	 * @Autowired private UserSearch usersearch;
	 */
	@RequestMapping(value = { "/", "/login" }, method = RequestMethod.GET)
	public ModelAndView login() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("login");
		return modelAndView;
	}

	@RequestMapping(value = "/registration", method = RequestMethod.GET)
	public ModelAndView registration() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User users = userService.findUserByEmail(auth.getName());
		String userName = users.getName() + " " + users.getLastName();

		ModelAndView modelAndView = new ModelAndView();
		logger.info("Inside registration get");
		User user = new User();
		modelAndView.addObject("userName", userName);
		modelAndView.addObject("user", user);
		modelAndView.setViewName("registration");
		return modelAndView;
	}

	@RequestMapping(value = "/registration", method = RequestMethod.POST)
	public ModelAndView createNewUser(@Valid @ModelAttribute("user") User user, BindingResult bindingResult,
			@RequestParam String registrationRole, MultipartHttpServletRequest request) {

		String newFilename = user.getName() + user.getLastName();
		ModelAndView modelAndView = new ModelAndView();
		User userExists = userService.findUserByEmail(user.getEmail());
		if (registrationRole.equals("no")) {
			bindingResult.rejectValue("roles", "error.user", "*No Role has been selected");
		}

		if (userExists != null) {
			bindingResult.rejectValue("email", "error.user", "*Email already exists");
		}
		MultipartFile multipartFile = request.getFile("file");
		String filename = multipartFile.getOriginalFilename();

		if (!registrationRole.equals("VIEW")) {
			if (filename.length() <= 0) {
				bindingResult.rejectValue("signature", "error.user", "*Please Upload Signature");
			}
		}
		if (bindingResult.hasErrors()) {
			modelAndView.addObject("user", user);
			modelAndView.setViewName("registration");
		} else {

			String extension = FilenameUtils.getExtension(multipartFile.getOriginalFilename());
			String SignatureName = multipartFile.getOriginalFilename().replace(filename, newFilename) + "." + extension;

			if (filename.length() > 0) {
				String webappRoot = servletContext.getRealPath("/resources/static/images/");
				String realpath = servletContext.getRealPath("/");
				String path = MediaPath.SignaturePath;

				try {
					multipartFile.transferTo(new File(path + SignatureName));
				} catch (IllegalStateException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				String name = SignatureName;
				user.setSignature(name);
			}

			user.setActive(1);
			user.setStatus("active");
			userService.saveUser(user, registrationRole);
			modelAndView.addObject("successMessage", "User has been registered successfully");
			modelAndView.addObject("user", new User());
			modelAndView.setViewName("registration");

		}
		return modelAndView;
	}

	@RequestMapping(value = "/admin/home", method = RequestMethod.GET)
	public ModelAndView home() {
		ModelAndView modelAndView = new ModelAndView();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		modelAndView.addObject("userName",
				"Welcome " + user.getName() + " " + user.getLastName() + " (" + user.getEmail() + ")");
		modelAndView.addObject("adminMessage", "Content Available Only for Users with Admin Role");
		modelAndView.setViewName("admin/home");
		return modelAndView;
	}

	@RequestMapping(value = "/search", method = RequestMethod.GET)
	public ModelAndView search() {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		SearchTypeBean serchType = new SearchTypeBean();
		mv.addObject("serchType", serchType);
		mv.addObject("userName", userName);
		mv.setViewName("search/searchnew");
		return mv;

	}

	@RequestMapping(value = "/access-denied", method = RequestMethod.GET)
	public ModelAndView accessDenied() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("access-denied");
		return mv;

	}

	@RequestMapping(value = "/searchFroVehicleDetails", method = RequestMethod.POST)
	@ResponseBody
	public List<Map<String, Object>> searchforMobileAppDetails(@RequestParam String searchkey) {
		ModelAndView mv = new ModelAndView();
		List<Map<String, Object>> veh;
		veh = searchservice.getVehicleDetails(searchkey);
		return veh;
	}

	@RequestMapping(value = "/search", method = RequestMethod.POST)
	@ResponseBody
	public List<Object[]> searchpost(@RequestParam String searchkey, @RequestParam String searchType,
			@RequestParam String selecttype) {
		ModelAndView mv = new ModelAndView();
		List<Object[]> veh;

		if (searchType.equals("registration")) {
			veh = searchservice.getDetails(searchkey, selecttype);
		} else {
			veh = searchservice.getDetailsRenal(searchkey, selecttype);
		}
//		Object[] object1= { "search"};
//		int size=veh.size();

//		for(Object[] objects: veh){
//			//String model  = ((String) objects[0]);
//			
//		}
		/*
		 * if(veh.size()>0){ mv.setViewName("search/searchResult");
		 * mv.addObject("mview", veh);
		 * 
		 * return mv; } else{ mv.setViewName("search/searchnew"); return mv; }
		 */
		// mv.setViewName("search/searchResult");
		return veh;
	}

	@RequestMapping(value = "/report", method = RequestMethod.GET)
	public ModelAndView report() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("report/report");
		return mv;

	}

	@RequestMapping(value = "/reportWithInvoice", method = RequestMethod.GET)
	public ModelAndView report2() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("report/report2");
		return mv;

	}

	@RequestMapping(value = "/expiredreport", method = RequestMethod.GET)
	public ModelAndView Expiredreport() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("report/expiredreport");
		return mv;
	}

	@RequestMapping(value = "/customerreport", method = RequestMethod.GET)
	public ModelAndView CustomReport() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("report/customerreport");
		return mv;

	}

	@RequestMapping(value = "/customerreport", method = RequestMethod.POST)
	public ModelAndView CustomReportPost(@RequestParam("name") String customer) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();

		List<AppMeta> searchResults = searchservice.searchbyCustomerName(customer);
		mv.addObject("applications", searchResults);
		mv.addObject("userName", userName);
		mv.addObject("searchresult", true);
		mv.setViewName("report/customerreport");
		return mv;

	}

	@RequestMapping(value = "/getRentalReport", method = RequestMethod.GET)
	public ModelAndView GetRentalReport() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("report/rentalreport");
		return mv;

	}

	@RequestMapping(value = "/paymentReports", method = RequestMethod.GET)
	public ModelAndView getInvoiceReport() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("report/paidUnpaidInvoiceReport");
		return mv;

	}

	@RequestMapping(value = "/unpaidInvoice", method = RequestMethod.GET)
	public ModelAndView generateInvoice() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("report/unpaidInvoiceWord");
		return mv;
	}

//	@RequestMapping(value="/backup", method = RequestMethod.GET)
//	public ModelAndView backup() {
//		ModelAndView mv =  new ModelAndView();
//		mv.setViewName("search/backup");
//		return mv;
//		
//	}
//	@RequestMapping(value="/backup", method = RequestMethod.POST)
//	public ModelAndView backuped(@RequestParam("file") MultipartFile mfile, RedirectAttributes redirectAttributes) {
//		
//		 				try {
//		 					 File tmpFile = new File(System.getProperty("java.io.tmpdir") + System.getProperty("file.separator") + 
//		 							 mfile.getOriginalFilename());
//							mfile.transferTo(tmpFile);
//							Workbook workbook = WorkbookFactory.create(tmpFile);
//							Sheet sheet = workbook.getSheetAt(0);
//						    DataFormatter dataFormatter = new DataFormatter();
//								
//						      Iterator<Row> rowIterator = sheet.rowIterator();
//						        while (rowIterator.hasNext()) {
//						            Row row = rowIterator.next();
//
//						            // Now let's iterate over the columns of the current row
//						            Iterator<Cell> cellIterator = row.cellIterator();
//
//						            while (cellIterator.hasNext()) {
//						                Cell cell = cellIterator.next();
//						                String cellValue = dataFormatter.formatCellValue(cell);
//						            }
//						        }
//							
//							
//						} catch (IllegalStateException e) {
//							// TODO Auto-generated catch block
//							e.printStackTrace();
//						} catch (IOException e) {
//							// TODO Auto-generated catch block
//							e.printStackTrace();
//						} catch (InvalidFormatException e) {
//							// TODO Auto-generated catch block
//							e.printStackTrace();
//						}
//		
//		
//		
//		ModelAndView mv =  new ModelAndView();
//		mv.setViewName("search/backup");
//		return mv;
//		
//	}

	@RequestMapping(value = "/passwordChange", method = RequestMethod.GET)
	public ModelAndView passwordChange() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User users = userService.findUserByEmail(auth.getName());
		String userName = users.getName() + " " + users.getLastName();
		ModelAndView modelAndView = new ModelAndView();
		Password password = new Password();
		modelAndView.addObject("userName", userName);
		modelAndView.addObject("password", password);
		modelAndView.setViewName("passwordChange");
		return modelAndView;
	}

	@RequestMapping(value = "/passwordChange", method = RequestMethod.POST)
	public ModelAndView passwordChangeSave(@Valid @ModelAttribute("password") Password password,
			BindingResult bindingResult) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User users = userService.findUserByEmail(auth.getName());
		ModelAndView modelAndView = new ModelAndView();
		// modelAndView.setViewName("redirect:/admin/passwordChange");
		if (bindingResult.hasErrors()) {
			modelAndView.addObject("password", password);
			modelAndView.setViewName("passwordChange");
		}

		if (password.getNewPassword().equals(password.getConfirmPassword())) {
			if (bCryptPasswordEncoder.matches(password.getOldPassword(), users.getPassword())) {
				users.setPassword(bCryptPasswordEncoder.encode(password.getNewPassword()));
				userService.updatePassword(users);
				logger.info("USER NAME::" + auth.getName() + "paswordChanged");
				modelAndView.addObject("successMessage", "Password successfully Changed");
				modelAndView.addObject("password", new Password());
				modelAndView.setViewName("passwordChange");
			}

			else {
				bindingResult.rejectValue("oldPassword", "error.confirmPassword", "*incorrect password");
				modelAndView.addObject("password", password);
				modelAndView.setViewName("passwordChange");
			}

		} else {
			bindingResult.rejectValue("confirmPassword", "error.confirmPassword", "*confirm password not matching");
			modelAndView.addObject("password", password);
			modelAndView.setViewName("passwordChange");
		}

		String userName = users.getName() + " " + users.getLastName();
		modelAndView.addObject("userName", userName);

		return modelAndView;
	}

	@RequestMapping(value = "/user/remove")
	public @ResponseBody Map<String, String> remove(@RequestParam("userId") long userId, User user) {
		Map<String, String> response = new HashMap<String, String>();
		User userOld = userRepository.findById(userId);

		userOld.setLastName(userOld.getLastName());
		userOld.setName(userOld.getName());
		userOld.setDesignation(userOld.getDesignation());

		userOld.setActive(0);
		userOld.setStatus("deactive");
		userRepository.saveAndFlush(userOld);
		response.put("message", "User Successfully Removed");
//		response.put("title", "Cancelled");
		response.put("status", "success");
		return response;
	}

	@RequestMapping(value = "/classification/remove")
	public @ResponseBody Map<String, String> removeClassification(
			@RequestParam("classificationId") long classificationId, VehicleClassification user) {
		Map<String, String> response = new HashMap<String, String>();
		VehicleClassification vc = adminservice.getClassification(classificationId);

		vc.setClassification(vc.getClassification());
		vc.setFees(vc.getFees());
		vc.setIsActive(false);
		vc.setType(vc.getType());
		vc.setVehicleType(vc.getVehicleType());
		vc.setStatus("deactive");
		vehicleRep.saveAndFlush(vc);
		response.put("message", "classification Successfully Deactivated");
//		response.put("title", "Cancelled");
		response.put("status", "success");
		return response;
	}

	@RequestMapping(value = "/misc/remove")
	public @ResponseBody Map<String, String> removeMisc(@RequestParam("miscId") long miscId, MiscellaneousFee misc) {
		Map<String, String> response = new HashMap<String, String>();

		MiscellaneousFee miscFee = adminservice.getMiscellaneousFee(miscId);

		miscFee.setExtra_fee(miscFee.getExtra_fee());
		miscFee.setName(miscFee.getName());
		miscFee.setStatus("deactive");

		miscRep.saveAndFlush(miscFee);
		response.put("message", "Miscellaneous Successfully Deactivated");
//		response.put("title", "Cancelled");
		response.put("status", "success");
		return response;
	}
	
	@RequestMapping(value = "/privacy-policy" ,method = RequestMethod.GET)
	public ModelAndView getPrivacyPolicy() {
//		System.out.println("Privacy method has called");
		ModelAndView view = new ModelAndView();
		view.setViewName("privacy");
		return view;
		
	}

}
