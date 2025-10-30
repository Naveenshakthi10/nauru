package com.nauru.visa.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.annotation.Resource;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.beans.propertyeditors.CustomNumberEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.BlacklIstedInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.DeportedInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.OverStayedInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Sponsorinfo;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.TravelBanInfo;
import com.nauru.visa.models.UserToken;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.utils.MediaPath;

@Controller
@RequestMapping(value="/admin")
public class AdminController {
	
	@Autowired
	public AuthenticationService authenticationservice;
	
	@Autowired
	public AdminService adminservice;
	
	@Autowired
	public VisaApplicationService visaapplicationservice;
	@Autowired
	ServletContext servletContext;
	@Autowired
	public AuthenticationService authenticationService;
	@Autowired
	@Resource(name="banlistSearchArrival")
	Map<String, String> searchList;
	@Autowired
	@Resource(name="sponsorlistSearch")
	Map<String, String> SponsorSearchList;
	@Autowired
	@Resource(name="overstaylistSearchArrival")
	Map<String, String> overStayserachList;
	@Autowired
	@Resource(name="listSearch")
	Map<String, String> searchdeactiveList; 
	
	
	@InitBinder
    public void initBinder(WebDataBinder binder) {
		
		//CustomDateEditor editor = new Cu
        CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
        binder.registerCustomEditor(Date.class, editor);
        
        DecimalFormat decimalFormat = new DecimalFormat();
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator(',');
        decimalFormat.setDecimalFormatSymbols(symbols);
        decimalFormat.setMaximumFractionDigits(2);

        binder.registerCustomEditor(Float.class, 
             new CustomNumberEditor(Float.class, decimalFormat, true));
    }
	
	private Logger logger=Logger.getLogger(AdminController.class);
	
	
	@RequestMapping(value="/listusers", method=RequestMethod.GET)
	public ModelAndView listUsers(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		System.out.println("user name:"+user.getName());
		ModelAndView modelview = new ModelAndView("admin/list_users");
		List<Users> allUsers = adminservice.getAllUsers();
		modelview.addObject("user", user);
		modelview.addObject("users", allUsers);
		return modelview;
	}
	
	@RequestMapping(value="/blacklisted", method=RequestMethod.GET)
	public ModelAndView blacklisted(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		List<BlacklIstedInfo> bl_list = adminservice.getAllBlacklisted();
		//ModelAndView modelview = new ModelAndView("admin/blacklist_form");
		ModelAndView modelview = new ModelAndView("admin/blacklistNew");
		modelview.addObject("user", user);
		modelview.addObject("listall", bl_list);
		modelview.addObject("blacklistInfo", new BlacklIstedInfo());
		return modelview;
		
	}
	
	@RequestMapping(value="/list/blacklisted", method=RequestMethod.GET)
	public ModelAndView listAllblacklisted(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		List<BlacklIstedInfo> bl_list = adminservice.getAllBlacklisted();
		Collections.reverse(bl_list);
		ModelAndView modelview = new ModelAndView("admin/blacklist_form");
		modelview.addObject("user", user);
		modelview.addObject("listall", bl_list);
		modelview.addObject("searchList", searchList);
		logger.info("************************* Blacklist form get by:::"+user.getName()+"**************************");
		return modelview;
	}
	
	@RequestMapping(value="/blacklisted/view/{id}", method=RequestMethod.GET)
	public ModelAndView Viewblacklisted( HttpServletRequest request,@PathVariable Long id){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		System.out.println("black id :"+id);
		BlacklIstedInfo blackinfo=adminservice.getBlacklistedbyID(id);
		//List<BlacklIstedInfo> bl_list = adminservice.getAllBlacklisted();
		ModelAndView modelview = new ModelAndView("admin/blacklisted_view");
		modelview.addObject("blacklistInfo", blackinfo);
		modelview.addObject("user", user);
		//modelview.addObject("listall", bl_list);
		return modelview;
	}
	
	@RequestMapping(value="/allcountries", method=RequestMethod.GET)
	public ModelAndView getAllCountries(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		ModelAndView modelview = new ModelAndView("admin/list_countries");
		List<CountryInfo> countries = adminservice.getallCountries();
		modelview.addObject("user", user);
		modelview.addObject("countries", countries);
		return modelview;
	}
	@RequestMapping(value="/countries/edit/country/{id}", method=RequestMethod.GET)
	public ModelAndView editCountry(@PathVariable Long id,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		ModelAndView modelview  = new ModelAndView("admin/edit_country");
		CountryInfo countryInfo = adminservice.getCountry(id);
		modelview.addObject("user", user);
		modelview.addObject("country", countryInfo);
		modelview.addObject("id", id);
		return modelview;
		
	}
	@RequestMapping(value="/countries/add/country", method=RequestMethod.GET)
	public ModelAndView addCountry(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		ModelAndView modelview = new ModelAndView("admin/edit_country");
		modelview.addObject("user", user);
		modelview.addObject("country", new CountryInfo());
		return modelview;
	}
	
	@RequestMapping(value="/countries/processform/{id}", method=RequestMethod.POST)
	public ModelAndView processCountryForm(@ModelAttribute CountryInfo country, BindingResult result, HttpServletRequest request){
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
			Long retId = adminservice.updateCountry(country);
			System.out.println("Returned Id is :"+retId);
		return new ModelAndView("redirect:/admin/countries/view/country/"+retId);
	}
	
	@RequestMapping(value="/countries/processform/", method=RequestMethod.POST)
	public ModelAndView addProcessForm(@ModelAttribute CountryInfo country, BindingResult result ){
		if(result.hasErrors()){
			System.out.println("Has Errors");
		}
		Long retId = adminservice.saveCountry(country);
		return new ModelAndView("redirect:/admin/countries/view/country/"+retId);
	}
	
	@RequestMapping(value="/countries/view/country/{id}", method=RequestMethod.GET)
	public ModelAndView viewCountry(@PathVariable Long id,HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		ModelAndView modelview  = new ModelAndView("admin/view_country");
		CountryInfo countryInfo = adminservice.getCountry(id);
		modelview.addObject("user", user);
		modelview.addObject("country", countryInfo);
		modelview.addObject("id", id);
		return modelview;
		
	}
	
	@RequestMapping(value="/users/edit/{id}", method=RequestMethod.GET)
	public ModelAndView editblacklisted(@PathVariable Long id,HttpServletRequest request){
		System.out.println("Id is:"+id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id);
		Users user_info = adminservice.getUser(id);
		
		System.out.println("User Created date is GET :"+user_info.getCreate_date());
		 ModelAndView modelview = new ModelAndView("admin/edit_user");
		  modelview.addObject("user_obj", user_info);
		  List<Roles> roles = authenticationservice.allRoles();
		  modelview.addObject("user", user);
		  modelview.addObject("roles", roles);
		  modelview.addObject("id",id);
		  modelview.addObject("signature", user_info.getSignature());

		  //return new ModelAndView("add_user", "user_obj", new Users());
		  logger.info("****************USER NAME IN EDIT USER get by:::"+user.getName());
		  System.out.println("New Commit for Git Integeration"+user.getName());
		  return modelview;
		
		
	}
	
	@RequestMapping(value="/users/edit/{id}", method=RequestMethod.POST)
	public ModelAndView processuserEdit(@PathVariable Long id,@ModelAttribute Users user ,@RequestParam(value="file",required=false) MultipartFile file, BindingResult result,HttpServletRequest request){
		System.out.println("CONFIRM PASS"+user.getCon_password());
		System.out.println("Id is:"+id);
		
		Long user_idd = (Long) request.getSession().getAttribute("USERID");
		Users user1 = authenticationservice.getuser(user_idd);
		
		System.out.println("User Created date is POST :"+user.getCreate_date());
		Users user_info = adminservice.getUser(id);
		//Copy the existing fields 
		//to the new fields
		System.out.println("confirm value:"+user.getCon_password());
		//System.out.println("Issued Director is : "+user.isIssue_director());
		user.setCreate_date(user_info.getCreate_date());
		//String hashedconpassword=authenticationservice.generate_hash(user_info.getCon_password());
		//String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath=MediaPath.UploadPath;
		if(file != null){
			System.out.println("File is Null");
		
		if(!file.getOriginalFilename().trim().equals("") ){
			MultipartFile multipart = file;
			String filename = multipart.getOriginalFilename();
			System.out.println("FileName is "+filename);
			try {
				multipart.transferTo(new File(uploadpath + filename));
			} catch (IllegalStateException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("File Name is :"+filename);
			//overstayedinfo.setRemoval_filename(filename);
			user.setSignature(filename);
		}
		}

		String conpass=user.getCon_password();
		System.out.println("confirm password value  in edit:"+conpass);
		if(user.getCon_password().equals("")){
			System.out.println("conpass value:"+conpass);
			user.setPassword(user_info.getPassword());
		}
		if(!user.getCon_password().equals(""))
		{
			System.out.println("INSIDE PASSWORD NOT NULL");
			String hashedpassword = authenticationservice.generate_hash(user.getCon_password());
			System.out.println("hashcode"+hashedpassword);
			user.setPassword(hashedpassword);
		}
		
		
		System.out.println("reset password value="+user.getPassword());
		System.out.println("newpassword:"+user_info.getNew_password());
		long time = System.currentTimeMillis();
		  java.sql.Date date = new java.sql.Date(time);
		  user.setWrite_date(date);
		  System.out.println("Active user is :"+user.getIs_active());
		 
		  
		  @SuppressWarnings("unused")
		 
		Long user_id = adminservice.updateUser(user);
		  System.out.println("EDITTED ID"+user_id);
		  Users u=adminservice.getUser(user_id);
		  System.out.println("AFTER EDITING PASSWORD"+u.getPassword());
		  logger.info("****************USER NAME IN EDIT USER submit by:::"+user1.getName());  
		return new ModelAndView("redirect:/admin/listusers");
		
	}
	
	@RequestMapping(value="/users/delete", method=RequestMethod.GET)///{id}   @PathVariable Long id
	public ModelAndView deleteuserEdit(@RequestParam (value="id") Long id, HttpServletRequest request){
		System.out.println("User Id is:"+id);
		Long user_idd = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_idd);
		@SuppressWarnings("unused")
		Long user_id = adminservice.deleteUser(id);
		logger.info("******************* User deleted by:::"+user.getName());
		return new ModelAndView("redirect:/admin/listusers");
		
	}
	
	@RequestMapping(value="/blacklisted", method=RequestMethod.POST)
	public ModelAndView processblacklisted(@ModelAttribute("blacklistInfo") @Valid BlacklIstedInfo blacklistInfo, @RequestParam("file") MultipartFile file, BindingResult result,HttpServletRequest request){
		if(result.hasErrors()){
			System.out.println("System has errors"+result.toString());
			return new ModelAndView("admin/blacklist_form");
		}
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
	//	String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath=MediaPath.UploadPath;
		if(!file.getOriginalFilename().trim().equals("")){
			MultipartFile multipart = file;
			String filename = multipart.getOriginalFilename();
			System.out.println("FileName is "+filename);
			try {
				multipart.transferTo(new File(uploadpath + filename));
			} catch (IllegalStateException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			blacklistInfo.setFile_name(filename);
		}
		adminservice.saveBlackListed(blacklistInfo);
		ModelAndView modelview = new ModelAndView("redirect:/admin/list/blacklisted");
		logger.info("************************** Blacklisted by:::"+user.getName()+"*********************************");
		return modelview;
		
	}
	
	@RequestMapping(value="/blacklisted/delete/{id}", method=RequestMethod.GET)
	public ModelAndView deleteBlacklisted(@PathVariable Long id,HttpServletRequest request){
		System.out.println("Id is:"+id);
		Long user_idd = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_idd);
		@SuppressWarnings("unused")
		Long user_id = adminservice.deleteBlacklisted(id);
		logger.info("****************************** Blacklisted delete get by:::"+user.getName()+"*********************************");
		return new ModelAndView("redirect:/admin/list/blacklisted");
	}
	
	//blacklisted edit get 
	@RequestMapping(value="/blacklisted/edit/{id}", method=RequestMethod.GET)
	public ModelAndView editBlacklisted(@PathVariable Long id, HttpServletRequest request){
		System.out.println("Inside Black list edit Id is:"+id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		ModelAndView model= new ModelAndView("admin/edit_blacklist");
		
		BlacklIstedInfo black=adminservice.getBlacklistedbyID(id);
		model.addObject("blacklistInfo", black);
		model.addObject("id", id);
		logger.info("*************************************Blacklist edit get by:::"+user.getName()+"*******************************");
		return model;
	}
	
	//blacklisted edit preview
	@RequestMapping(value="/blacklisted/edit/preview/{id}", method=RequestMethod.POST)
	public ModelAndView editPreviewBlacklisted(@ModelAttribute("blacklistInfo") @Valid BlacklIstedInfo blacklistInfo, @RequestParam("file") MultipartFile file, BindingResult result, @PathVariable Long id){
		System.out.println("Inside Black list edit preview Id is:"+id);
		if(result.hasErrors()){
			System.out.println("System has errors"+result.toString());
			return new ModelAndView("admin/blacklist_form");
		}
	//	String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath=MediaPath.UploadPath;
		if(!file.getOriginalFilename().trim().equals("")){
			MultipartFile multipart = file;
			String filename = multipart.getOriginalFilename();
			System.out.println("FileName is "+filename);
			try {
				multipart.transferTo(new File(uploadpath + filename));
			} catch (IllegalStateException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			blacklistInfo.setRemoval_filename(filename);
		}
		ModelAndView model= new ModelAndView("admin/edit_blacklist_preview");
		System.out.println("file name is"+file);
		//BlacklIstedInfo black=adminservice.getBlacklistedbyID(id);
		model.addObject("blacklistInfo", blacklistInfo);
		model.addObject("id", id);
		return model;
	}
	//blacklisted edit submit
	@RequestMapping(value="/blacklisted/edit/preview/submit/{id}", method=RequestMethod.POST)
	public ModelAndView editSubmitBlacklisted(@ModelAttribute("blacklistInfo") @Valid BlacklIstedInfo blacklistInfo,@RequestParam("file") MultipartFile file,BindingResult result, @PathVariable Long id,HttpServletRequest request){
		System.out.println("Inside Black list edit submit Id is:"+id);
		System.out.println("file name"+blacklistInfo.getFile_name());
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		if(result.hasErrors()){
			System.out.println("System has errors"+result.toString());
			return new ModelAndView("admin/blacklist_form");
		}
	//	String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath=MediaPath.UploadPath;
		
		if(!file.getOriginalFilename().trim().equals("")){
			MultipartFile multipart = file;
			String filename = multipart.getOriginalFilename();
			System.out.println("FileName is "+filename);
			try {
				multipart.transferTo(new File(uploadpath + filename));
			} catch (IllegalStateException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			blacklistInfo.setRemoval_filename(filename);
		}
		
		System.out.println("file name is"+blacklistInfo.getRemoval_filename());
		blacklistInfo.setStatus(1);
		Long edit_id=adminservice.updateBlacklisted(blacklistInfo);
		System.out.println("edited id"+edit_id);
		logger.info("************************************Blacklist edit submitted by:::"+user.getName()+"******************************");
		return new ModelAndView("redirect:/admin/list/blacklisted");
	}
	
	
	@RequestMapping(value="/adduser", method = RequestMethod.GET)
	  public ModelAndView add_user(HttpServletRequest request){
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationservice.getuser(user_id); 
		ModelAndView modelview = new ModelAndView("add_user");
		  modelview.addObject("user_obj", new Users());
		  List<Roles> roles = authenticationservice.allRoles();
		  modelview.addObject("roles", roles);
		  modelview.addObject("user", user);
		  logger.info("************************ user name in add user GET by:::"+user.getName()+"*************************");
		  //return new ModelAndView("add_user", "user_obj", new Users());
		  System.out.println("From Admin Controller");
		  return modelview;
	  }
	
	//process Add user 
	  @RequestMapping(value="/adduser", method = RequestMethod.POST)
	  public ModelAndView process_add_user( @ModelAttribute("user_obj") Users user , BindingResult result){
		  System.out.println("inside add");
		  //check is users exists
		  if(authenticationservice.checkEmailExists(user.getEmail())){
			  result.rejectValue("email", "users.email.alreadyexists");
		  }
		  
		  
		  if(result.hasErrors()){
			  System.out.println(result.toString());
			  ModelAndView modelview = new ModelAndView("add_user");
			  modelview.addObject("user_obj", user);
			  List<Roles> roles = authenticationservice.allRoles();
			  modelview.addObject("roles", roles);
			  return modelview;
		  }
		 
		  
		 
		  long time = System.currentTimeMillis();
		  java.sql.Date date = new java.sql.Date(time);
		  user.setCreate_date(date);
		  user.setWrite_date(date);
		  user.setIs_active(1);
		  String hashedpassword = authenticationservice.generate_hash(user.getPassword());
		  user.setPassword(hashedpassword);
		  Long user_id = authenticationservice.add_user(user);
		  logger.info("**********************User name in ADD USER submit:::::"+user.getName()+"**********************");
		return new ModelAndView("redirect:/admin/listusers");
	  }
	  
	  //Process Visa Types
	  
	  @RequestMapping(value="/visatypes", method=RequestMethod.GET)
		public ModelAndView visatypes(HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  	List<VisaTypeInfo> vis_types = adminservice.getAllVisaTypes();
		  	List<TemplatesInfo> visaTemplates = adminservice.getTemplatebyType("visa_letter");
		  	List<TemplatesInfo> invoiceTemplates = adminservice.getTemplatebyType("invoice_template");
		  	List<TemplatesInfo> reevidenceTemplates = adminservice.getTemplatebyType("reevidence_template");

		  	ModelAndView modelview = new ModelAndView("admin/visa_types");
		  	modelview.addObject("user", user);
			modelview.addObject("alltypes", vis_types);
			modelview.addObject("visaTemplates", visaTemplates);
			modelview.addObject("invoiceTemplates", invoiceTemplates);
			modelview.addObject("reevidenceTemplates", reevidenceTemplates);
			modelview.addObject("visatypeinfo", new VisaTypeInfo());
			return modelview;
			
		}
	  
	    @RequestMapping(value="/visatypes/edit/{id}", method=RequestMethod.GET)
		public ModelAndView editVisaTypes(@PathVariable Long id,HttpServletRequest request){
	    	Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  	VisaTypeInfo vis_type = adminservice.getVisaType(id);
		  	List<TemplatesInfo> visaTemplates = adminservice.getTemplatebyType("visa_letter");
		  	List<TemplatesInfo> invoiceTemplates = adminservice.getTemplatebyType("invoice_template");
		  	List<TemplatesInfo> reevidenceTemplates = adminservice.getTemplatebyType("reevidence_template");

			ModelAndView modelview = new ModelAndView("admin/edit_visa_types");
			modelview.addObject("visaTemplates", visaTemplates);
			modelview.addObject("invoiceTemplates", invoiceTemplates);
			modelview.addObject("reevidenceTemplates", reevidenceTemplates);

			modelview.addObject("user", user);
			modelview.addObject("visatypeinfo", vis_type);
			return modelview;
			
		}
	  
	  @RequestMapping(value="/visatypes", method=RequestMethod.POST)
		public ModelAndView processvisatypes(@ModelAttribute VisaTypeInfo visatypeinfo, BindingResult result){
		  List<VisaTypeInfo> vis_types = adminservice.getAllVisaTypes();
		  if(result.hasErrors()){
			  ModelAndView modelview = new ModelAndView("admin/visa_types");
			  modelview.addObject("alltypes", vis_types);
			  modelview.addObject("visatypeinfo", visatypeinfo);
			  return modelview;
		  }
		  
		  Long save_id = adminservice.saveVisaTypes(visatypeinfo);
		  
		  return new ModelAndView("redirect:/admin/visatypes");
			
		}
	  
	  @RequestMapping(value="/visatypes/edit/{id}", method=RequestMethod.POST)
		public ModelAndView processeditVisaTypes(@PathVariable Long id, @ModelAttribute VisaTypeInfo visatypeinfo,BindingResult result){
		  
		  
		  Long place=(long) 0.00;
		  
		  	if(result.hasErrors()){
		  		ModelAndView modelview = new ModelAndView("admin/edit_visa_types");
				
		  		modelview.addObject("visatypeinfo", visatypeinfo);
		  		modelview.addObject("place", place);
				return modelview;
		  	}
		  	
		  	Long update_id = adminservice.updateVisaType(visatypeinfo);
		  	return new ModelAndView("redirect:/admin/visatypes");
			
		}
	  
	  @RequestMapping(value="/visatypes/delete", method=RequestMethod.GET)///{id} @PathVariable Long id
		public ModelAndView deleteVisaTypes(@RequestParam(value="id") Long id){
		  
		  	Long delete_id = adminservice.deleteVisaType(id);
		  	return new ModelAndView("redirect:/admin/visatypes");
			
		}
	  
	  @RequestMapping(value="/changepassword", method=RequestMethod.GET)
	  public ModelAndView changepassword(HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  ModelAndView modelview = new ModelAndView("admin/changepassword");
		  modelview.addObject("user", user);
		 // modelview.addObject("changepass", new ChangePassword());
		  return modelview;
	  }
	  
	  @RequestMapping(value="/changepassword", method=RequestMethod.POST)
	  public ModelAndView processchangepassword(HttpServletRequest request,ModelMap model){
		  String current_password 		= request.getParameter("current_password");
		  String new_password 			= request.getParameter("new_password");
		  String confirm_new_password 	= request.getParameter("confirm_new_password");
		  System.out.println(current_password + " - "+ new_password + " - "+ confirm_new_password);
		  if(new_password.equals(confirm_new_password)){
			  System.out.println("Password Matched");
			  Long user_id = (Long) request.getSession().getAttribute("USERID");
			  System.out.println("User Id from Session :"+user_id);
			  Users user = authenticationservice.getuser(user_id);
			  String currentHashedPassword = authenticationservice.generate_hash(current_password);
			  System.out.println("Current Hashed Password :"+currentHashedPassword);
			  System.out.println("Current password in DB:"+user.getPassword());
			  if(currentHashedPassword.equals(user.getPassword())){
				  System.out.println("Current Password Matched");
				  //update the new password in user model
				  String newHashedPassword =  authenticationservice.generate_hash(new_password);
				  user.setPassword(newHashedPassword);
				  adminservice.updateUser(user);
				  model.put("codeSucess","Updated Successfully");
				  
			  }else{
				  System.out.println("Current Password Not Matched");
				  model.put("codeError","Current Password Not Matched");
			  }
		  }else{
			  System.out.println("Not Mateched");
			  model.put("codeError","Password Not Matched");
		  }
		  
		  
		  ModelAndView modelview = new ModelAndView("admin/changepassword");
		  return modelview;
	  }
	  
	  @RequestMapping(value="/reset/password/{usertoken}", method=RequestMethod.GET)
	  public ModelAndView forgetpassword(@PathVariable String usertoken, ModelMap model,HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  UserToken tk = adminservice.getUserToken(usertoken);
		  System.out.println("Usertoken from url is :"+usertoken);
		  System.out.println("Usertoken from Database is :"+tk.getUser_token());
		  
		  if(tk.getIs_expired() > 0){
			  ModelAndView modelview = new ModelAndView("admin/errorpage");
			  model.put("expired", "User Token Expired");
			  model.addAttribute("user", user);
			  return modelview;
			  
		  }
		  if(tk.getIs_processed() > 0){
			  ModelAndView modelview = new ModelAndView("admin/errorpage");
			  model.put("processed", "Processed Already");
			  model.addAttribute("user", user);
			  return modelview;
		  }
		  if(tk.getUser_token().equals(usertoken)){
			  ModelAndView modelview = new ModelAndView("admin/forgetpassword");
			  modelview.addObject("usertoken", usertoken);
			  model.addAttribute("user", user);
			  return modelview;
		  }else{
			  ModelAndView modelview = new ModelAndView("admin/errorpage");
			model.addAttribute("user", user);
			  return modelview;
		  }
		  
	  }
	  @RequestMapping(value="/reset/password/{usertoken}", method=RequestMethod.POST)
	  public ModelAndView processResetPassword(@PathVariable String usertoken, HttpServletRequest request,ModelMap model){
		  boolean updated = false;
		  String password = request.getParameter("password");
		  String ConfPassword = request.getParameter("confpassword");
		  UserToken tk = adminservice.getUserToken(usertoken);
		  if(password.equals(ConfPassword)){
			 String  hashedPassword = authenticationservice.generate_hash(password);
			 updated = adminservice.updateUserPassword(hashedPassword, tk.getUser_id());
			 
		  }
		if(updated){
			tk.setIs_processed(1);
			adminservice.updateUserToken(tk);
			ModelAndView modelview = new ModelAndView("admin/resetsuccess");
			return modelview;
		}else{
			ModelAndView modelview = new ModelAndView("admin/errorpage");
			return modelview;
			
		}
		  
	  }
	  
	  @RequestMapping(value="/initiate/forgetpassword", method=RequestMethod.GET)
	  public ModelAndView initiateForgetPassword(HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  ModelAndView modelview = new ModelAndView("admin/initiatefp");
		  modelview.addObject("user", user);
		  return modelview;
	  }
	 
	  @RequestMapping(value="initiate/forgetpassword", method=RequestMethod.POST)
	  public ModelAndView processInitiateForgetPassword(HttpServletRequest request,ModelMap model){
		  String email = request.getParameter("reset_email");
		  
		  Users user = adminservice.getUserByEmai(email);
		  System.out.println("EMAIL VALUE:::"+email);
		  System.out.println("USER:::"+user);
		  if(user == null){
			  model.put("notexists", "Email Not exists");
		  }else{
			  //update the UserToken table send the email
			  adminservice.createToken(user);
		  }
		  ModelAndView modelview = new ModelAndView("admin/initiatefp");
		  return modelview;
	  }
	  
	  @RequestMapping(value="/templates", method=RequestMethod.GET)
	  public ModelAndView allTemplates(HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  ModelAndView modelview = new ModelAndView("admin/list_templates");
		  modelview.addObject("user", user);
		  return modelview;
	  }
	  
	  
	  @RequestMapping(value="/templates/new", method=RequestMethod.GET)
	  public ModelAndView NewTemplates(HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  ModelAndView modelview = new ModelAndView("admin/templates");
		  modelview.addObject("user", user);
		  return modelview;
	  }
	  
	  
	  
	  
	  //Ajax Process
	  @RequestMapping(value="/passportnumber", method = RequestMethod.POST)
	  public @ResponseBody List<String> showCountryList(@RequestParam String search_val){
		  System.out.println("Search Value is "+search_val);
		  List<PassportInfo> pass_list  = adminservice.getPassportList(search_val);
		  
		  List<String> passportNum = new ArrayList<String>();
		  /*for(PassportInfo passport : pass_list){
			  System.out.println("Searched Value is :"+passport.getPassport_num());
		  }*/
		  for (PassportInfo passport : pass_list) {
			  passportNum.add(passport.getPassport_num());
		   }

		return passportNum;
		  
	  }
	  
	  @RequestMapping(value="/getpassportdetails", method =RequestMethod.POST)
	  public @ResponseBody PassportInfo getPassportbyNum(@RequestParam String passportNumber){
		  System.out.println("Passport Number is :"+passportNumber);
		  PassportInfo passport = adminservice.getPassportbyNum(passportNumber);
		  return passport;
	  }
	  
	  @RequestMapping(value="/checkblacklisteligible", method = RequestMethod.POST)
	  public @ResponseBody boolean checkblacklisteligible(@RequestParam String search_val){
		  System.out.println("Search Value is :"+search_val);
		  BlacklIstedInfo bk  = adminservice.getbyPassportnum(search_val);
		  if(bk != null){
			  return true;
		  }else{
			  return false;
		  }
	  }
	  
	  @RequestMapping(value="/template/saveorupdate", method=RequestMethod.POST)
	  public @ResponseBody TemplatesInfo saveOrUpdate(@RequestParam String type,@RequestParam String template_name, @RequestParam String template){
		  System.out.println("Template Name :"+template_name);
		  System.out.println("Template is :"+template);
		  Long id;
		  //check if the template is already available
		  TemplatesInfo tmplinfo = adminservice.getTemplatebyName(template_name);
		  if(tmplinfo != null){
			  tmplinfo.setTemplate(template);
			   id = adminservice.updateTemplate(tmplinfo);
		  }else{
			  TemplatesInfo tmplinfo1 = new TemplatesInfo();
			  tmplinfo1.setType(type);
			  tmplinfo1.setTemplate_name(template_name);
			  tmplinfo1.setTemplate(template);
			  id = adminservice.saveTemplate(tmplinfo1);
		  }
		 TemplatesInfo templateinfo = adminservice.getTemplate(id);
		  return templateinfo;
	  }
	  
	  @RequestMapping(value="/template/getTemplate", method=RequestMethod.POST)
	  public @ResponseBody TemplatesInfo getTemplates(@RequestParam String template_name){
		  System.out.println("inside get template");
		  TemplatesInfo tmplinfo = adminservice.getTemplatebyName(template_name);
		  return tmplinfo;
	  }

	  
	  
	  
	//Process Flights
	  @RequestMapping(value="/flights", method=RequestMethod.GET)
	  public ModelAndView getFlights(HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
		  Users user = authenticationservice.getuser(user_id);
		  List<Flight_info> flights = adminservice.getallFlights();
		  ModelAndView modelview = new ModelAndView("admin/flights");
		  modelview.addObject("user", user);
		  modelview.addObject("flights", flights);
		  modelview.addObject("flightsinfo", new Flight_info());
		  return modelview;
	  }
	  
	  @RequestMapping(value="/flights", method=RequestMethod.POST)
		public ModelAndView processFlights(@ModelAttribute Flight_info flight, BindingResult result){
		  List<Flight_info> flights = adminservice.getallFlights();
		  if(result.hasErrors()){
			  
			  ModelAndView modelview = new ModelAndView("admin/flights");
			  modelview.addObject("flights", flights);
			  modelview.addObject("flightsinfo", flight);
			  return modelview;
		  }
		  
		  Long save_id = adminservice.saveFlightInfo(flight);
		  
		  return new ModelAndView("redirect:/admin/flights");
			
		}
	  
	  
	  @RequestMapping(value="/flight/edit/{id}", method=RequestMethod.GET)
		public ModelAndView editFlight(@PathVariable Long id,HttpServletRequest request){
	    	Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationservice.getuser(user_id);
		  	//VisaTypeInfo vis_type = adminservice.getVisaType(id);
			Flight_info flight = adminservice.getFlight(id);
			ModelAndView modelview = new ModelAndView("admin/edit_flights");
			modelview.addObject("user", user);
			modelview.addObject("flightsinfo", flight);
			return modelview;
			
		}
	  
	  
	  @RequestMapping(value="/flight/edit/{id}", method=RequestMethod.POST)
		public ModelAndView processeditFlight(@PathVariable Long id, @ModelAttribute Flight_info flight,BindingResult result){
		  	if(result.hasErrors()){
		  		ModelAndView modelview = new ModelAndView("admin/edit_flights");
		  		modelview.addObject("flightsinfo", flight);
				return modelview;
		  	}
		  	
		  	Long update_id = adminservice.updateFlightInfo(flight);
		  	return new ModelAndView("redirect:/admin/flights");
			
		}
	  
	  @RequestMapping(value="/flight/delete", method=RequestMethod.GET)///{id}   @PathVariable Long id
		public ModelAndView deleteFlight(@RequestParam (value="id") Long id){
		  	Long delete_id = adminservice.deleteFlight(id);
		  	return new ModelAndView("redirect:/admin/flights");
			
		}
	  
	  
	//Add Sponsors
	  @RequestMapping(value="/addsponsor", method=RequestMethod.GET)
	  public ModelAndView AddSponsor(HttpServletRequest request){
		  Long user_id = (Long) request.getSession().getAttribute("USERID");
		  Users user = authenticationservice.getuser(user_id);
		 List<Sponsorinfo> sponsor = adminservice.getallSponsor();
		  ModelAndView modelview = new ModelAndView("admin/addsponsor");
		  modelview.addObject("searchList", SponsorSearchList);
		  modelview.addObject("user", user);
		  modelview.addObject("sponsor", sponsor);
		  modelview.addObject("sponsorinfo", new Sponsorinfo());
		  return modelview;
	  }
	  
	  @RequestMapping(value="/addsponsor", method=RequestMethod.POST)
		public ModelAndView processFlights(@ModelAttribute Sponsorinfo sponsorinfo, BindingResult result){
		//  List<Sponsorinfo> sponsor = adminservice.getallSponsor();
		  if(result.hasErrors()){
			  
			  ModelAndView modelview = new ModelAndView("admin/addsponsor");
			//  modelview.addObject("sponsor", sponsor);
			//  modelview.addObject("flightsinfo", sponsor);
			  return modelview;
		  }
		  
		  Long save_id = adminservice.saveSponsor(sponsorinfo);
		  
		  return new ModelAndView("redirect:/admin/addsponsor");
			
		}
	  
	  
	  @RequestMapping(value="/addsponsor/edit/{id}", method=RequestMethod.GET)
			public ModelAndView editSponsor(@PathVariable Long id,HttpServletRequest request){
		    	Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationservice.getuser(user_id);
			  	//VisaTypeInfo vis_type = adminservice.getVisaType(id);
				Sponsorinfo sponsor = adminservice.getSponsor(id);
				ModelAndView modelview = new ModelAndView("admin/edit_sponsor");
				modelview.addObject("user", user);
				modelview.addObject("sponsorinfo", sponsor);
				return modelview;
				
			}
		  
		  
		  @RequestMapping(value="/addsponsor/edit/{id}", method=RequestMethod.POST)
			public ModelAndView processeditSponsor(@PathVariable Long id, @ModelAttribute Sponsorinfo sponsor,BindingResult result){
			  	if(result.hasErrors()){
			  		ModelAndView modelview = new ModelAndView("admin/edit_flights");
			  		modelview.addObject("sponsorinfo", sponsor);
					return modelview;
			  	}
			  	
			  	Long update_id = adminservice.updateSponsorInfo(sponsor);
			  	return new ModelAndView("redirect:/admin/addsponsor");
				
			}
		  
		  @RequestMapping(value="/addsponsor/delete", method=RequestMethod.GET)
			/*public ModelAndView deleteSponsor(@PathVariable Long id){*/
		  public ModelAndView deleteSponsor(@RequestParam (value="id") Long id){
			  System.out.println("Sponsor id="+id);
			  	Long delete_id = adminservice.deleteSponsor(id);
			  	return new ModelAndView("redirect:/admin/addsponsor");
				
			}
			//Ajax Process of Sponsor
		  @RequestMapping(value="/getSponsors", method = RequestMethod.POST)
		  public @ResponseBody List<Sponsorinfo> showSponsors(@RequestParam String visa_type){
			  System.out.println("Search Value is "+visa_type);
			  List<Sponsorinfo> sponsors  = adminservice.getallSponsor();
			  
			 

			return sponsors;
			  
		  }
		  
		  @RequestMapping(value="/gettemplates/bytype", method=RequestMethod.POST)
		  public @ResponseBody List<TemplatesInfo> getTemplateNamebyType(@RequestParam String template_type){
			  System.out.println("Template Type is :"+template_type);
			  List<TemplatesInfo> lt = adminservice.getAllTemplates(template_type);
			return lt;
		  }
		  
		  @RequestMapping(value="/gettemplates/bytype/byname", method=RequestMethod.POST)
		  public @ResponseBody TemplatesInfo getTemplateNamebyTypeAndName(@RequestParam String template_type, @RequestParam String template_name){
			  System.out.println("Template Type is :"+template_type);
			  System.out.println("Template Type is :"+template_name);
			  TemplatesInfo lt = adminservice.getTembynameandtype(template_name, template_type);
			  return lt;
			  
		  }
		 
		  //Deportation
		  
		  @RequestMapping(value="/deported", method=RequestMethod.GET)
			public ModelAndView deported(HttpServletRequest request){
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationservice.getuser(user_id);
				//List<BlacklIstedInfo> bl_list = adminservice.getAllBlacklisted();
				//ModelAndView modelview = new ModelAndView("admin/blacklist_form");
				ModelAndView modelview = new ModelAndView("admin/deport_form");
				modelview.addObject("user", user);
				//modelview.addObject("listall", bl_list);
				modelview.addObject("deportedinfo", new DeportedInfo());
				logger.info("************************ Deported get by:::"+user.getName()+"*********************");
				return modelview;
				
			}
		  @RequestMapping(value="/deported/preview", method=RequestMethod.POST)
			public ModelAndView processDeported(@ModelAttribute("deportedinfo") @Valid DeportedInfo deportedinfo, @RequestParam("file") MultipartFile file, BindingResult result,HttpServletRequest request){
				if(result.hasErrors()){
					System.out.println("System has errors"+result.toString());
					return new ModelAndView("admin/blacklist_form");
				}
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationservice.getuser(user_id);
			//	String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath=MediaPath.UploadPath;
				if(!file.getOriginalFilename().trim().equals("")){
					MultipartFile multipart = file;
					String filename = multipart.getOriginalFilename();
					System.out.println("FileName is "+filename);
					try {
						multipart.transferTo(new File(uploadpath + filename));
					} catch (IllegalStateException | IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					deportedinfo.setFile_name(filename);
				}
				adminservice.saveDeported(deportedinfo);
				ModelAndView modelview = new ModelAndView("redirect:/admin/list/deported");
				logger.info("************************* Deported submitted by:::"+user.getName()+"*************************");
				return modelview;
				
			}
		  
			
			@RequestMapping(value="/list/deported", method=RequestMethod.GET)
			public ModelAndView listAlldeported(HttpServletRequest request){
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationservice.getuser(user_id);
				List<DeportedInfo> deport_list = adminservice.getAllDeported();
				Collections.reverse(deport_list);
				ModelAndView modelview = new ModelAndView("admin/deport_list");
				modelview.addObject("user", user);
				modelview.addObject("searchList", searchList);
				modelview.addObject("listall", deport_list);
				return modelview;
			}
		  
			
			@RequestMapping(value="/deported/view/{id}", method=RequestMethod.GET)
			public ModelAndView Viewdeported( HttpServletRequest request,@PathVariable Long id){
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationservice.getuser(user_id);
				System.out.println("black id :"+id);
				DeportedInfo deportinfo=adminservice.getDeportById(id);
				ModelAndView modelview = new ModelAndView("admin/deported_view");
				modelview.addObject("deportInfo", deportinfo);
				modelview.addObject("user", user);
				return modelview;
			}
		
			
			//deported edit get 
			@RequestMapping(value="/deported/edit/{id}", method=RequestMethod.GET)
			public ModelAndView editDeported(@PathVariable Long id,HttpServletRequest request){
				System.out.println("Inside Deport list edit Id is:"+id);
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationservice.getuser(user_id);
				ModelAndView model= new ModelAndView("admin/edit_deported");
				DeportedInfo deport=adminservice.getDeportById(id);
				model.addObject("deportedinfo", deport);
				model.addObject("id", id);
				logger.info("*********************** Deported edit get by::::"+user.getName()+"*****************************8");
				return model;
			}
			
			//deported edit preview
			@RequestMapping(value="/deported/edit/preview/{id}", method=RequestMethod.POST)
			public ModelAndView editPreviewDeported(@ModelAttribute("deportedinfo") @Valid DeportedInfo deportedinfo, @RequestParam("file") MultipartFile file, BindingResult result, @PathVariable Long id){
				System.out.println("Inside Deport list edit preview Id is:"+id);
				if(result.hasErrors()){
					System.out.println("System has errors"+result.toString());
					return new ModelAndView("admin/deport_list");
				}
			//	String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath=MediaPath.UploadPath;
				if(!file.getOriginalFilename().trim().equals("")){
					MultipartFile multipart = file;
					String filename = multipart.getOriginalFilename();
					System.out.println("FileName is "+filename);
					try {
						multipart.transferTo(new File(uploadpath + filename));
					} catch (IllegalStateException | IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					deportedinfo.setRemoval_filename(filename);
				}
				ModelAndView model= new ModelAndView("admin/edit_deported_preview");
				System.out.println("file name is"+file);
				model.addObject("deportedinfo", deportedinfo);
				model.addObject("id", id);
				return model;
			}
			//deported edit submit
			@RequestMapping(value="/deported/edit/preview/submit/{id}", method=RequestMethod.POST)
			public ModelAndView editSubmitDeported(@ModelAttribute("deportedinfo") @Valid DeportedInfo deportedinfo, @RequestParam("file") MultipartFile file,BindingResult result, @PathVariable Long id,HttpServletRequest request){
				System.out.println("Inside Deport list edit submit Id is:"+id);
				System.out.println("file name"+deportedinfo.getFile_name());
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationservice.getuser(user_id);
				if(result.hasErrors()){
					System.out.println("System has errors"+result.toString());
					return new ModelAndView("admin/deport_list");
				}
			//	String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath=MediaPath.UploadPath;
				if(!file.getOriginalFilename().trim().equals("")){
					MultipartFile multipart = file;
					String filename = multipart.getOriginalFilename();
					System.out.println("FileName is "+filename);
					try {
						multipart.transferTo(new File(uploadpath + filename));
					} catch (IllegalStateException | IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					deportedinfo.setRemoval_filename(filename);
				}
				deportedinfo.setStatus(1);
				Long edit_id=adminservice.updateDeported(deportedinfo);
				System.out.println("edited id"+edit_id);
				ModelAndView modelview = new ModelAndView("redirect:/admin/list/deported");
				logger.info("************************* Deported submitted by:::"+user.getName()+"*********************");
				return modelview;
			}
			
			
			
			
			
			//Travle Ban
			
			  @RequestMapping(value="/travelbaned", method=RequestMethod.GET)
				public ModelAndView travelbaned(HttpServletRequest request){
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationservice.getuser(user_id);
					//List<BlacklIstedInfo> bl_list = adminservice.getAllBlacklisted();
					//ModelAndView modelview = new ModelAndView("admin/blacklist_form");
					ModelAndView modelview = new ModelAndView("admin/travelban_form");
					modelview.addObject("user", user);
					//modelview.addObject("listall", bl_list);
					modelview.addObject("travelbaninfo", new TravelBanInfo());
					logger.info("********************* Travel ban get by:::"+user.getName()+"*******************");
					return modelview;
					
				}
			  @RequestMapping(value="/travelbaned/preview", method=RequestMethod.POST)
				public ModelAndView processTravelBanned(@ModelAttribute("travelbaninfo") @Valid TravelBanInfo travelbaninfo, @RequestParam("file") MultipartFile file, BindingResult result,HttpServletRequest request){
					if(result.hasErrors()){
						System.out.println("System has errors"+result.toString());
						return new ModelAndView("admin/travelban_form");
					}
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationservice.getuser(user_id);
					//String webappRoot = servletContext.getRealPath("/resources/images/");
					String uploadpath=MediaPath.UploadPath;
					if(!file.getOriginalFilename().trim().equals("")){
						MultipartFile multipart = file;
						String filename = multipart.getOriginalFilename();
						System.out.println("FileName is "+filename);
						try {
							multipart.transferTo(new File(uploadpath + filename));
						} catch (IllegalStateException | IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						travelbaninfo.setFile_name(filename);
					}
					adminservice.saveTravelBanned(travelbaninfo);
					ModelAndView modelview = new ModelAndView("redirect:/admin/list/travelbanned");
					logger.info("********************* Travel ban preview by:::"+user.getName()+"*******************");

					return modelview;
					
				}
			  
				
				@RequestMapping(value="/list/travelbanned", method=RequestMethod.GET)
				public ModelAndView listAllTravelbanned(HttpServletRequest request){
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationservice.getuser(user_id);
					List<TravelBanInfo> travelbann_list = adminservice.getAllTravelBanned();
					Collections.reverse(travelbann_list);
					ModelAndView modelview = new ModelAndView("admin/travelban_list");
					modelview.addObject("searchList", searchList);
					modelview.addObject("user", user);
					modelview.addObject("listall", travelbann_list);
					return modelview;
				}
			  
			
			
				@RequestMapping(value="/travelbaned/view/{id}", method=RequestMethod.GET)
				public ModelAndView ViewTtavelBaned( HttpServletRequest request,@PathVariable Long id){
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationservice.getuser(user_id);
					System.out.println("black id :"+id);
					TravelBanInfo travelbaninfo=adminservice.getTravelBanById(id);
					ModelAndView modelview = new ModelAndView("admin/travelbaned_view");
					modelview.addObject("travelbanInfo", travelbaninfo);
					modelview.addObject("user", user);
					return modelview;
				}
				
				
				//travelban edit get 
				@RequestMapping(value="/travelbaned/edit/{id}", method=RequestMethod.GET)
				public ModelAndView editTravelBanneed(@PathVariable Long id,HttpServletRequest request){
					System.out.println("Inside Travelban list edit Id is:"+id);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationservice.getuser(user_id);
					ModelAndView model= new ModelAndView("admin/edit_travelbaned");
					TravelBanInfo travelbaninfo=adminservice.getTravelBanById(id);
					model.addObject("travelbaninfo", travelbaninfo);
					model.addObject("id", id);
					logger.info("***************************** Travel Ban edit get by:::"+user.getName()+"&********************************************************");
					return model;
				}
				
				//travelban edit preview
				@RequestMapping(value="/travelbaned/edit/preview/{id}", method=RequestMethod.POST)
				public ModelAndView editPreviewTravelbaned(@ModelAttribute("travelbaninfo") @Valid TravelBanInfo travelbaninfo, @RequestParam("file") MultipartFile file, BindingResult result, @PathVariable Long id){
					System.out.println("Inside travelban list edit preview Id is:"+id);
					if(result.hasErrors()){
						System.out.println("System has errors"+result.toString());
						return new ModelAndView("admin/travelbaned_list");
					}
				//	String webappRoot = servletContext.getRealPath("/resources/images/");
					String uploadpath=MediaPath.UploadPath;
					if(!file.getOriginalFilename().trim().equals("")){
						MultipartFile multipart = file;
						String filename = multipart.getOriginalFilename();
						System.out.println("FileName is "+filename);
						try {
							multipart.transferTo(new File(uploadpath + filename));
						} catch (IllegalStateException | IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						travelbaninfo.setRemoval_filename(filename);
					}
					ModelAndView model= new ModelAndView("admin/edit_travelbaned_preview");
					System.out.println("file name is"+file);
					model.addObject("travelbaninfo", travelbaninfo);
					model.addObject("id", id);
					return model;
				}
				//travelban edit submit
				@RequestMapping(value="/travelbaned/edit/preview/submit/{id}", method=RequestMethod.POST)
				public ModelAndView editSubmitTravelbaned(@ModelAttribute("travelbaninfo") @Valid TravelBanInfo travelbaninfo, @RequestParam("file") MultipartFile file,BindingResult result, @PathVariable Long id,HttpServletRequest request){
					System.out.println("Inside travelban list edit submit Id is:"+id);
					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationservice.getuser(user_id);
					if(result.hasErrors()){
						System.out.println("System has errors"+result.toString());
						return new ModelAndView("admin/travelbaned_list");
					}
				//	String webappRoot = servletContext.getRealPath("/resources/images/");
					String uploadpath=MediaPath.UploadPath;
					if(!file.getOriginalFilename().trim().equals("")){
						MultipartFile multipart = file;
						String filename = multipart.getOriginalFilename();
						System.out.println("FileName is "+filename);
						try {
							multipart.transferTo(new File(uploadpath + filename));
						} catch (IllegalStateException | IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						travelbaninfo.setRemoval_filename(filename);
					}
					System.out.println("file name is"+travelbaninfo.getRemoval_filename());
					travelbaninfo.setStatus(1);
					Long edit_id=adminservice.updateTravelbaned(travelbaninfo);
					System.out.println("edited id"+edit_id);
					ModelAndView modelview = new ModelAndView("redirect:/admin/list/travelbanned");
					logger.info("**************************** Travel ban submitted by::::"+user.getName()+"*************************************");
					return modelview;
				}
				
				
				
				
				@RequestMapping(value="/CheckCountryNameExists", method=RequestMethod.POST)
				@ResponseBody
				public boolean CheckCountryNameExists(Model model, @RequestParam (value="country_name")String country_name,HttpServletRequest request, HttpServletResponse response)
				{
					System.out.println("INSIDE COUNTRY NAME CHECKING CONTROLLER");
				
					System.out.println("country name:"+country_name);
				
					boolean proceed=adminservice.isCountryNameExists(country_name);
					System.out.println("result of checking in NEW CONTROLLER:"+proceed);
					
					
					return proceed;
					
				}
				
				@RequestMapping(value="/CheckCountryCodeExists", method=RequestMethod.POST)
				@ResponseBody
				public boolean CheckCountryCodeExists(Model model, @RequestParam (value="country_code")String country_code,HttpServletRequest request, HttpServletResponse response)
				{
					System.out.println("INSIDE COUNTRY CODE CHECKING CONTROLLER");
				
					System.out.println("country code:"+country_code);
				
					boolean proceed=adminservice.isCountryCodeExists(country_code);
					System.out.println("result of checking in NEW CONTROLLER:"+proceed);
					
					
					return proceed;
					
				}
				
				 @RequestMapping(value="/getCountrylist/{country}", method = RequestMethod.GET)
				  public ModelAndView  filterCountryList(@PathVariable String country,HttpServletRequest request){
					 Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
					 System.out.println("Search Value is "+country);
					 ModelAndView modelview = new ModelAndView("admin/list_countries");
						List<CountryInfo> countries = adminservice.CountryFilter(country);
						modelview.addObject("user", user);
						modelview.addObject("countries", countries);
						return modelview;
				  }
				 
				 
				 @RequestMapping(value="/list/overstayed", method = RequestMethod.GET)
				 public ModelAndView getAlloverStayed(Integer offset, Integer maxResults,HttpServletRequest request){
					 Long user_id = (Long) request.getSession().getAttribute("USERID");
					 Users user = authenticationservice.getuser(user_id);
					 ModelAndView modelview = new ModelAndView("admin/list_overstayed");
					 
					 //List<OverStayedInfo> listOverstayed = adminservice.getAllOverstayed();
					 List<OverStayedInfo> listOverstayed = adminservice.list(offset, maxResults);
					 System.out.println("Size is :"+listOverstayed.size());
					 List<Map<String, Object>> allists = new ArrayList<Map<String,Object>>();
					
					 for(int i =0; i<listOverstayed.size(); i++){
						 Map<String, Object> temp = new HashMap<String, Object>();
						 System.out.println("----------"+i);
						 OverStayedInfo overstayed = new OverStayedInfo(); 
						 overstayed = listOverstayed.get(i);
						 PassportInfo passport = adminservice.getPassport(overstayed.getPassport_id());
						 VisaInfo visa = adminservice.getVisaInfo(overstayed.getVisa_id());
						 temp.put("overstay", listOverstayed.get(i));
						 temp.put("passport", passport);
						 temp.put("visa", visa);
						 allists.add(temp);
					 }
					modelview.addObject("count", adminservice.getOverstayedCount());
					modelview.addObject("offset", offset);
					modelview.addObject("listOverstay", allists);
					modelview.addObject("searchList", overStayserachList);

					return modelview;
					 
				 }
				 
				 @RequestMapping(value="/overstayed/edit/{id}", method = RequestMethod.GET)
				 public ModelAndView editOverstayed(@PathVariable Long id){
					 System.out.println("Overstayed id is :"+id);
					 OverStayedInfo overstay = adminservice.getOverstayed(id);
					 PassportInfo passport = adminservice.getPassport(overstay.getPassport_id());
					 VisaInfo visa = adminservice.getVisaInfo(overstay.getVisa_id());
					 ModelAndView modelview = new ModelAndView("admin/edit_overstayed");
					 modelview.addObject("overstay", overstay);
					 modelview.addObject("passport", passport);
					 modelview.addObject("visa", visa);
					 return modelview;
				 }
				 
				 @RequestMapping(value="/overstayed/edit/submit/{id}", method =RequestMethod.POST)
				 public ModelAndView editSubmitOverstayed(@ModelAttribute("overstayedinfo") @Valid OverStayedInfo overstayedinfo, @RequestParam("file") MultipartFile file,BindingResult result,@PathVariable Long id){
					 System.out.println("Id is :"+id);
					 
					 if(result.hasErrors()){
							System.out.println("System has errors"+result.toString());
							//return new ModelAndView("admin/travelbaned_list");
						}
						//String webappRoot = servletContext.getRealPath("/resources/images/");
					String uploadpath=MediaPath.UploadPath;	
					 if(!file.getOriginalFilename().trim().equals("")){
							MultipartFile multipart = file;
							String filename = multipart.getOriginalFilename();
							System.out.println("FileName is "+filename);
							try {
								multipart.transferTo(new File(uploadpath + filename));
							} catch (IllegalStateException | IOException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
							overstayedinfo.setRemoval_filename(filename);
						}
						System.out.println("file name is"+overstayedinfo.getRemoval_filename());
						overstayedinfo.setStatus(1);
						Long edit_id=adminservice.updateOverstayed(overstayedinfo);
						System.out.println("edited id"+edit_id);
						ModelAndView modelview = new ModelAndView("redirect:/admin/list/overstayed");
					return modelview;
				 }
				 
				 @RequestMapping(value="/overstayed/view/{id}", method = RequestMethod.GET)
				 public ModelAndView viewOverstayed(@PathVariable Long id){
					 System.out.println("Overstayed id is :"+id);
					 OverStayedInfo overstay = adminservice.getOverstayed(id);
					 PassportInfo passport = adminservice.getPassport(overstay.getPassport_id());
					 VisaInfo visa = adminservice.getVisaInfo(overstay.getVisa_id());
					 ModelAndView modelview = new ModelAndView("admin/view_overstayed");
					 modelview.addObject("overstay", overstay);
					 modelview.addObject("passport", passport);
					 modelview.addObject("visa", visa);
					 return modelview;
				 }
				 
				 
				 @RequestMapping(value="/check/cronjob", method = RequestMethod.GET)
				 public ModelAndView checkCrinjob(){
					 System.out.println("Running here");
					 System.out.println("inside cron job");
					 visaapplicationservice.checkOverStayed();
					 ModelAndView modelview = new ModelAndView("redirect:/admin/list/overstayed");
					 return modelview;
				 }
				 
				 @RequestMapping(value="/blacklist/search/list",method=RequestMethod.POST)
					public String issuanceSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
							
					 System.out.println("Inside Blacklisted Search Value is :"+searchValue);
						System.out.println("Filter By is :"+filterBy);
						List<BlacklIstedInfo> bl_list = adminservice.getBlacklistedSearchResult(searchValue, filterBy);
						model.addAttribute("listall", bl_list);
						model.addAttribute("user", user);
						model.addAttribute("searchList", searchList);
						model.addAttribute("searchValue", searchValue);
						model.addAttribute("filterBy", filterBy);
						return "admin/blacklist_form";
						
					}

				 @RequestMapping(value="/travelban/search/list",method=RequestMethod.POST)
					public String travelbanSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
							
					 System.out.println("Inside Travelban Search Value is :"+searchValue);
						System.out.println("Filter By is :"+filterBy);
						List<TravelBanInfo> travelbann_list = adminservice.getTravelbanSearchResult(searchValue, filterBy);
						model.addAttribute("listall", travelbann_list);
						model.addAttribute("user", user);
						model.addAttribute("searchList", searchList);
						model.addAttribute("searchValue", searchValue);
						model.addAttribute("filterBy", filterBy);
						return "admin/travelban_list";
						
					}
				 
				 @RequestMapping(value="/deport/search/list",method=RequestMethod.POST)
					public String deportbanSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
							
					 System.out.println("Inside Deport Search Value is :"+searchValue);
						System.out.println("Filter By is :"+filterBy);
						List<DeportedInfo> deportlist = adminservice.getDeportSearchResult(searchValue, filterBy);
						model.addAttribute("listall", deportlist);
						model.addAttribute("user", user);
						model.addAttribute("searchList", searchList);
						model.addAttribute("searchValue", searchValue);
						model.addAttribute("filterBy", filterBy);
						return "admin/deport_list";
						
					}


				 @RequestMapping(value="/overstayed/search/list",method=RequestMethod.POST)
					public String overstayedSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
						ModelAndView modelview = new ModelAndView("admin/list_overstayed");
	
					    System.out.println("Inside overstayed Search Value is :"+searchValue);
						System.out.println("Filter By is :"+filterBy);
						List<OverStayedInfo> listOverstayed = adminservice.getOverstayedSearchResult(searchValue, filterBy);
						//OverStayedInfo over=(OverStayedInfo) listOverstayed;
						
					
						System.out.println("OVERSTAYED LIST"+listOverstayed.size());
						 List<Map<String, Object>> allists = new ArrayList<Map<String,Object>>();
					
						model.addAttribute("listOverstay1", listOverstayed);
						model.addAttribute("user", user);
						model.addAttribute("searchList", overStayserachList);
						model.addAttribute("searchValue", searchValue);
						model.addAttribute("filterBy", filterBy);
						return "admin/list_overstayed";
						
					}
				 
				 @RequestMapping(value="/sponsor/search/list",method=RequestMethod.POST)
					public String sponsorSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
							
					    System.out.println("Inside sponsor Search Value is :"+searchValue);
						System.out.println("Filter By is :"+filterBy);
						List<Sponsorinfo> sponsor = adminservice.getSearchResultSponsor(searchValue, filterBy);
						
						model.addAttribute("user", user);
						model.addAttribute("sponsor", sponsor);
						model.addAttribute("sponsorinfo", new Sponsorinfo());
						model.addAttribute("user", user);
						model.addAttribute("searchList", SponsorSearchList);
						model.addAttribute("searchValue", searchValue);
						model.addAttribute("filterBy", filterBy);
						return "admin/addsponsor";
						
					}
				 

				  @RequestMapping(value="/deactivate/visa", method=RequestMethod.GET)
					public ModelAndView deactivateVisa(HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
						ModelAndView modelview = new ModelAndView("admin/deactivation_form1");
						modelview.addObject("user", user);
						modelview.addObject("searchList", searchList);
						modelview.addObject("visainfo", new VisaInfo());
						return modelview;
						
					}
				  
				  @RequestMapping(value="/deactivate/visa/submit", method=RequestMethod.POST)
				  @ResponseBody
					public ModelAndView deactivateVisaSubmit(@RequestParam(value="visa_number") Long visa_number,@ModelAttribute("visainfo") @Valid VisaInfo visainfo, BindingResult result,HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
						List<Users> names=authenticationService.getNamesof();
						Roles role = authenticationService.get_role(user.getRole_id());
						System.out.println("SOCIUS");
						Long deactivated_id=adminservice.deactivateVisa(visa_number);
						//Long deactivate_AppId=adminservice.deactivateApplicatInfo(visa_number);
						
						System.out.println("deactivated id"+deactivated_id );
						ModelAndView modelview = new ModelAndView("admin/list_deactivation");
						List<ApplicantInfo> applicants = adminservice.listDeactivatedVisa();
							modelview.addObject("count", visaapplicationservice.countpagination());
							modelview.addObject("user", user);
							modelview.addObject("username", names);	
							modelview.addObject("applicantlist", applicants);
							modelview.addObject("role", role);
							//modelview.addObject("stat", status);
							modelview.addObject("searchList", searchList);
						return modelview;
						
					}
				  
				
				  @RequestMapping(value="/list/deactivated", method=RequestMethod.GET)
					public ModelAndView listdeactivateVisaSubmit(HttpServletRequest request){
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationservice.getuser(user_id);
						List<Users> names=authenticationService.getNamesof();
						Roles role = authenticationService.get_role(user.getRole_id());
						ModelAndView modelview = new ModelAndView("admin/list_deactivation");
						List<ApplicantInfo> applicants = adminservice.listDeactivatedVisa();
						System.out.println("List value after query:"+applicants.size());
							modelview.addObject("count", visaapplicationservice.countpagination());
							modelview.addObject("user", user);
							modelview.addObject("username", names);	
							modelview.addObject("applicantlist", applicants);
							modelview.addObject("role", role);
							//modelview.addObject("stat", status);
							modelview.addObject("searchList", searchdeactiveList);
						return modelview;
						
					}
				  
				  //Ajax Process for visanumber
				  @RequestMapping(value="/visanumber", method = RequestMethod.POST)
				  public @ResponseBody List<String> getVisanumber(@RequestParam String search_val){
					  System.out.println("Search Value is "+search_val);
					  List<VisaInfo> visa_list  = adminservice.getvisaList(search_val);
					  List<String> visaNum = new ArrayList<String>();
					  for (VisaInfo visa : visa_list) {
						  visaNum.add(visa.getVisa_number());
					   }
					return visaNum;
					  
				  }
				  
				  @RequestMapping(value="/activate/visa", method=RequestMethod.POST)
				  @ResponseBody
					public VisaInfo ActivateVisa(Model model, @RequestParam (value="visa_id")Long visa_id,HttpServletRequest request, HttpServletResponse response)
					{
						System.out.println("INSIDE ACTIVATING VISA"+visa_id);
						VisaInfo visa=adminservice.activateVisa(visa_id);
						ApplicantInfo applicantInfo = adminservice.activateApplication(visa_id);
					
					System.out.println("activated visa"+visa.isRenewal()+ "##########"+applicantInfo.getId());
						
						
						return visa;
						
					}
				  
				  
				  @RequestMapping(value="/search/list",method=RequestMethod.POST)
					public String issuanceSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy){
						System.out.println("Search Value in admin is :"+searchValue);
						System.out.println("Deactivation Filter By is :"+filterBy);
						List<ApplicantInfo> applicants = adminservice.getDeactivatedSearchResult(searchValue, filterBy);
						model.addAttribute("applicantlist", applicants);
						model.addAttribute("searchList", searchdeactiveList);
						model.addAttribute("searchValue", searchValue);
						model.addAttribute("filterBy", filterBy);
						return "admin/list_deactivation";
						
					}
//Checking Flight already exist
				  
				  @RequestMapping(value="/CheckFlightExists", method=RequestMethod.POST)
					@ResponseBody
					public boolean CheckFlightNameExists(Model model, @RequestParam (value="fname")String fname,@RequestParam(value="fnum") String fnum,HttpServletRequest request, HttpServletResponse response)
					{
						System.out.println("INSIDE COUNTRY NAME CHECKING CONTROLLER");
					
						System.out.println("flight name:"+fname);
						System.out.println("flight number:"+fnum);
					
						boolean proceed=adminservice.isFlightExists(fname,fnum);
						System.out.println("result of checking in NEW CONTROLLER:"+proceed);
						
						
						return proceed;
						
					}
				  
				  
				  @RequestMapping(value="/blacklisted/edit/submit/", method=RequestMethod.POST)
				 @ResponseBody	
				  public Long editBlacklisted(BlacklIstedInfo blacklistInfo,HttpServletRequest request){
					//	System.out.println("Inside Black list edit submit Id is:"+id);
						System.out.println("file name"+blacklistInfo.getFile_name());
						Long user_id = (Long) request.getSession().getAttribute("USERID");
						Users user = authenticationService.getuser(user_id);
						
						String webappRoot = servletContext.getRealPath("/resources/images/");
					/*	if(!file.getOriginalFilename().trim().equals("")){
							MultipartFile multipart = file;
							String filename = multipart.getOriginalFilename();
							System.out.println("FileName is "+filename);
							try {
								multipart.transferTo(new File(webappRoot + filename));
							} catch (IllegalStateException | IOException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
							blacklistInfo.setRemoval_filename(filename);
						}
						*/
						System.out.println("file name is"+blacklistInfo.getRemoval_filename());
						//blacklistInfo.setStatus(1);
						Long edit_id=adminservice.updateBlacklisted(blacklistInfo);
						System.out.println("edited id"+edit_id);
						logger.info("************************************Blacklist edit submitted by:::"+user.getName()+"******************************");
						return edit_id;
					}
				  
				  
				  @RequestMapping(value="/backup/db", method=RequestMethod.GET)
			      @ResponseBody
					    public String BackupDB() throws IOException {
					 // try {
					  String cmd = "mysqldump -u root -proot --database vehicle_new -r /home/socius/Desktop/temp/db_backup.sql";
					  String command = "ping -c 3 www.google.com";
					  Runtime run = Runtime.getRuntime();
					  Process pr = run.exec(cmd);
					  
					  BufferedReader buf = new BufferedReader(new InputStreamReader(pr.getInputStream()));
					  String line = "";
					  while ((line=buf.readLine())!=null) {
					  System.out.println(line);
					  }
					  
//					  int processComplete = pr.waitFor();
//					  System.out.println(processComplete);
//				        /*NOTE: processComplete=0 if correctly executed, will contain other values if not*/
//				        if (processComplete == 0) {
//				            System.out.println("Backup Complete");
//				        } else {
//				            System.out.println("Backup Failure");
//				        }
					  
				
//					 
//					  } catch (InterruptedException e) {
//							// TODO Auto-generated catch block
//							e.printStackTrace();
//						}
					        
					        return "success";
					    }
					

			
				
//PHASE - III
	  
}
