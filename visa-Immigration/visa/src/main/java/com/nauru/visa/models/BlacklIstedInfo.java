package com.nauru.visa.models;



import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="blacklisted_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class BlacklIstedInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long id;
	
	@Column(name="passport_num")
	private String passport_num;
	
	@Column(name="nationality")
	private String nationality;
	
	@Column(name="countryname")
	private String countryName;
	
	@Column(name="surname")
	private String surname;
	
	@Column(name="firstname")
	private String firstName;
	
	@Column(name="middlename")
	private String middleName;
	
	
	@Column(name="passport_name")
	private String passport_name;
	
	@Column(name="blacklisted_date" )
	private Date blacklisted_date;
	
	@Column(name="blacklisted_reason")
	private String blacklisted_reason;
	
	@Column(name="status")
	private int status;
	
	@Column(name="file_name")
	private String file_name;
	
	//for removal
	
	@Column(name="removal_date" )
	private Date removal_date;
	
	@Column(name="removal_reason")
	private String removal_reason;
	
	@Column(name="removal_filename")
	private String removal_filename;
	
	@Column(name="dob")
	private Date dob;
	
	@Column(name="gender", length=10)
	private String gender;
	
	
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getPassport_num() {
		return passport_num;
	}
	public void setPassport_num(String passport_num) {
		this.passport_num = passport_num;
	}
	public String getPassport_name() {
		return passport_name;
	}
	public void setPassport_name(String passport_name) {
		this.passport_name = passport_name;
	}
	public Date getBlacklisted_date() {
		return blacklisted_date;
	}
	public void setBlacklisted_date(Date blacklisted_date) {
		this.blacklisted_date = blacklisted_date;
	}
	public String getBlacklisted_reason() {
		return blacklisted_reason;
	}
	public void setBlacklisted_reason(String blacklisted_reason) {
		this.blacklisted_reason = blacklisted_reason;
	}
	public String getFile_name() {
		return file_name;
	}
	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getCountryName() {
		return countryName;
	}
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}
	public String getSurname() {
		return surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public Date getRemoval_date() {
		return removal_date;
	}
	public void setRemoval_date(Date removal_date) {
		this.removal_date = removal_date;
	}
	public String getRemoval_reason() {
		return removal_reason;
	}
	public void setRemoval_reason(String removal_reason) {
		this.removal_reason = removal_reason;
	}
	public String getRemoval_filename() {
		return removal_filename;
	}
	public void setRemoval_filename(String removal_filename) {
		this.removal_filename = removal_filename;
	}
	
	
	
	
	
	
	
	
	

}
