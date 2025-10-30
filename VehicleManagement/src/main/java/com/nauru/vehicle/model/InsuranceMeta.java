package com.nauru.vehicle.model;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.format.annotation.DateTimeFormat;


@Entity
@Table(name = "insuranceMeta")
public class InsuranceMeta {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private Long Id;
	
	@Column(name = "startDate")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	private Date startdate;
	
	@Column(name="endDate")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	private Date enddate;
	
	@Column(name="policynumber")
	//@NotNull(message="Please enter policy number")
	private String policyNumber;
	
	@Column (name="folionumber")
	private  int folioNumber;
	
	@Column(name="is_verified")
	private int is_verified;
	
	@Column(name="status")
	private int status;
	
	@Column(name="is_approved")
	private int is_approved;
	
	@Column(name="reason")
	private String reason;
	
	@Column(name = "invoiceId")
	private int invoiceId;
	
	@Column(name="type")
	private String type;

	@ManyToOne(cascade= {CascadeType.PERSIST,CascadeType.MERGE})
	@JoinColumn(name="paymentId")
	private PaymentInfo paymentId;
	
	@ManyToOne(cascade= {CascadeType.PERSIST,CascadeType.MERGE})
	@JoinColumn(name="ownerId")
	private ownerDetails ownerId;
	
	@ManyToOne(cascade= {CascadeType.PERSIST,CascadeType.MERGE})
	@JoinColumn(name="vehicleId")
	private vehicleInfo vehicleId;
	
	@Column(name = "createDate")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@CreationTimestamp
    private Date createDate;
	
	@Column(name = "writeDate")
	//@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@UpdateTimestamp
	 private Date writeDate;
	
	@Column(name = "createdBy")
	@CreatedBy
	private int createdBy;
	
	@Column(name = "updatedBy")
	@LastModifiedBy
	private int updatedBy;

	
	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public int getFolioNumber() {
		return folioNumber;
	}

	public void setFolioNumber(int folioNumber) {
		this.folioNumber = folioNumber;
	}

	public int getIs_verified() {
		return is_verified;
	}

	public void setIs_verified(int is_verified) {
		this.is_verified = is_verified;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getIs_approved() {
		return is_approved;
	}

	public void setIs_approved(int is_approved) {
		this.is_approved = is_approved;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	
	public Date getStartdate() {
		return startdate;
	}

	public void setStartdate(Date startdate) {
		this.startdate = startdate;
	}

	public Date getEnddate() {
		return enddate;
	}

	public void setEnddate(Date enddate) {
		this.enddate = enddate;
	}

	public ownerDetails getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(ownerDetails ownerId) {
		this.ownerId = ownerId;
	}

	
	public Date getCreateDate() {
		return createDate;
	}

	public void setCreatedDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getwriteDate() {
		return writeDate;
	}

	public void setwriteDate(Date modifiedDate) {
		this.writeDate = modifiedDate;
	}

	public int getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}

	public int getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(int updatedBy) {
		this.updatedBy = updatedBy;
	}
	public vehicleInfo getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(vehicleInfo vehicleId) {
		this.vehicleId = vehicleId;
	}
	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public PaymentInfo getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(PaymentInfo paymentId) {
		this.paymentId = paymentId;
	}

	public Date getWriteDate() {
		return writeDate;
	}

	public void setWriteDate(Date writeDate) {
		this.writeDate = writeDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
}
