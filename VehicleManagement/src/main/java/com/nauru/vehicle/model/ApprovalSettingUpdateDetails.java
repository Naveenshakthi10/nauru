package com.nauru.vehicle.model;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.Valid;

@Entity
@Table(name = "setting_update_details")
public class ApprovalSettingUpdateDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

//	private String userId;

	private String userRole;

	private String userName;

	private String policyNumber;

	private String invoiceNumber;

	private String isApproval;

	private String isPro_rate;
	
	private String invoiceYear;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "userId")
	@Valid
	private User user;

	private String date;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

//	public String getUserId() {
//		return userId;
//	}
//
//	public void setUserId(String userId) {
//		this.userId = userId;
//	}

	public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getIsApproval() {
		return isApproval;
	}

	public void setIsApproval(String isApproval) {
		this.isApproval = isApproval;
	}

	public String getIsPro_rate() {
		return isPro_rate;
	}

	public void setIsPro_rate(String isPro_rate) {
		this.isPro_rate = isPro_rate;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getInvoiceYear() {
		return invoiceYear;
	}

	public void setInvoiceYear(String invoiceYear) {
		this.invoiceYear = invoiceYear;
	}

}
