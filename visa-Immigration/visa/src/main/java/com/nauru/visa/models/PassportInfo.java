package com.nauru.visa.models;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name ="passport_info", uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
@SuppressWarnings("serial")
public class PassportInfo {
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSur_name() {
		return sur_name;
	}

	public void setSur_name(String sur_name) {
		this.sur_name = sur_name;
	}

	public String getFirst_name() {
		return first_name;
	}

	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}

	public String getMiddle_name() {
		return middle_name;
	}

	public void setMiddle_name(String middle_name) {
		this.middle_name = middle_name;
	}

	public String getAddress() {	
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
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

	public Date getCreate_date() {
		return create_date;
	}

	public void setCreate_date(Date create_date) {
		this.create_date = create_date;
	}

	public Date getWrite_date() {
		return write_date;
	}

	public void setWrite_date(Date write_date) {
		this.write_date = write_date;
	}

	public String getPassport_num() {
		return passport_num;
	}

	public void setPassport_num(String passport_num) {
		this.passport_num = passport_num;
	}

	@Id
	@GeneratedValue
	@Column(name ="id", length=11)
	private Long id;
	
	@Column(name="passport_num")
	private String passport_num;
	
	@Column(name="sur_name", length=30)
	private String sur_name;
	
	@Column(name="first_name", length=30)
	private String first_name;
	
	@Column(name="middle_name", length=30)
	private String middle_name;
	
	@Column(name ="address")
	private String address;
	
	@Column(name="gender", length=10)
	private String gender;
	
	@Column(name="nationality", length=10)
	private String nationality;
	
	@Column(name="country_name")
	private String country_name;
	
	@Column(name="create_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date create_date;
	
	
	
	@Column(name="reevidence_requestdate")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date reevidence_requestdate;
	
	
	
	@Column(name="write_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date write_date;
	
	

	@Column(name="dob")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private  Date dob;


	@Column(name="rev_id")
	private Long rev_id;
	
	@Column(name="app_id")
	private Long app_id;
	

	@Column(name="previous_passid")
	private Long previous_passid;
	
	@Column(name="passport_issueddate")
	private  Date passport_issueddate;

	@Column(name="passport_expirydate")
	private  Date passport_expirydate;

	
	public Long getPrevious_passid() {
		return previous_passid;
	}
	
	

	public Date getPassport_issueddate() {
		return passport_issueddate;
	}

	public void setPassport_issueddate(Date passport_issueddate) {
		this.passport_issueddate = passport_issueddate;
	}

	public Date getPassport_expirydate() {
		return passport_expirydate;
	}

	public void setPassport_expirydate(Date passport_expirydate) {
		this.passport_expirydate = passport_expirydate;
	}

	public void setPrevious_passid(Long previous_passid) {
		this.previous_passid = previous_passid;
	}
	
	
	public Date getDob() {
		return dob;
	}

	
	public void setDob(Date dob) {
		this.dob = dob;
	}

	@Column(name="is_blacklisted")
	private int is_blacklisted;


	public int getIs_blacklisted() {
		return is_blacklisted;
	}

	public void setIs_blacklisted(int is_blacklisted) {
		this.is_blacklisted = is_blacklisted;
	}

	public Date getReevidence_requestdate() {
		return reevidence_requestdate;
	}

	public void setReevidence_requestdate(Date reevidence_requestdate) {
		this.reevidence_requestdate = reevidence_requestdate;
	}

	public Long getRev_id() {
		return rev_id;
	}

	public void setRev_id(Long rev_id) {
		this.rev_id = rev_id;
	}

	public Long getApp_id() {
		return app_id;
	}

	public void setApp_id(Long app_id) {
		this.app_id = app_id;
	}

	public String getCountry_name() {
		return country_name;
	}

	public void setCountry_name(String country_name) {
		this.country_name = country_name;
	}

	
	
	
}
