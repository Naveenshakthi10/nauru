package com.nauru.visa.models;



import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name ="scan_info", uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
@SuppressWarnings("serial")
public class ScanInfo {
	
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
	
	@Column(name="create_date")
	private Date create_date;
	
	@Column(name="write_date")
	private Date write_date;
	
	@Column(name="dob")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private  String dob;
	
	@Transient
	private String arrival_dob;
	
	@Column(name="is_blacklisted")
	private int is_blacklisted;
	
	public String getArrival_dob() {
		return arrival_dob;
	}

	public void setArrival_dob(String arrival_dob) {
		this.arrival_dob = arrival_dob;
	}

	@Column(name="visible_image")
	private String visible_image;
	
	@Column(name="uv_image")
	private String uv_image;
	
	@Column(name="ir_image")
	private String ir_image;
	
	@Column(name="is_processed")
	private int is_processed;
	
	

	public int getIs_processed() {
		return is_processed;
	}

	public void setIs_processed(int is_processed) {
		this.is_processed = is_processed;
	}

	public String getUv_image() {
		return uv_image;
	}

	public void setUv_image(String uv_image) {
		this.uv_image = uv_image;
	}

	public String getIr_image() {
		return ir_image;
	}

	public void setIr_image(String ir_image) {
		this.ir_image = ir_image;
	}

	public String getVisible_image() {
		return visible_image;
	}

	public void setVisible_image(String visible_image) {
		this.visible_image = visible_image;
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

	

	public int getIs_blacklisted() {
		return is_blacklisted;
	}

	public void setIs_blacklisted(int is_blacklisted) {
		this.is_blacklisted = is_blacklisted;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob =  dob;
	}

	
	

}
