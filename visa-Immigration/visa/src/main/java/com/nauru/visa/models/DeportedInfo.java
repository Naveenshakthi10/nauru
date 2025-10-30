package com.nauru.visa.models;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="deported_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})

public class DeportedInfo {
	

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

@Column(name="deportletter_issueddate")
private Date  deportletter_issueddate;

@Column(name="deportation_date")
private Date  deportation_date;

@Column(name="remarks")
private String remarks;

@Column(name="deported_reason")
private String deported_reason;

@Column(name="status")
private int status;

//for removal

@Column(name="removal_date" )
private Date removal_date;
	
@Column(name="removal_reason")
private String removal_reason;
	
@Column(name="removal_filename")
private String removal_filename;

public int getStatus() {
	return status;
}

public void setStatus(int status) {
	this.status = status;
}

@Column(name="file_name")
private String file_name;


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

public Date getDeportletter_issueddate() {
	return deportletter_issueddate;
}

public void setDeportletter_issueddate(Date deportletter_issueddate) {
	this.deportletter_issueddate = deportletter_issueddate;
}

public Date getDeportation_date() {
	return deportation_date;
}

public void setDeportation_date(Date deportation_date) {
	this.deportation_date = deportation_date;
}

public String getRemarks() {
	return remarks;
}

public void setRemarks(String remarks) {
	this.remarks = remarks;
}

public String getDeported_reason() {
	return deported_reason;
}

public void setDeported_reason(String deported_reason) {
	this.deported_reason = deported_reason;
}

public String getFile_name() {
	return file_name;
}

public void setFile_name(String file_name) {
	this.file_name = file_name;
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
