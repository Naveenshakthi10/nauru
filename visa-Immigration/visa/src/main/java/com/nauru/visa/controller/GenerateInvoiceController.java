//package com.nauru.visa.controller;
//
//import java.text.SimpleDateFormat;
//import java.util.Calendar;
//import java.util.Date;
//
//import javax.validation.Valid;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.servlet.ModelAndView;
//
//import com.nauru.visa.models.ApplicantInfo;
//import com.nauru.visa.service.VisaApplicationService;
//
//@Controller
//@RequestMapping(value="/visa/generateinvoice")
//public class GenerateInvoiceController
//{
//	@Autowired
//	public VisaApplicationService visaapplicationservice;
//	
//	/*@RequestMapping(value="/visa/generateinvoice", method=RequestMethod.GET)
//	public ModelAndView visa_apply_new(Model model){
//		
//		
//		return new ModelAndView("preview-invoice", "applicantinfo", new ApplicantInfo());
//		//return "visa_applicationform";
//		
//	}*/
//	
//	
//	@RequestMapping(value="/directorapproval/{id}/{status}/generateinvoice", method=RequestMethod.POST)
//	public ModelAndView preview_director_approval(@PathVariable Long id , @PathVariable String status, 
//									@ModelAttribute("applicantinfo") @Valid ApplicantInfo applicantInfo,
//									BindingResult result){
//		
//		
//		if(result.hasErrors()){
//			return new ModelAndView("visa_check_eligibility");
//		}
//		
//
////due date + 5
//		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//		Calendar c = Calendar.getInstance();
//		c.setTime(new Date()); // Now use today date.
//		c.add(Calendar.DATE, 5); // Adding 5 days
//		String output = sdf.format(c.getTime());
//		System.out.println(output);
//
//
////		applicantInfo.getPaymentinfo().setDue_date(output);
//			//applicantInfo.getPaymentinfo().setStatus("Draft");
//		
//	visaapplicationservice.updateApplicant(applicantInfo);
//	
//	
//		ModelAndView modelview = new ModelAndView("preview-invoice");
//		modelview.addObject("applicantinfo", applicantInfo);
//		modelview.addObject("id",id);
//		modelview.addObject("status",status);
//		return modelview;
//
//}
//}
