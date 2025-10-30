package com.nauru.vehicle.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.ServletContext;

import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.vehicle.configuration.MediaPath;
import com.nauru.vehicle.model.LicenseInfo;
import com.nauru.vehicle.serviceImpl.LicenseServiceImpl;

@Controller
@RequestMapping("/license")
public class LicenseController {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private LicenseServiceImpl licenseSerImpl;

	@Autowired
	ServletContext servletContext;

	@PersistenceContext
	private EntityManager entitymanager;

	@RequestMapping(value = { "/application/new" }, method = RequestMethod.GET)
	public ModelAndView newApplication() {
		ModelAndView modelview = new ModelAndView();
		LicenseInfo license = new LicenseInfo();

		long count = licenseSerImpl.countLisence();
//		if (count == 0) {
//			count = 01;
//		}
		license.setLicenseRegNo("LC_No_0" + String.valueOf(count));
		license.setLearnerRegNo("LRN_NO_0" + String.valueOf(count));
		modelview.addObject("license", license);
		modelview.setViewName("license/new_license");
		return modelview;
	}

	@RequestMapping(value = { "/application/new" }, method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> newLicense(@RequestBody LicenseInfo license, BindingResult bindingResult) {
		ModelAndView modelview = new ModelAndView();

		Map<String, String> response = new HashMap<String, String>();

		String type1 = license.getApplicationLevel();

		LicenseInfo licenseObj = licenseSerImpl.getMail(license.getEmail());
		if (licenseObj != null) {
			bindingResult.rejectValue("email", "error.license",
					"There is already a user registered with the email provided");
		}
		if (bindingResult.hasErrors()) {
			modelview.setViewName("license/new_license");
		} else {
			Date date = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
			formatter = new SimpleDateFormat("yyyy-MM-dd");
			String strDate = formatter.format(date);
			System.out.println("Date Format with dd-M-yyyy hh:mm:ss : " + strDate);

			license.setType("New Application");
			license.setStatus("0");

			if (type1.equals("1")) {
				license.setLearnerRegNo("0");
				license.setLearnerFee(0);
			} else if (type1.equals("0")) {
				license.setLicenseRegNo("0");
				license.setLicenseFee(0);
			}
			license.setRegDate(strDate);
			licenseSerImpl.saveLicense(license);
			List<LicenseInfo> listObj = new ArrayList<>();
			listObj = licenseSerImpl.listLicense();
//			modelview.addObject("applications", listObj);
//			modelview.setViewName("license/listLicense");
		}

		return response;
	}

	@RequestMapping(value = { "/list/application" }, method = RequestMethod.GET)
//	@ResponseBody
	public ModelAndView licenseList() {
		ModelAndView modelview = new ModelAndView();
		List<LicenseInfo> listObj = new ArrayList<>();
		listObj = licenseSerImpl.listLicense();
		modelview.addObject("applications", listObj);
		modelview.setViewName("license/listLicense");
		return modelview;
	}

	@RequestMapping(value = "/edit/{id}", method = RequestMethod.GET)
	public ModelAndView editLicense(@PathVariable int id) {

		ModelAndView mv = new ModelAndView();
		LicenseInfo licenseObj = null;
		licenseObj = licenseSerImpl.getLicenseInfo(id);
		mv.addObject("license", licenseObj);
		mv.setViewName("license/edit_license");
		return mv;
	}

	@RequestMapping(value = { "/application/edit" }, method = RequestMethod.GET)
	public ModelAndView editApplication() {
		ModelAndView modelview = new ModelAndView();
		LicenseInfo license = new LicenseInfo();
		List<LicenseInfo> listObj = new ArrayList<>();
		listObj = licenseSerImpl.listLicense();
		modelview.addObject("applications", listObj);
		modelview.addObject("license", license);
		modelview.setViewName("license/listLicense");
		return modelview;
	}

	@RequestMapping(value = { "/application/edit" }, method = RequestMethod.POST)
	public ModelAndView updateLicense(@ModelAttribute("license") LicenseInfo license, BindingResult bindingResult,
			MultipartHttpServletRequest request) {
		ModelAndView modelview = new ModelAndView();
		MultipartFile multipartFile = request.getFile("file");
		String filename = multipartFile.getOriginalFilename();

		// System.out.println("DASDADSADA::::"+multipartFile.getOriginalFilename().replace(filename,newFilename));
		String extension = FilenameUtils.getExtension(multipartFile.getOriginalFilename());
		// System.out.println("Extension::"+extension);
//	        String SignatureName=multipartFile.getOriginalFilename()+"_license."+extension;
		String SignatureName = multipartFile.getOriginalFilename();

//		LicenseInfo licenseObj=licenseSerImpl.getMail(license.getEmail());
//		if (licenseObj != null ) {
//			bindingResult
//					.rejectValue("email", "error.license",
//							"There is already a user registered with the email provided");
//		}
		if (filename.length() <= 0) {
			bindingResult.rejectValue("examPaper", "error.license", "*Please Upload Signature");
		}

		if (bindingResult.hasErrors()) {
			modelview.setViewName("license/edit_license");

		} else {
			if (filename.length() > 0) {

				String webappRoot = servletContext.getRealPath("/resources/static/images/");
				String realpath = servletContext.getRealPath("/");
				System.out.println("REakl path::" + realpath);
				String path = MediaPath.PDfPath;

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
				license.setExamPaper(name);
				license.setStatus("2");
//	        	 license.
				licenseSerImpl.saveLicense(license);
				List<LicenseInfo> listObj = new ArrayList<>();
				listObj = licenseSerImpl.listLicense();
				modelview.addObject("applications", listObj);
				modelview.setViewName("license/listLicense");
			}

		}
		return modelview;
	}

	@RequestMapping(value = "/view/{id}", method = RequestMethod.GET)
	public ModelAndView viewLicense(@PathVariable int id) {

		ModelAndView mv = new ModelAndView();
		LicenseInfo licenseObj = null;
		licenseObj = licenseSerImpl.getLicenseInfo(id);
		mv.addObject("license", licenseObj);
		mv.setViewName("license/view_license");
		return mv;
	}

}
