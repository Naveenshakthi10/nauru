package com.nauru.visa.serviceImpl;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.List;

import org.hibernate.criterion.ExistsSubqueryExpression;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.visa.dao.AuthenticationDao;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.service.AuthenticationService;

@Service("AuthenticationService")
public class AuthenticationServiceImpl implements AuthenticationService {
	
	@Autowired
	private AuthenticationDao authenticationdao;
	
	public void setAuthenticationDao(AuthenticationDao authenticationdao) {
		this.authenticationdao = authenticationdao;
	}

	@Override
	public Long check_login(String email, String password) {
		// TODO Auto-generated method stub
		Long exists = null;
		try {
			 exists =  authenticationdao.checkLogin(email, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//return false;
		return exists;
	}

	@Override
	public boolean is_active() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Users getuser(Long id) {
		// TODO Auto-generated method stub
		return authenticationdao.getUser(id);
	}

	@Override
	public Long add_user(Users user) {
		// TODO Auto-generated method stub
		return authenticationdao.add_user(user);
	}

	@Override
	public Roles get_role(Long id) {
		// TODO Auto-generated method stub
		return authenticationdao.get_role(id);
	}

	@Override
	public boolean checkEmailExists(String email) {
		// TODO Auto-generated method stub
		return authenticationdao.checkEmailExists(email);
	}

	@Override
	public String generate_hash(String input) {
		StringBuilder hash = new StringBuilder();

		try {
			MessageDigest sha = MessageDigest.getInstance("SHA-1");
			byte[] hashedBytes = sha.digest(input.getBytes());
			char[] digits = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
					'a', 'b', 'c', 'd', 'e', 'f' };
			for (int idx = 0; idx < hashedBytes.length; ++idx) {
				byte b = hashedBytes[idx];
				hash.append(digits[(b & 0xf0) >> 4]);
				hash.append(digits[b & 0x0f]);
			}
		} catch (NoSuchAlgorithmException e) {
			// handle error here.
		}

		return hash.toString();
	}

	@Override
	public List<Roles> allRoles() {
		// TODO Auto-generated method stub
		return authenticationdao.allRoles();
	}

	@Override
	public List<CountryInfo> getCountryList(String value) {
		// TODO Auto-generated method stub
		return authenticationdao.getAllCountries(value);
	}

	@Override
	public List<CountryInfo> getCountryListempty(String value) {
		// TODO Auto-generated method stub
		return authenticationdao.getCountryListempty(value);
	}

	@Override
	public boolean isCountryValid(String country) {
		// TODO Auto-generated method stub
		return authenticationdao.isCountryValid(country);
	}

	@Override
	public List<PassportInfo> getPassNoList(String value) {
		// TODO Auto-generated method stub
		return authenticationdao.getPassNo(value);
		
	}

	@Override
	public List<Users> getNamesof(String users,Integer id) {
		// TODO Auto-generated method stub
		
		
		
		return authenticationdao.getNamesof(users, id);
	}

	@Override
	public List<String> getNames() {
		// TODO Auto-generated method stub
		
		
		return authenticationdao.getNames();
	}

	@Override
	public List<Users> getNamesof() {
		// TODO Auto-generated method stub
		return authenticationdao.getNamesof();
	}

	
	
	
	
	@Override
	public List<String> getSearch(String value) {
		// TODO Auto-generated method stub
		return authenticationdao.getSearch(value);
	}

	@Override
	public List<VisaInfo> getVisaNoList(String value) {
		// TODO Auto-generated method stub
		return authenticationdao.getVisaNo(value);
	}
	
	@Override
	public CountryInfo getCountry(String Country) {
		// TODO Auto-generated method stub
		return authenticationdao.getCountry(Country);
	}

	

}
