package com.nauru.visa.validator;


import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.service.AuthenticationService;

@Component()
public class CancelFormValidator implements Validator
{
	@Autowired
	public AuthenticationService authenticationService;
	
	public boolean supports(Class<?> clazz){
		return CancelInfo.class.isAssignableFrom(clazz);
		
	}
	public void validate(Object target, Errors errors ){
		CancelInfo cancelInfo=(CancelInfo)target;
		
		System.out.println("Inside cancel validator");
		
	//request date 
		Date request_date=cancelInfo.getCancel_requestdate();
		if(request_date==null)
		{
			errors.rejectValue("cancel_requestdate", "cancelinfo.requestdate.empty");
		}
		
	//reason for cancel
	
		String reason=cancelInfo.getReason();
		if(reason==null || reason.isEmpty()) 
		{
			errors.rejectValue("reason","cancelinfo.reason.empty");
		}
		
		
	}

}
