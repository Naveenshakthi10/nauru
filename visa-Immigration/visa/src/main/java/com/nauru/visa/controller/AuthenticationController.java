package com.nauru.visa.controller;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.utils.MediaPath;

import org.apache.log4j.Logger;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.LogManager;
@Controller
@SessionAttributes("userObj")
@RequestMapping(value="/")
public class AuthenticationController {
	
	@Autowired
	public AuthenticationService authenticationservice;
	@Autowired
	ServletContext servletContext;
	
	//private Logger logger=LogManager.getLogger(AuthenticationController.class);
	
	private Logger logger=Logger.getLogger(AuthenticationController.class);
	@RequestMapping(value="/", method=RequestMethod.GET)
	public ModelAndView index(){
		ModelAndView modelAndView = new ModelAndView("redirect:/visa/listapplications");
		//BasicConfigurator.configure();
		//logger.info("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$  This Is An Info Log Entry ......!$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
		return modelAndView;
		
	}
	
	
	
	@RequestMapping(value = "/login", method = RequestMethod.GET)
    public ModelAndView login(@RequestParam(value="name", required=false, defaultValue="World") String name, Model model) {

		return new ModelAndView("login", "loginbean", new Users());
    }
	
	
	
	@RequestMapping(value="/login", method=RequestMethod.POST)
	public ModelAndView post_login_form(Model model ,@ModelAttribute("loginBean") Users user, BindingResult result,
    HttpServletRequest request){
	
		request.getSession().removeAttribute("LOGGEDIN_USER");
		request.getSession().removeAttribute("USER_NAME");
		String username = user.getEmail();
		String password = authenticationservice.generate_hash(user.getPassword());	
		if(username =="" || password ==""){
			ModelAndView modelview = new ModelAndView("redirect:/login");
			modelview.addObject("invalid", "invalid");
			return modelview;
		}
		System.out.println("user name in invalid:"+username);
		Long userexists = authenticationservice.check_login(username, password);		
		if(userexists != null){
			request.getSession().setAttribute("USERID", userexists);
			Users user1 = authenticationservice.getuser(userexists);
			String user_name=user1.getName();
			
			
			if(user1.getIs_active() == 0){
				ModelAndView modelview = new ModelAndView("redirect:/login");
				modelview.addObject("invalid", "inactive");
				return modelview;
				
			}
			System.out.println("User1 value:"+user_name);
			request.getSession().setAttribute("ROLEID", user1.getRole_id());
			if(user1 != null){
				//request.getSession().setAttribute("ROLEID", user.getRole_id());
				
				request.getSession().setAttribute("LOGGEDIN_USER", user1);
				request.getSession().setAttribute("USER_NAME", user_name);
				System.out.println("USER NAME IN AUTHENTICATION"+user_name+"FOR ROLE"+user1);
			}
			String url=request.getRequestURI();
			System.out.println("url"+url);
			
			if(user1.getRole_id()==7 ){
				ModelAndView modelview = new ModelAndView("redirect:/dashboard/index");
				return modelview;
			}
			
			/*if(!(user1.getRole_id()==7 && url.startsWith("/visa/dashboard/") || user.getRole_id()==7 && url.startsWith("/visa/logout") ||user.getRole_id()==7 && url.startsWith("/visa/admin/changepassword"))){

				System.out.println("INSIDE BLOCKING");
				ModelAndView modelview = new ModelAndView("redirect:/dashboard/index");
                return modelview;
			}*/
			logger.info("******************Logging information:::"+username+"******************");
			return new ModelAndView("redirect:/visa/search");
		}else{
			ModelAndView modelview = new ModelAndView("redirect:/login");
			modelview.addObject("invalid", "invalid");
			return modelview;
		}
				
			
	}
	
	
	@RequestMapping(value="/logout", method = RequestMethod.GET)
	public ModelAndView do_logout(HttpServletRequest request,HttpServletResponse httpResponse){
		
	   request.getSession().removeAttribute("LOGGEDIN_USER");
	   request.getSession().removeAttribute("USER_NAME");
	   
       System.out.println("session value"+request.getSession());
       System.out.println("cokkies"+request.getCookies());
	   System.out.println("INSIDE LOGOUT");
	   httpResponse.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
	  //  httpResponse.setHeader("Pragma", "no-cache"); // HTTP 1.0.
	   httpResponse.setDateHeader("Expires", 0); // Proxies.

logger.info("*****************************Logout Information::*********************************");
		ModelAndView modelview = new ModelAndView("redirect:/login");
		return modelview;
		
	}

	  
	  @RequestMapping(value="/adduser", method = RequestMethod.GET)
	  public ModelAndView add_user(){
		  ModelAndView modelview = new ModelAndView("add_user");
		  modelview.addObject("user_obj", new Users());
		  List<Roles> roles = authenticationservice.allRoles();
		  modelview.addObject("roles", roles);

		  //return new ModelAndView("add_user", "user_obj", new Users());
		  return modelview;
	  }
	
	  //process Add user 
	  @RequestMapping(value="/adduser", method = RequestMethod.POST)
	  public ModelAndView process_add_user( @ModelAttribute("user_obj") Users user ,Model model,@RequestParam(value="file",required=false) MultipartFile file ,BindingResult result){
		  
		  //check is users exists
		  if(authenticationservice.checkEmailExists(user.getEmail())){
			  result.rejectValue("email", "users.email.alreadyexists");
			  
			  model.addAttribute("message", "Email id already exist!");
		  }
		//  String webappRoot = servletContext.getRealPath("/resources/images/");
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
				System.out.println("sign value:"+filename);
			}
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
		  System.out.println("DESIGNATION"+user.getDesignation());
		  String upper_designation="";
		  upper_designation=user.getDesignation().toUpperCase();
		  System.out.println("Converted Designation"+upper_designation);
		  user.setDesignation(upper_designation);
		  Long user_id = authenticationservice.add_user(user);
		  return new ModelAndView("redirect:/admin/listusers");
	  }
	  
	  
	  
	  @RequestMapping(value="/getCountrylist", method = RequestMethod.POST)
	  public @ResponseBody List<String> showCountryList(@RequestParam String search_val){
		  System.out.println("Search Value is "+search_val);
		 List<CountryInfo> countries = authenticationservice.getCountryList(search_val);
		  System.out.println("Countries is "+countries.toString());
		  System.out.println("CountryList is "+countries.toString());
		  List<String> countriesAsString = new ArrayList<String>();
		  for (CountryInfo country : countries) {
			  countriesAsString.add(country.getCountry());
		}
		return countriesAsString;
	  }
	  
	  @RequestMapping(value="/getCountryCode", method = RequestMethod.POST)
	  public @ResponseBody CountryInfo getCountryCode(@RequestParam String search_val){
		  System.out.println("Search Value is "+search_val);
		  
		  CountryInfo country = authenticationservice.getCountry(search_val);
		  return country;
	  }
	  
	  
	  
	  
	  
	  // visa_no/pass_no autopopulate
	  
	  
	  
	/*  @RequestMapping(value="/visa_pass_no", method = RequestMethod.POST)
	  public @ResponseBody List<String> show_visa_pass_no(@RequestParam String search_val){
		  
		  System.out.println("inside pass auto controller");
		  
		  System.out.println("Search Value of pass_no is "+search_val);
		  
		
		 List<PassportInfo> pass_no=authenticationservice.getPassNoList(search_val);
		//  List<String> pass_no=authenticationservice.getSearch(search_val);
		  
		  System.out.println("Countries is "+pass_no.toString());
		
		 
		  
		  
	
		  List<String> passnoAsString = new ArrayList<String>();
		  
		  for (PassportInfo passno : pass_no) {
			  passnoAsString.add(passno.getPassport_num());
		
		  }
	
		  
		 // System.out.println("result"+passnoAsString);
		  
		return passnoAsString;
		  
	  }
	  */
	
	  
	  
	  
	  
	  @RequestMapping(value="/visa_pass_no", method = RequestMethod.POST)
	  public @ResponseBody List<String> show_visa_pass_no(@RequestParam String search_val){
		  
		  System.out.println("inside pass auto controller");
		  
		  System.out.println("Search Value of pass_no is "+search_val);
		  
		
		List<PassportInfo> pass_no=authenticationservice.getPassNoList(search_val);
		
		List<VisaInfo> visa_no=authenticationservice.getVisaNoList(search_val);
		
	    //   List<String> pass_no=authenticationservice.getSearch(search_val);
		  
		  System.out.println("Countries is "+pass_no.toString());
		
		 
		  
		  

		 List<String> passnoAsString = new ArrayList<String>();
		  for (PassportInfo passno : pass_no) {
			  passnoAsString.add(passno.getPassport_num());
		
		  }
		  
		  System.out.println("checking"+passnoAsString);
		  
		  List<String> visanoAsString=new ArrayList<String>();
		  for(VisaInfo visano:visa_no){
			  
			  visanoAsString.add(visano.getVisa_number());
		  }
		  
		  
		  
		  List<String> uniqueListPass = new ArrayList<String>();
		    for(int i=0;i<passnoAsString.size();i++) {
		        if(!uniqueListPass.contains(passnoAsString.get(i)))
		            uniqueListPass.add(passnoAsString.get(i));
		    }
		  
		    System.out.println("unique list"+uniqueListPass);
		
		/*  List<String> passnoAsString = new ArrayList<String>();
		 for(String passno:pass_no){
			 passnoAsString.add(passno);
		}
              */
		    
		    
		    List<String> uniqueListVisano = new ArrayList<String>();
		    for(int i=0;i<visanoAsString.size();i++) {
		        if(!uniqueListVisano.contains(visanoAsString.get(i)))
		            uniqueListVisano.add(visanoAsString.get(i));
		    }
		  
		    
		    
		  List<String> newList = new ArrayList<String>();
		  newList.addAll(uniqueListVisano);
		  newList.addAll(uniqueListPass);
		  
		 System.out.println("result of query"+newList);
		  
		  
		  
		//  return pass_no;
		  
		return newList;
		  
	  }
	  
	
	  
	  
}
