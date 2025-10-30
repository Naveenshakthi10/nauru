package com.nauru.visa.validator;



import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.service.AuthenticationService;


@Component()
public class ApplicantFormValidator implements Validator{
	
	@Autowired
	public AuthenticationService authenticationservice;
	
	public boolean supports(Class<?> clazz) {
        return ApplicantInfo.class.isAssignableFrom(clazz);
    }
	
	
	private Pattern pattern;
	 private Matcher matcher;
	 
	 private static final String EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"   + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
	 
	String MOBILE_PATTERN = "[0-9]{10}";
	 
	/*String MOBILE_PATTERN="^[-+]?[0-9]*\\.?[0-9]+$";
	 
	String MOBILE_PATTERN="[0-9]+";*/
	
	public void validate(Object target, Errors errors ){
		ApplicantInfo applicantInfo = (ApplicantInfo) target;
		
		System.out.println("Inside Applicant validater");
		
		//Passport number
				String passportno = applicantInfo.getPassport_info().getPassport_num();
				
				  if(passportno==null || passportno.isEmpty())
				  {
			           errors.rejectValue("passport_info.passport_num", "applicantInfo.passportno.empty");
			         
				  }
				
				//Sur_name
				
				String sur_name=applicantInfo.getPassport_info().getSur_name();
				//System.out.println("surname"+sur_name);
				if(sur_name==null || sur_name.isEmpty())
				{
						/*	errors.rejectValue("passport_info.sur_name",
									"lengthOfUser.registration.userName",
									"Surname cannot be empty");
							*/
					errors.rejectValue("passport_info.sur_name","applicantInfo.sur_name.empty");
					
							//errors.reject("passport_info.sur_name", errors, "applicantInfo.sur_name.empty");
				
				}
						
				//First_name
				
				String first_name=applicantInfo.getPassport_info().getFirst_name();
				//System.out.println("surname"+sur_name);
				if(first_name==null || first_name.isEmpty())
				{
									/*errors.rejectValue("passport_info.first_name",
											"lengthOfUser.registration.userName",
											"Name cannot be empty");*/
					errors.rejectValue("passport_info.first_name","applicantInfo.first_name.empty");
				}
				
				//Middle_name
				
				/*String middle_name=applicantInfo.getPassport_info().getMiddle_name();
				//System.out.println("surname"+sur_name);
				if(middle_name==null || middle_name.isEmpty())
				{
					errors.rejectValue("passport_info.middle_name","applicantInfo.middle_name.empty");
				}*/
//Gender
				
				
				String gender= applicantInfo.getPassport_info().getGender();
				System.out.println("Gender value"+gender);
				if(gender.equals("no"))
				{
					System.out.println("Gender");
					errors.rejectValue("passport_info.gender","applicantInfo.gender.invalid");
				}
				
				//Visa Type
				
				
				//Long type=applicantInfo.getVisainfo().getVisa_type();
				String type=applicantInfo.getVisainfo().getVisa_type();
				System.out.println("type:"+type);
				if(type.equals("no"))
				{
					errors.rejectValue("visainfo.visa_type","applicantInfo.type.invalid");
				}
				
				//Duration
				
				Long duration=applicantInfo.getVisainfo().getDuration();
				System.out.println("duration:"+duration);
				if(duration==9)
				{
					errors.rejectValue("visainfo.duration","applicantInfo.duration.invalid");
				}
				
				if(duration == 0)		//selected is other
				{
					Long dur=applicantInfo.getVisainfo().getDuration_type();
					if(dur == 9)
					{
						errors.rejectValue("visainfo.duration_type","applicantInfo.duration_type.null");
					}
					Long dur1=applicantInfo.getVisainfo().getMonths();
					if(dur1== null)
					{
						errors.rejectValue("visainfo.months","applicantInfo.duration_month.null");
					}
					
				}
				//Category
				
				
				Long category=applicantInfo.getVisainfo().getCategory();
				System.out.println("category:"+category);
				if(category==0)
				{
					errors.rejectValue("visainfo.category","applicantInfo.category.invalid");
				}
				
				//Address
				
				String address=applicantInfo.getPassport_info().getAddress();

				if(address==null || address.isEmpty())
				{
					errors.rejectValue("passport_info.address","applicantInfo.address.empty");
				}
				
				//phone
				
				String phone = applicantInfo.getPhone();
				
				  /*if(phone==null || phone.isEmpty() || phone.length()>15)*/
				if(phone.length()>15)
				  {
					  pattern = Pattern.compile(MOBILE_PATTERN);  
					   matcher = pattern.matcher(phone);  
					   if (!matcher.matches()) {  
			           errors.rejectValue("phone", "applicantInfo.phone.invalid");
					   }
				  }
				  
				//Email	
					String email = applicantInfo.getEmail();
					if(email == null || email.isEmpty())
					{
						
						errors.rejectValue("email",	"applicantInfo.email.empty");
					//}
					}
					
					else if(email!=null)
					{
						pattern=Pattern.compile(EMAIL_PATTERN);
						matcher=pattern.matcher(email);
						if(!matcher.matches()){
						errors.rejectValue("email",	"applicantInfo.email.invalid");
					}}
			
				
				
				
				
				
				//Nationality
					String nationality = applicantInfo.getPassport_info().getNationality();
					if(nationality== null || nationality.isEmpty())
					{
						
						
					
						  errors.rejectValue("passport_info.nationality", "applicantInfo.nationality.empty");
					}
					else if(nationality != null){
					 
						boolean valid = authenticationservice.isCountryValid(nationality);
						if(valid){
							//doNothing
						}else{
							errors.rejectValue("passport_info.nationality", "applicantInfo.nationality.invalid");
						}
						
					}
				//Visa request date
					Date visarequest_date = applicantInfo.getVisainfo().getRequest_date();
					if(visarequest_date== null )
					{
						
						errors.rejectValue("visainfo.request_date", "applicantInfo.visarequest_date.null");
					}
					
				//Arrival date
					/*Date arrival_date = applicantInfo.getArrival_date();
					
					 if(arrival_date==null)
				
					{
						
						 errors.rejectValue("arrival_date", "applicantInfo.arrival_date.null");
					
					}*/
					
					
				//Departure date
					/*Date departure_date = applicantInfo.getDeparture_date();
					if(departure_date== null )
					{
						
						errors.rejectValue("departure_date", "applicantInfo.departure_date.null");
					}*/
				
				  
				
	}
	public void validate_newvisa(Object target, Errors errors)
	{
		ApplicantInfo applicant=(ApplicantInfo)target;
		
		Date req_date=applicant.getVisainfo().getRequest_date();
		
		if(req_date== null )
		{
			
			errors.rejectValue("visainfo.request_date", "applicantInfo.visarequest_date.null");
		}
		
		String visa_num=applicant.getVisainfo().getVisa_number();
		if(visa_num.isEmpty() || visa_num == null)
		{
			errors.rejectValue("visainfo.visa_number", "applicantInfo.visa_number.null");
		}
		
		String passportno = applicant.getPassport_info().getPassport_num();
		  if(passportno==null || passportno.isEmpty())
		  {
	           errors.rejectValue("passport_info.passport_num", "applicantInfo.passportno.empty");
		  }
		
		//Sur_name
		
		String sur_name=applicant.getPassport_info().getSur_name();
		if(sur_name==null || sur_name.isEmpty())
		{
			errors.rejectValue("passport_info.sur_name","applicantInfo.sur_name.empty");
		}
				
		//First_name
		
		String first_name=applicant.getPassport_info().getFirst_name();
		if(first_name==null || first_name.isEmpty())
		{
			errors.rejectValue("passport_info.first_name","applicantInfo.first_name.empty");
		}
		
	//Gender
		
		
		String gender= applicant.getPassport_info().getGender();
		System.out.println("Gender value"+gender);
		if(gender.equals("no"))
		{
			System.out.println("Gender");
			errors.rejectValue("passport_info.gender","applicantInfo.gender.invalid");
		}
		
		
		String type=applicant.getVisainfo().getVisa_type();
		System.out.println("type:"+type);
		if(type.equals("no"))
		{
			errors.rejectValue("visainfo.visa_type","applicantInfo.type.invalid");
		}
		
	
		//Category
		
		
		Long category=applicant.getVisainfo().getCategory();
		System.out.println("category:"+category);
		if(category==0)
		{
			errors.rejectValue("visainfo.category","applicantInfo.category.invalid");
		}
		
		//Address
		
		String address=applicant.getPassport_info().getAddress();

		if(address==null || address.isEmpty())
		{
			errors.rejectValue("passport_info.address","applicantInfo.address.empty");
		}
		
		//phone
		
		String phone = applicant.getPhone();
		
		  /*if(phone==null || phone.isEmpty() || phone.length()>15)*/
		if(phone.length()>15)
		  {
			  pattern = Pattern.compile(MOBILE_PATTERN);  
			   matcher = pattern.matcher(phone);  
			   if (!matcher.matches()) {  
	           errors.rejectValue("phone", "applicantInfo.phone.invalid");
			   }
		  }
		  
		//Email	
			String email = applicant.getEmail();
			if(email == null || email.isEmpty())
			{
				
				errors.rejectValue("email",	"applicantInfo.email.empty");
			//}
			}
			
			else if(email!=null)
			{
				pattern=Pattern.compile(EMAIL_PATTERN);
				matcher=pattern.matcher(email);
				if(!matcher.matches()){
				errors.rejectValue("email",	"applicantInfo.email.invalid");
			}}
	
		
		
		
		
		
		//Nationality
			String nationality = applicant.getPassport_info().getNationality();
			if(nationality== null || nationality.isEmpty())
			{
				
				
			
				  errors.rejectValue("passport_info.nationality", "applicantInfo.nationality.empty");
			}
			else if(nationality != null){
			 
				boolean valid = authenticationservice.isCountryValid(nationality);
				if(valid){
					//doNothing
				}else{
					errors.rejectValue("passport_info.nationality", "applicantInfo.nationality.invalid");
				}
				
			}
	
		//Arrival date
		/*	Date arrival_date = applicant.getArrival_date();
			 if(arrival_date==null)
			{
				 errors.rejectValue("arrival_date", "applicantInfo.arrival_date.null");
			}*/
			
			
		//Departure date
			/*Date departure_date = applicant.getDeparture_date();
			if(departure_date== null )
			{
				errors.rejectValue("departure_date", "applicantInfo.departure_date.null");
			}
			*/
			Date visa_issue=applicant.getVisainfo().getIssued_date();
			if(visa_issue== null)
			{
				errors.rejectValue("visainfo.issued_date", "applicantInfo.issued_date.null");
			}
			
			Date visa_exp=applicant.getVisainfo().getExpiry_date();
			if(visa_exp== null)
			{
				errors.rejectValue("visainfo.expiry_date", "applicantInfo.expiry_date.null");
			}
	}
	
    
}