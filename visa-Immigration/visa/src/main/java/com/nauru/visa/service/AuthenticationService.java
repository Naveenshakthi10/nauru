package com.nauru.visa.service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;

@Transactional
public interface AuthenticationService {
	
	public Long check_login(String email , String password );
	public boolean is_active();
	public Users getuser(Long id);
	public Long add_user(Users user);
	public Roles get_role(Long id);
	public boolean checkEmailExists(String email);
	public String generate_hash(String input);
	public List<Roles> allRoles();
	
	public List<CountryInfo> getCountryList(String value);
	public List<CountryInfo> getCountryListempty(String value);
	public boolean isCountryValid(String country);
	public List<PassportInfo> getPassNoList(String value);
	
	public List<VisaInfo> getVisaNoList(String value);
	
	
	public List<Users>getNamesof(String users,Integer id);
	public List<String>getNames();
	public List<Users>getNamesof();
	
	public List<String> getSearch(String value);
	
	public CountryInfo getCountry(String Country);

	
	

}
