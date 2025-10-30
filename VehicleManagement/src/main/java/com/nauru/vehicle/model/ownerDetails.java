package com.nauru.vehicle.model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.validator.constraints.NotEmpty;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

@Entity
@Table(name = "ownerdetails")
public class ownerDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private int Id;
	
	@NotEmpty(message="Please fill this field")
	@Column(name = "name")
	private String name;
	
	@Column(name="middle_name")
	private String middleName;
	
	@Column(name="last_name")
	private String lastName;
	
	

	@Column(name ="owner_number")
	private String ownerNumber;
	
	@NotEmpty(message="Please select any option")
	@Column(name = "gender")
	private String gender;
	
//	@NotEmpty(message="Please select any option")
	@Column(name = "blood_group")
	private String bloodGroup;
	
	@NotEmpty(message="Please fill this field")
	@Column(name = "address")
	private String Address;
	
	//@NotEmpty(message="Please fill this field")
	@Column(name = "licence_number")
	private String licenceNumber;
	
	
	@Column(name = "isOrganisation")
	private int isOrganisation;
	
	@NotEmpty(message="Please fill this field")
	@Column(name="phone_number")
	private String phoneNumber;
	
	@Column(name = "createDate")
	@CreatedBy
	private Date createDate;
	
	@Column(name = "writeDate")
	@LastModifiedDate
	private Date writeDate;
	
	@Column(name = "createdBy")
	@CreatedBy
	private int createdBy;
	
	@Column(name = "updateBy")
	@LastModifiedBy
	private int updateBy;
	
	@Transient
	private String newOwner;
	
	@Column(name="isRentalOwner")
	private int isRentalOwner;//==============================================================
	
	@Column(name="name_bussiness_transfer")
	private String name_bussiness_transfer;
	
	@Column(name="current_owner_transfer")
	private String current_owner_transfer;
	
	@Column(name="license_no_transfer")
	private String license_no_transfer;

	@Column(name="cessation_date_transfer")
	private  String cessation_date_transfer;
	
	@Column(name="reason_cessation_transfer")
	private String reason_cessation_transfer;
	
	@Column(name="permit_period_transfer")
	private String permit_period_transfer;
	
	

	
	@Column(name="type_changes_permit")
	private  String type_changes_permit;
	
	@Column(name="reason_permit")
	private String reason_permit;
	
	@Column(name="details_permit")
	private String details_permit;
//	===========================================================

	
	
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		this.Id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public int getIsOrganisation() {
		return isOrganisation;
	}

	public void setIsOrganisation(int isOrganisation) {
		this.isOrganisation = isOrganisation;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public Date getWriteDate() {
		return writeDate;
	}
	public void setWriteDate(Date writeDate) {
		this.writeDate = writeDate;
	}
	public int getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}
	public int getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(int updateBy) {
		this.updateBy = updateBy;
	}
	public String getOwnerNumber() {
		return ownerNumber;
	}
	public void setOwnerNumber(String ownerNumber) {
		this.ownerNumber = ownerNumber;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getNewOwner() {
		return newOwner;
	}
	public void setNewOwner(String newOwner) {
		this.newOwner = newOwner;
	}
	public int getIsRentalOwner() {
		return isRentalOwner;
	}
	public void setIsRentalOwner(int isRentalOwner) {
		this.isRentalOwner = isRentalOwner;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public String getLicenceNumber() {
		return licenceNumber;
	}
	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}
	public String getName_bussiness_transfer() {
		return name_bussiness_transfer;
	}
	public void setName_bussiness_transfer(String name_bussiness_transfer) {
		this.name_bussiness_transfer = name_bussiness_transfer;
	}
	public String getCurrent_owner_transfer() {
		return current_owner_transfer;
	}
	public void setCurrent_owner_transfer(String current_owner_transfer) {
		this.current_owner_transfer = current_owner_transfer;
	}
	public String getLicense_no_transfer() {
		return license_no_transfer;
	}
	public void setLicense_no_transfer(String license_no_transfer) {
		this.license_no_transfer = license_no_transfer;
	}
	public String getCessation_date_transfer() {
		return cessation_date_transfer;
	}
	public void setCessation_date_transfer(String cessation_date_transfer) {
		this.cessation_date_transfer = cessation_date_transfer;
	}
	public String getReason_cessation_transfer() {
		return reason_cessation_transfer;
	}
	public void setReason_cessation_transfer(String reason_cessation_transfer) {
		this.reason_cessation_transfer = reason_cessation_transfer;
	}
	public String getPermit_period_transfer() {
		return permit_period_transfer;
	}
	public void setPermit_period_transfer(String permit_period_transfer) {
		this.permit_period_transfer = permit_period_transfer;
	}
	public String getType_changes_permit() {
		return type_changes_permit;
	}
	public void setType_changes_permit(String type_changes_permit) {
		this.type_changes_permit = type_changes_permit;
	}
	public String getReason_permit() {
		return reason_permit;
	}
	public void setReason_permit(String reason_permit) {
		this.reason_permit = reason_permit;
	}
	public String getDetails_permit() {
		return details_permit;
	}
	public void setDetails_permit(String details_permit) {
		this.details_permit = details_permit;
	}
	
	
	
	

}
