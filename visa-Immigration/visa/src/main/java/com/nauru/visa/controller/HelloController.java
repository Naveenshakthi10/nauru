/*package com.nauru.visa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.visa.models.Users;
import com.nauru.visa.service.AuthenticationService;

@Controller
public class HelloController {
	
	@Autowired
	public AuthenticationService authenticationservice;
	
	@RequestMapping(value = "/login", method = RequestMethod.GET)
    public String login(@RequestParam(value="name", required=false, defaultValue="World") String name, Model model) {
        model.addAttribute("name", name);
        return "login";
    }
	
	@RequestMapping(value="/login", method=RequestMethod.POST)
	public ModelAndView post_login_form(Model model ,@ModelAttribute("loginBean") Users user, BindingResult result){
		
		System.out.println("Executed Login POST");
		System.out.println("Username is "+ user.getEmail());
		System.out.println("Password is "+user.getPassword());
		
		boolean userexists = authenticationservice.check_login(user.getEmail(), user.getPassword());
		
		if(userexists){
			
			return new ModelAndView("redirect:/visa/listapplications");
		}else{
			model.addAttribute("invalid", "Invalid User");
			return new ModelAndView("redirect:/login");
		}
				
			
	}
	
	@RequestMapping(value = "/list", method = RequestMethod.GET)
    public String list_applications(@RequestParam(value="name", required=false, defaultValue="World") String name, Model model) {
        model.addAttribute("name", name);
        return "list";
    }
	  @RequestMapping(value = "/visa_applicationform", method = RequestMethod.GET)
	    public String visa_application_form(Model model) {
	        model.addAttribute("name","hello");
	        return "visa_applicationform";
	    } 
	
	  
	  @RequestMapping(value = "/list", method = RequestMethod.GET)
	    public String visa_list(Model model) {
	        model.addAttribute("name","hello");
	        return "list";
	    } 
	  
	  @RequestMapping(value = "/visa_application_preview", method = RequestMethod.GET)
	    public String visa_application_preview(Model model) {
	        model.addAttribute("name","hello");
	        return "visa_application_preview";
	    } 
	  	       
	 @RequestMapping(value = "/visa_check_eligibility", method = RequestMethod.GET)
	    public String visa_check_eligibility(Model model) {
	        model.addAttribute("name","hello");
	        return "visa_check_eligibility";
	    }
	 
       
@RequestMapping(value = "/visa_check_eligibility_preview", method = RequestMethod.GET)
  public String visa_check_eligibility_preview(Model model) {
      model.addAttribute("name","hello");
      return "visa_check_eligibility_preview";
  }
	  	        
	  @RequestMapping(value = "/applicant-invoiced-preview", method = RequestMethod.GET)
	    public String applicant_invoiced_preview(Model model) {
	        model.addAttribute("name","hello");
	        return "applicant-invoiced-preview";
	    } 
	  
	  @RequestMapping(value = "/preview-invoice", method = RequestMethod.GET)
	    public String preview_invoice(Model model) {
	        model.addAttribute("name","hello");
	        return "preview-invoice";
	    } 
	  @RequestMapping(value = "/visa-invoice-form", method = RequestMethod.GET)
	    public String visa_invoice(Model model) {
	        model.addAttribute("name","hello");
	        return "visa-invoice-form";
	    } 
	  @RequestMapping(value = "/visa-issued", method = RequestMethod.GET)
	    public String visa_issued(Model model) {
	        model.addAttribute("name","hello");
	        return "visa-issued";
	    } 
	

	  @RequestMapping(value = "/upload-payment-receipt", method = RequestMethod.GET)
	    public String upload_payment_receipt(Model model) {
	        model.addAttribute("name","hello");
	        return "upload-payment-receipt";
	    } 
	
	  @RequestMapping(value = "/visa-issued-peview", method = RequestMethod.GET)
	    public String visa_issued_peview(Model model) {
	        model.addAttribute("name","hello");
	        return "visa-issued-peview";
	    } 
	  
}
*/