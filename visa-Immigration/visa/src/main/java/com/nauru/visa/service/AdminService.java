package com.nauru.visa.service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.BlacklIstedInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.DeportedInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.OverStayedInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Sponsorinfo;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.TravelBanInfo;
import com.nauru.visa.models.UserToken;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
@Transactional
public interface AdminService {
	
	public List<Users> getAllUsers();
	public Long saveBlackListed(BlacklIstedInfo blacklistedInfo);
	public List<BlacklIstedInfo> getAllBlacklisted();
	public BlacklIstedInfo getBlacklistedbyID(Long id);
	public BlacklIstedInfo getbyPassportnum(String passport_num);
	public Long updateBlacklisted(BlacklIstedInfo blacklistedinfo);

	
	public Users getUser(Long id);
	public Long updateUser(Users User);
	public Users getUserByEmai(String email);
	public boolean createToken(Users user);
	public UserToken getUserToken(String token);
	public Long updateUserToken(UserToken usertk);
	
	public boolean updateUserPassword(String password, Long user_id);
	
	public Long deleteUser(Long id);
	public Long deleteBlacklisted(Long id);
	
	
	public Long saveVisaTypes(VisaTypeInfo visatype);
	public List<VisaTypeInfo> getAllVisaTypes();
	public VisaTypeInfo getVisaType(Long id);
	public Long updateVisaType(VisaTypeInfo visatype);
	public Long deleteVisaType(Long id);
	public List<TemplatesInfo> getTemplatebyType(String type);
	
	public List<CountryInfo> getallCountries();
	public CountryInfo getCountry(Long id);
	public Long saveCountry(CountryInfo country);
	public Long updateCountry(CountryInfo country);
	
	
	//Flight Details
		public List<Flight_info> getallFlights();
		public Long saveFlightInfo(Flight_info flight_info);
		public Flight_info getFlight(Long id);
		public Long updateFlightInfo(Flight_info flight);
		public Long deleteFlight(Long id);
		
	
	//Templates
			public Long saveTemplate(TemplatesInfo template);
			public TemplatesInfo getTemplate(Long id);
			public Long updateTemplate(TemplatesInfo templateinfo);
			public TemplatesInfo getTemplatebyName(String template_name);
			public List<TemplatesInfo> getAllTemplates(String template_type);
			public TemplatesInfo getTembynameandtype(String template_name, String template_type);
	
	
	//Ajax Process
	public List<PassportInfo> getPassportList(String value);
	public PassportInfo getPassportbyNum(String value);
	public List<VisaInfo> getvisaList(String value);

	
	//sponsor
	
	public Long saveSponsor(Sponsorinfo sponsorinfo);
	public List<Sponsorinfo> getallSponsor();
	public Sponsorinfo getSponsor(Long id);
	public Long updateSponsorInfo(Sponsorinfo sponsorinfo);
	public Long deleteSponsor(Long id);
	
	
	//Upload Controller
	public CountryInfo getCountryCodebyName(String country_name);
	public CountryInfo getCountryNamebyCode(String country_code);
	public Long getCategoryName(String visa_type, String classification, String category);
	public Long getAppIdbyVisaNum(String visaString);
	
	public PassportInfo getPassportInfo(String passport_num);

	//deported
	public Long saveDeported(DeportedInfo deported);
	public List<DeportedInfo> getAllDeported();
	public DeportedInfo getDeportById(Long id);
	public Long updateDeported(DeportedInfo deportinfo);

	
	//travel bann
	public Long saveTravelBanned(TravelBanInfo travel);
	public List<TravelBanInfo> getAllTravelBanned();
	public TravelBanInfo getTravelBanById(Long id);
	public Long updateTravelbaned(TravelBanInfo travelbaninfo);
	
	//Overstayed
	public List<OverStayedInfo> getAllOverstayed();
	public OverStayedInfo getOverstayed(Long id);
	public PassportInfo getPassport(Long id);
	public VisaInfo getVisaInfo(Long id);
	public Long updateOverstayed(OverStayedInfo overstayed);
	public List<OverStayedInfo> list(Integer offset, Integer maxResults);
	public Long getOverstayedCount();
	
	//Country validation
	public boolean isCountryNameExists(String country_name );
	public boolean isCountryCodeExists(String country_code );
	

	//country filter
	public List<CountryInfo> CountryFilter(String value);
	
	//ban serach
	public List<BlacklIstedInfo> getBlacklistedSearchResult(String searchValue, String filterBy);
	public List<TravelBanInfo> getTravelbanSearchResult(String searchValue, String filterBy);
	public List<DeportedInfo> getDeportSearchResult(String searchValue, String filterBy);
	public List<OverStayedInfo> getOverstayedSearchResult(String searchValue, String filterBy);
	public List<Sponsorinfo> getSearchResultSponsor(String searchValue, String filterBy);

    //deactivating visa
    public Long deactivateVisa(Long visanumber);
	public List<ApplicantInfo> listDeactivatedVisa();
	public VisaInfo activateVisa(Long visaid);
	public ApplicantInfo activateApplication(Long visaid);
	public List<ApplicantInfo> getDeactivatedSearchResult(String searchValue, String filterBy);
	public Long deactivateApplicatInfo (Long visaNumber);

//cehcking flight alerdy exist
	
	public boolean isFlightExists(String fname,String fnum);








	

}
