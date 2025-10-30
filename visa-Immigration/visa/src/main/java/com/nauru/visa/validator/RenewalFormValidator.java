package com.nauru.visa.validator;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.service.AuthenticationService;


@Component()
public class RenewalFormValidator implements Validator {

	@Autowired
	public AuthenticationService authenticationService;
	
	public boolean supports(Class<?> clazz){
		return RenewalInfo.class.isAssignableFrom(clazz);
		
	}
	public void validate(Object target, Errors errors ){
		RenewalInfo renewalInfo=(RenewalInfo)target;
		System.out.println("Inside renewal validator");
		
		// request Date
		
		Date request=renewalInfo.getRenewal_requestdate();
		System.out.println(request);
		if(request == null)
		{
			errors.rejectValue("renewal_requestdate", "renewalinfo.requestdate");
		}
		
		// Duration
		
		Long duration=renewalInfo.getVisainfo().getDuration();
		if(duration == 9)
		{
			errors.rejectValue("visainfo.duration","renewalinfo.duration.null");
		}
		
		if(duration==0)
		{
		Long dur_month=renewalInfo.getVisainfo().getMonths();
		if(dur_month==null)
		{
			errors.rejectValue("visainfo.months","renewalinfo.dur_month.null");
		}
		Long dur_year= renewalInfo.getVisainfo().getDuration_type();
		if(dur_year==9)
		{
			errors.rejectValue("visainfo.duration_type","renewalinfo.dur_type.null");
		}
		}
		
		
	}
	
	public void validate_passport(Object target, Errors errors ){
		PassportInfo passport=(PassportInfo)target;
		System.out.println("Inside passport validator");
		
		
		String passport_num=passport.getPassport_num();
		System.out.println("New Number:"+passport_num);
		if(passport_num==null || passport_num.isEmpty())
		{
			
			errors.rejectValue("passport_num","passportinfo.passport_num.empty");
		}
		
		
		Date request_date=passport.getReevidence_requestdate();	
		System.out.println("New Date:"+request_date);
		if(request_date == null)	
		{		
			errors.rejectValue("reevidence_requestdate", "passportinfo.requestdate");	
		}
		
		String gendr=passport.getGender();
		if(gendr.equals("no"))
		{
			errors.rejectValue("gender", "passportinfo.gender.null");	
		}
		
		Date issue_date=passport.getCreate_date();	
		if(issue_date == null)	
		{		
			errors.rejectValue("create_date", "passportinfo.issuedate.null");	
		}
		
		Date exp_date=passport.getWrite_date();
		if(exp_date == null)	
		{		
			errors.rejectValue("write_date", "passportinfo.expdate.null");	
		}
	}
	
	
	
}
