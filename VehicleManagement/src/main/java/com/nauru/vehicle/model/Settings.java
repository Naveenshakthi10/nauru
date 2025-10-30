package com.nauru.vehicle.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "settings")
public class Settings {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private int Id;
	
	@Column(name="is_approval")
	private int isApproval;
	
	
	@Column(name="policy_number")
	private Long policyNumber;
	
	@Column(name="invoice_number")
	private Long invoiceNumber;
	
	@Column(name="rental_number")
	private Long rentalNumber;
	
	
	@Column(name="is_pro_rate")
	private int isProRate;
	
	@Column(name="invoice_year")
	private String invoiceYear;
	
	@Column(name="policy_year")
	private String policyYear;
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public int getIsApproval() {
		return isApproval;
	}
	public void setIsApproval(int isApproval) {
		this.isApproval = isApproval;
	}
	public Long getPolicyNumber() {
		return policyNumber;
	}
	public void setPolicyNumber(Long policyNumber) {
		this.policyNumber = policyNumber;
	}
	public Long getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(Long invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	public int getIsProRate() {
		return isProRate;
	}
	public void setIsProRate(int isProRate) {
		this.isProRate = isProRate;
	}
	public Long getRentalNumber() {
		return rentalNumber;
	}
	public void setRentalNumber(Long rentalNumber) {
		this.rentalNumber = rentalNumber;
	}
	public String getInvoiceYear() {
		return invoiceYear;
	}
	public void setInvoiceYear(String invoiceYear) {
		this.invoiceYear = invoiceYear;
	}
	public String getPolicyYear() {
		return policyYear;
	}
	public void setPolicyYear(String policyYear) {
		this.policyYear = policyYear;
	}

	
	

}
