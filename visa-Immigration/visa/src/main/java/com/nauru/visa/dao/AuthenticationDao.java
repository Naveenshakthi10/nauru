package com.nauru.visa.dao;

import java.sql.SQLException;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;

@Transactional
public interface AuthenticationDao {
	
	public Long checkLogin(String username, String password) throws SQLException;
	public Users getUser(Long id);
	public Long add_user(Users user);
	public Roles get_role(Long id);
	public boolean checkEmailExists(String email);
	public List<Roles> allRoles();
	public List<CountryInfo> getAllCountries(String value);
	public List<CountryInfo> getCountryListempty(String value);
	public boolean isCountryValid(String country);
	public List<PassportInfo> getPassNo(String value);
	
	public List<VisaInfo> getVisaNo(String value);
	
	public List<ApplicantInfo> SearchAuto(String value);
	
	public List<String>getNames();
	public List<Users>getNamesof(String users, Integer id);
	public List<Users>getNamesof();
	public List<String> getSearch(String value);
	
	public CountryInfo getCountry(String Country);
	

}
