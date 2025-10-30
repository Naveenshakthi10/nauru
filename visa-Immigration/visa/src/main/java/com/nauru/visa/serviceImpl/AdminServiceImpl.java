package com.nauru.visa.serviceImpl;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.visa.dao.AdminDao;
import com.nauru.visa.dao.ArrivalDao;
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
import com.nauru.visa.service.AdminService;
@Service("AdminService")
public class AdminServiceImpl implements AdminService {
	
	@Autowired
	public AdminDao admindao;

	@Override
	public List<Users> getAllUsers() {
		// TODO Auto-generated method stub
		return admindao.getAllUsers();
	}

	@Override
	public Long saveBlackListed(BlacklIstedInfo blacklistedInfo) {
		// TODO Auto-generated method stub
		return admindao.saveBlackListed(blacklistedInfo);
	}

	@Override
	public List<BlacklIstedInfo> getAllBlacklisted() {
		// TODO Auto-generated method stub
		return admindao.getAllBlacklisted();
	}

	@Override
	public BlacklIstedInfo getBlacklistedbyID(Long id) {
		// TODO Auto-generated method stub
		return admindao.getBlacklistedbyID(id);
	}

	@Override
	public Users getUser(Long id) {
		// TODO Auto-generated method stub
		return admindao.getUser(id);
	}

	@Override
	public Long updateUser(Users User) {
		// TODO Auto-generated method stub
		return admindao.updateUser(User);
	}

	@Override
	public Long deleteUser(Long id) {
		// TODO Auto-generated method stub
		return admindao.deleteUser(id);
	}

	@Override
	public Long deleteBlacklisted(Long id) {
		// TODO Auto-generated method stub
		return admindao.deleteBlacklisted(id);
	}

	@Override
	public Long saveVisaTypes(VisaTypeInfo visatype) {
		// TODO Auto-generated method stub
		return admindao.saveVisaTypes(visatype);
	}

	@Override
	public List<VisaTypeInfo> getAllVisaTypes() {
		// TODO Auto-generated method stub
		return admindao.getAllVisaTypes();
	}

	@Override
	public VisaTypeInfo getVisaType(Long id) {
		// TODO Auto-generated method stub
		return admindao.getVisaType(id);
	}

	@Override
	public Long updateVisaType(VisaTypeInfo visatype) {
		// TODO Auto-generated method stub
		return admindao.updateVisaType(visatype);
	}

	@Override
	public Long deleteVisaType(Long id) {
		// TODO Auto-generated method stub
		return admindao.deleteVisaType(id);
	}

	@Override
	public List<PassportInfo> getPassportList(String value) {
		// TODO Auto-generated method stub
		return admindao.getPassportList(value);
	}

	@Override
	public Users getUserByEmai(String email) {
		// TODO Auto-generated method stub
		return admindao.getUserByEmail(email);
	}

	@Override
	public boolean createToken(Users user) {
		// TODO Auto-generated method stubcrea
		boolean created = false;
		UserToken ut = new UserToken();
		ut.setUser_id(user.getId());
		String user_token = generateToken();
		ut.setUser_token(user_token);
		ut.setIs_expired(0);
		ut.setIs_processed(0);
		Long token_id = admindao.saveUserToken(ut);
		if(token_id != null){
			created = true;
		}
		return created;
	}
	
	public String generateToken(){
		Random r = new Random();
		String new_string = "";
	    String alphabet = "0123465987ABCDEFLMNOPWXYZTG";
	    for (int i = 0; i < 50; i++) {
	    	new_string = new_string+alphabet.charAt(r.nextInt(alphabet.length()));
	    	//alphabet = alphabet+alphabet.charAt(r.nextInt(alphabet.length()));
	        System.out.println(alphabet.charAt(r.nextInt(alphabet.length())));
	        System.out.println("New String is:"+new_string);
	    } 
	    return new_string;
	}

	@Override
	public UserToken getUserToken(String token) {
		// TODO Auto-generated method stub
		return admindao.getutByToken(token);
	}

	@Override
	public boolean updateUserPassword(String password,Long user_id) {
		// TODO Auto-generated method stub
		return admindao.updateUserPassword(password, user_id);
	}

	@Override
	public Long updateUserToken(UserToken usertk) {
		// TODO Auto-generated method stub
		return admindao.updateUserToken(usertk);
	}

	@Override
	public List<CountryInfo> getallCountries() {
		// TODO Auto-generated method stub
		return admindao.getallCountries();
	}

	@Override
	public CountryInfo getCountry(Long id) {
		// TODO Auto-generated method stub
		return admindao.getCountry(id);
	}

	@Override
	public Long saveCountry(CountryInfo country) {
		// TODO Auto-generated method stub
		return admindao.saveCountry(country);
	}

	@Override
	public Long updateCountry(CountryInfo country) {
		// TODO Auto-generated method stub
		return admindao.updateCountry(country);
	}
	
	
	@Override
	public Long saveTemplate(TemplatesInfo template) {
		// TODO Auto-generated method stub
		return admindao.saveTemplate(template);
	}

	@Override
	public TemplatesInfo getTemplate(Long id) {
		// TODO Auto-generated method stub
		return admindao.getTemplate(id);
	}

	@Override
	public Long updateTemplate(TemplatesInfo templateinfo) {
		// TODO Auto-generated method stub
		return admindao.updateTemplate(templateinfo);
	}

	@Override
	public TemplatesInfo getTemplatebyName(String template_name) {
		// TODO Auto-generated method stub
		return admindao.getTemplatebyName(template_name);
	}
	
	@Override
	public List<Flight_info> getallFlights() {
		// TODO Auto-generated method stub
		return admindao.getallFlights();
	}

	@Override
	public Long saveFlightInfo(Flight_info flight_info) {
		// TODO Auto-generated method stub
		return admindao.saveFlightInfo(flight_info);
	}

	@Override
	public Flight_info getFlight(Long id) {
		// TODO Auto-generated method stub
		return admindao.getFlight(id);
	}

	@Override
	public Long updateFlightInfo(Flight_info flight) {
		// TODO Auto-generated method stub
		return admindao.updateFlightInfo(flight);
	}

	@Override
	public Long deleteFlight(Long id) {
		// TODO Auto-generated method stub
		return admindao.deleteFlight(id);
	}

	@Override
	public Long saveSponsor(Sponsorinfo sponsorinfo) {
		// TODO Auto-generated method stub
		return admindao.saveSponsor(sponsorinfo);
	}

	@Override
	public List<Sponsorinfo> getallSponsor() {
		// TODO Auto-generated method stub
		return admindao.getallSponsor();
	}

	@Override
	public Sponsorinfo getSponsor(Long id) {
		// TODO Auto-generated method stub
		return admindao.getSponsor(id);
	}

	@Override
	public Long updateSponsorInfo(Sponsorinfo sponsorinfo) {
		// TODO Auto-generated method stub
		return admindao.updateSponsorInfo(sponsorinfo);
	}

	@Override
	public Long deleteSponsor(Long id) {
		// TODO Auto-generated method stub
		return admindao.deleteSponsor(id);
	}

	@Override
	public BlacklIstedInfo getbyPassportnum(String passport_num) {
		// TODO Auto-generated method stub
		return admindao.getbyPassportnum(passport_num);
	}

	@Override
	public List<TemplatesInfo> getAllTemplates(String template_type) {
		// TODO Auto-generated method stub
		return admindao.getAllTemplates(template_type);
	}

	@Override
	public TemplatesInfo getTembynameandtype(String template_name, String template_type) {
		// TODO Auto-generated method stub
		return admindao.getTembynameandtype(template_name, template_type);
	}

	@Override
	public CountryInfo getCountryCodebyName(String country_name) {
		// TODO Auto-generated method stub
		
		return admindao.getCountryCodebyName(country_name);
	}

	@Override
	public List<TemplatesInfo> getTemplatebyType(String type) {
		// TODO Auto-generated method stub
		return admindao.getTemplatebyType(type);
	}

	
	@Override
	public Long getCategoryName(String visa_type, String classification,
			String category) {
		// TODO Auto-generated method stub
		return admindao.getCategoryName(visa_type, classification, category);
	}

	@Override
	public Long getAppIdbyVisaNum(String visaString) {
		// TODO Auto-generated method stub
		return admindao.getAppIdbyVisaNum(visaString);
	}

	@Override
	public PassportInfo getPassportbyNum(String value) {
		// TODO Auto-generated method stub
		return admindao.getPassportbyNum(value);
	}

	@Override
	public Long saveDeported(DeportedInfo deported) {
		// TODO Auto-generated method stub
		return admindao.saveDeported(deported);
	}

	@Override
	public List<DeportedInfo> getAllDeported() {
		// TODO Auto-generated method stub
		return admindao.getAllDeported();
	}

	@Override
	public Long saveTravelBanned(TravelBanInfo travel) {
		// TODO Auto-generated method stub
		return admindao.saveTravelBanned(travel);
	}

	@Override
	public List<TravelBanInfo> getAllTravelBanned() {
		// TODO Auto-generated method stub
		return admindao.getAllTravelBanned();
	}

	@Override
	public DeportedInfo getDeportById(Long id) {
		// TODO Auto-generated method stub
		return admindao.getDeportById(id);
	}

	@Override
	public TravelBanInfo getTravelBanById(Long id) {
		// TODO Auto-generated method stub
		return admindao.getTravelBanById(id);
	}

	@Override
	public Long updateBlacklisted(BlacklIstedInfo blacklistedinfo) {
		// TODO Auto-generated method stub
		return admindao.updateBlacklisted(blacklistedinfo);
	}

	@Override
	public Long updateDeported(DeportedInfo deportinfo) {
		// TODO Auto-generated method stub
		return admindao.updateDeported(deportinfo);
	}

	@Override
	public Long updateTravelbaned(TravelBanInfo travelbaninfo) {
		// TODO Auto-generated method stub
		return admindao.updateTravelbaned(travelbaninfo);
	}

	@Override
	public boolean isCountryNameExists(String country_name) {
		// TODO Auto-generated method stub
		return admindao.isCountryNameExists(country_name);
	}

	@Override
	public boolean isCountryCodeExists(String country_code) {
		// TODO Auto-generated method stub
		return admindao.isCountryCodeExists(country_code);
	}

	@Override
	public List<CountryInfo> CountryFilter(String value) {
		// TODO Auto-generated method stub
		return admindao.CountryFilter(value);
	}

	@Override
	public List<OverStayedInfo> getAllOverstayed() {
		// TODO Auto-generated method stub
		return admindao.getAllOverstayed();
	}

	@Override
	public OverStayedInfo getOverstayed(Long id) {
		// TODO Auto-generated method stub
		return admindao.getOverstayed(id);
	}

	@Override
	public PassportInfo getPassport(Long id) {
		// TODO Auto-generated method stub
		return admindao.getPassport(id);
	}

	@Override
	public VisaInfo getVisaInfo(Long id) {
		// TODO Auto-generated method stub
		return admindao.getVisaInfo(id);
	}

	@Override
	public Long updateOverstayed(OverStayedInfo overstayed) {
		// TODO Auto-generated method stub
		return admindao.updateOverstayed(overstayed);
	}

	@Override
	public List<OverStayedInfo> list(Integer offset, Integer maxResults) {
		// TODO Auto-generated method stub
		return admindao.list(offset, maxResults);
	}

	@Override
	public Long getOverstayedCount() {
		// TODO Auto-generated method stub
		return admindao.getOverstayedCount();
	}

	@Override
	public CountryInfo getCountryNamebyCode(String country_code) {
		// TODO Auto-generated method stub
		return admindao.getCountryNamebyCode(country_code);
	}
	
	@Override
	public PassportInfo getPassportInfo(String passport_num) {
		// TODO Auto-generated method stub
		return admindao.getPassportInfo(passport_num);
	}

	@Override
	public List<BlacklIstedInfo> getBlacklistedSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return admindao.getBlacklistedSearchResult(searchValue, filterBy);
	}

	@Override
	public List<TravelBanInfo> getTravelbanSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return admindao.getTravelbanSearchResult(searchValue, filterBy);
	}

	@Override
	public List<DeportedInfo> getDeportSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return admindao.getDeportSearchResult(searchValue, filterBy);
	}

	@Override
	public List<OverStayedInfo> getOverstayedSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return admindao.getOverstayedSearchResult(searchValue, filterBy);
	}

	@Override
	public List<Sponsorinfo> getSearchResultSponsor(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return admindao.getSearchResultSponsor(searchValue, filterBy);
	}

	@Override
	public List<VisaInfo> getvisaList(String value) {
		// TODO Auto-generated method stub
		return admindao.getvisaList(value);
	}

	@Override
	public Long deactivateVisa(Long visanumber) {
		// TODO Auto-generated method stub
		return admindao.deactivateVisa(visanumber);
	}

	@Override
	public List<ApplicantInfo> listDeactivatedVisa() {
		// TODO Auto-generated method stub
		return admindao.listDeactivatedVisa();
	}

	@Override
	public VisaInfo activateVisa(Long visaid) {
		// TODO Auto-generated method stub
		return admindao.activateVisa(visaid);
	}

@Override
	public List<ApplicantInfo> getDeactivatedSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		return admindao.getDeactivatedSearchResult(searchValue, filterBy);
	}

	@Override
	public boolean isFlightExists(String fname, String fnum) {
		// TODO Auto-generated method stub
		return admindao.isFlightExists(fname, fnum);
	}

	@Override
	public Long deactivateApplicatInfo(Long visaNumber) {
		// TODO Auto-generated method stub
		return admindao.deactivateApplication(visaNumber);
	}

	@Override
	public ApplicantInfo activateApplication(Long visaid) {
		// TODO Auto-generated method stub
		return admindao.activateApplication(visaid);
	}

	

	

}
