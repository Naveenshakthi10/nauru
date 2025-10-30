package com.nauru.vehicle.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletContext;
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
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.configuration.MediaPath;
import com.nauru.vehicle.model.ApprovalSettingUpdateDetails;
import com.nauru.vehicle.model.MiscellaneousFee;
import com.nauru.vehicle.model.Role;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.model.VehicleClassification;
import com.nauru.vehicle.repository.VehicleClassificationRepositoryPaging;
import com.nauru.vehicle.service.Adminservice;
import com.nauru.vehicle.service.UserService;

@Controller()
@RequestMapping("/admin")
public class AdminController {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	VehicleClassificationRepositoryPaging VehicleClassificationRepositoryPaging;

	@Autowired
	private UserService userService;

	@Autowired
	private Adminservice adminservice;

	@Autowired
	ServletContext servletContext;

	@RequestMapping(value = "/vehicle/settings", method = RequestMethod.GET)
	public ModelAndView adminSettings() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		System.out.println("USER NAME::" + auth.getName());
		User user = userService.findUserByEmail(auth.getName());
		System.out.println(
				" Name by email:::" + user.getName() + "userId::" + user.getId() + "::userRole" + user.getRoles());
		System.out.println(" ID of user:::" + user.getId());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		Settings settings = adminservice.getsettings();
		mv.addObject("userName", userName);
		mv.addObject("settings", settings);
		mv.setViewName("admin/settings");
		return mv;
	}

	@RequestMapping(value = "/vehicle/settings", method = RequestMethod.POST)
	public ModelAndView PostadminSettings(@Valid Settings settings, BindingResult result) {
		ModelAndView mv = new ModelAndView();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String policy = String.valueOf(settings.getPolicyNumber());
		String invoice = String.valueOf(settings.getInvoiceNumber());
		String invoiceYear = settings.getInvoiceYear();

		if (policy.equals("0") || policy.equals("null")) {
			mv.addObject("policyNumber", "please fill policy number");
			mv.setViewName("admin/settings");
			return mv;
		}
		if (invoice.equals("0") || invoice.equals("null")) {
			mv.addObject("invoiceNumber", "please fill invoice number");
			mv.setViewName("admin/settings");
			return mv;
		}
//		------------------------------------------------------------
		if (invoiceYear.equals("0") || invoiceYear.equals("null") || invoiceYear.equals("")) {
			mv.addObject("invoiceYear", "please fill invoice Year");
			mv.setViewName("admin/settings");
			return mv;
		}
//		----------------------------------------------------------------
		if (result.hasErrors()) {
			mv.addObject("settings", settings);
			mv.setViewName("admin/settings");
		} else {
			LocalDateTime myDateObj = LocalDateTime.now();
			System.out.println("Before formatting: " + myDateObj);
			DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

			String formattedDate = myDateObj.format(myFormatObj);
			System.out.println("After formatting: " + formattedDate);

			ApprovalSettingUpdateDetails app = new ApprovalSettingUpdateDetails();
			app.setInvoiceNumber(String.valueOf(settings.getInvoiceNumber()));
			app.setIsApproval(String.valueOf(settings.getIsApproval()));
			app.setIsPro_rate(String.valueOf(settings.getIsProRate()));
			app.setPolicyNumber(String.valueOf(settings.getPolicyNumber()));
			app.setUserName(String.valueOf(user.getName()));
			app.setUser(user);
			app.setDate(formattedDate);
			adminservice.saveupdateSettings(app);

			System.out.println("Posted Loop");
			Settings postedSettings = adminservice.saveSettings(settings);
			mv.addObject("settings", postedSettings);
			mv.addObject("SettingsSuccess", "Settings updated Successfully");
			mv.setViewName("admin/settings");
		}
		return mv;
	}

	@RequestMapping(value = "/users/list", method = RequestMethod.GET)
	public ModelAndView getUsersLists() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		System.out.println("USER NAME::" + auth.getName());
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		List<User> users = userService.getUsers();

		for (int i = 0; i < users.size(); i++) {
			// Print all elements of List
			System.out.println(String.valueOf(users.get(i).getRoles()));
			System.out.println(users.get(i).getName());
		}
		Collections.reverse(users);
		mv.addObject("userName", userName);
		mv.addObject("users", users);
		mv.setViewName("admin/listusers");
		return mv;
	}

	@RequestMapping(value = "/users/edit/{id}", method = RequestMethod.GET)
	public ModelAndView editUser(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		System.out.println("USER NAME::" + auth.getName());
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		User users = userService.getUserbyId(id);
		mv.addObject("userName", userName);
		mv.addObject("user", users);
		mv.addObject("userSignature", users.getSignature());

		mv.addObject("signPath", "/sign/" + users.getSignature());
		Iterator<Role> iterator = users.getRoles().iterator();
		String role = "No";
		while (iterator.hasNext()) {
			role = iterator.next().getRole();
		}
		mv.addObject("roless", role);
		mv.setViewName("admin/editUser");
		return mv;
	}

	@RequestMapping(value = "/users/edit", method = RequestMethod.POST)
	public ModelAndView editUserpost(@Valid @ModelAttribute("user") User user, BindingResult bindingResult,
			@RequestParam String registrationRole, MultipartHttpServletRequest request) {

		ModelAndView mv = new ModelAndView("redirect:/admin/users/list");
//		if (bindingResult.hasErrors() && ! bindingResult.getFieldError("password").getRejectedValue().equals("user")) {
//			System.out.println("Validation Error creating user");
//			//	mv.addObject("user",user);
//			// mv.setViewName("registration");
//		} else 
//	{
		String newFilename = user.getName() + user.getLastName();

		MultipartFile multipartFile = request.getFile("file");
		String filename = multipartFile.getOriginalFilename();

		String extension = FilenameUtils.getExtension(multipartFile.getOriginalFilename());
		String SignatureName = multipartFile.getOriginalFilename().replace(filename, newFilename) + "." + extension;

		if (filename.length() > 0) {
			System.out.println("File Name :" + filename);
			String webappRoot = servletContext.getRealPath("/resources/static/images/");
			String realpath = servletContext.getRealPath("/");
			System.out.println("REakl path::" + realpath);
			String path = MediaPath.SignaturePath;

			System.out.println("webapp nd file name::" + path + filename);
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
			System.out.println("SIGNATURE NAME:::" + name);
			System.out.println("Name is :" + name);
			user.setSignature(name);
		} else {
			user.setSignature(userService.getUserbyId(user.getId()).getSignature());
			System.out.println("AAAAAAA" + user.getSignature());
		}
		// }
		// ModelAndView mv = new ModelAndView("redirect:/admin/users/list");
		userService.updateUser(user, registrationRole);
		return mv;
	}

	@RequestMapping(value = "/users/delete/{id}", method = RequestMethod.GET) /// {id} @PathVariable Long id
	public ModelAndView deleteuserEdit(@PathVariable(value = "id") Long id) {
		System.out.println("inside delete::" + id);
		userService.deleteUser(id);
		return new ModelAndView("redirect:/admin/users/list");

	}

	@RequestMapping(value = "/vehicle/classification/new", method = RequestMethod.GET)
	public ModelAndView newClassification() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.addObject("classification", new VehicleClassification());
		mv.setViewName("admin/newclassification");
		return mv;
	}

	@RequestMapping(value = "/vehicle/classification/edit/{id}", method = RequestMethod.GET)
	public ModelAndView editClassification(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		VehicleClassification vc = adminservice.getClassification(id);
		mv.addObject("userName", userName);
		mv.addObject("classification", vc);
		mv.setViewName("admin/newclassification");
		return mv;
	}

	@RequestMapping(value = "/vehicle/classification/view/{id}", method = RequestMethod.GET)
	public ModelAndView viewClassification(@PathVariable Long id) {
		ModelAndView mv = new ModelAndView();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		VehicleClassification vc = adminservice.getClassification(id);
		mv.addObject("userName", userName);
		mv.addObject("classification", vc);
		mv.setViewName("admin/viewclassification");
		return mv;
	}

	@RequestMapping(value = "/vehicle/classification/new", method = RequestMethod.POST)
	public ModelAndView newclassification(@Valid @ModelAttribute("classification") VehicleClassification classification,
			BindingResult binding) {
		ModelAndView mv = new ModelAndView();
		logger.info("Posted Classification");
		if (binding.hasErrors()) {
			mv.addObject("classification", classification);
			mv.setViewName("admin/newclassification");
		} else {
			classification.setIsActive(true);
			adminservice.saveClassification(classification);
			mv.setViewName("admin/newclassification");
			mv.addObject("classification", new VehicleClassification());
			mv.addObject("succClass", "Successfully added");

		}
		return mv;
	}

	@RequestMapping(value = "/vehicle/classification/lists", method = RequestMethod.GET)
	public ModelAndView listClassifications(
			@PageableDefault(sort = "id", direction = Sort.Direction.DESC, size = 10) Pageable pageable,
			@RequestParam(value = "status", required = false, defaultValue = "0") int filterby) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView modelview = new ModelAndView();
		Page<VehicleClassification> allClassifications = VehicleClassificationRepositoryPaging.findAll(pageable);
		// List<VehicleClassification> allClassifications =
		// adminservice.getAllClassifications();
		modelview.addObject("userName", userName);
		modelview.addObject("user", user);
		modelview.addObject("classifications", allClassifications);
		modelview.setViewName("admin/listclassification");
		return modelview;
	}

	/* Add/Edit/Delete Miscellaneous Fees */

	@RequestMapping(value = "/vehicle/miscellaneous/fee/add", method = RequestMethod.GET)
	public ModelAndView newMiscellaneous() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.addObject("Miscellaneous", new MiscellaneousFee());
		mv.setViewName("admin/newMiscellaneous");
		return mv;
	}

	@RequestMapping(value = "/vehicle/miscellaneous/fee/add", method = RequestMethod.POST)
	public ModelAndView postnewMiscellaneous(@Valid @ModelAttribute("Miscellaneous") MiscellaneousFee miscFee,
			BindingResult binding) {
		ModelAndView mv = new ModelAndView();
		if (binding.hasErrors()) {
			mv.addObject("Miscellaneous", miscFee);
			mv.setViewName("admin/newMiscellaneous");
		} else {
			adminservice.saveMiscellaneousfee(miscFee);
			mv.addObject("miscSucess", "Successfully added");
			mv.setViewName("admin/newMiscellaneous");
		}
		return mv;
	}

	@RequestMapping(value = "/vehicle/miscellaneous/fee/edit/{id}", method = RequestMethod.GET)
	public ModelAndView editMiscellaneous(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		MiscellaneousFee miscFee = adminservice.getMiscellaneousFee(id);
		mv.addObject("userName", userName);
		mv.addObject("Miscellaneous", miscFee);
		mv.setViewName("admin/newMiscellaneous");
		return mv;
	}

	@RequestMapping(value = "/vehicle/miscellaneous/fee/view/{id}", method = RequestMethod.GET)
	public ModelAndView viewMiscellaneous(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		MiscellaneousFee miscFee = adminservice.getMiscellaneousFee(id);
		mv.addObject("userName", userName);
		mv.addObject("Miscellaneous", miscFee);
		mv.setViewName("admin/viewMiscellaneous");
		return mv;
	}

	@RequestMapping(value = "/vehicle/miscellaneous/fee/list", method = RequestMethod.GET)
	public ModelAndView listMiscellaneous() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		List<MiscellaneousFee> miscFees = adminservice.listMiscellaneousFee();
		Collections.reverse(miscFees);
		mv.addObject("userName", userName);
		mv.addObject("listMiscFees", miscFees);
		mv.setViewName("admin/listMiscellaneous");
		return mv;
	}

	/* Add/Edit/Delete Miscellaneous Fees* ------- END */

	@RequestMapping(value = "/users/view/{id}", method = RequestMethod.GET)
	public ModelAndView viewApplication(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		User users = userService.getUserbyId(id);
		mv.addObject("userName", userName);
		mv.addObject("user", users);
		int activity = users.getActive();
		String act;
		if (activity == 1) {
			act = "Yes";
		} else {
			act = "No";
		}
		mv.addObject("signPath", "/sign/" + users.getSignature());
		Iterator<Role> iterator = users.getRoles().iterator();
		String role = "No";
		while (iterator.hasNext()) {
			role = iterator.next().getRole();
		}
		mv.addObject("roless", role);
		mv.addObject("active", act);
		mv.setViewName("admin/viewUser");
		return mv;

	}

}
