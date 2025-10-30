package com.nauru.vehicle.model;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class AppMeta {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private int id;
	
	@Column(name="start_date")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@NotNull(message="Please fill this field")
	private Date startDate;
	
	@Column(name = "end_date")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@NotNull (message="Please fill this field")
	private Date enddate;
	
	@Column(name = "status")
	private int status;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="ownerId")
	@Valid
	private ownerDetails ownerId;
	
	@Column(name="type")
	private String type;
	
	@Column(name="sverification")
	private int sverification;
	
	@Column(name="mapproval")
	private int mapproval;
	
	@Column(name="officerId")
	private Long officerId;
	

	@Column(name="isrenewable")
	private int isrenewable;
	
	@Column(name="isInActive")
	private int isInActive;
	


	@Column(name="is_transferred")
	private int isTransferred;
	
	@Lob
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="previousplate")
	private String previousplate;
	


	@ManyToOne()
	@JoinColumn(name="prevoiusapp")
	private AppMeta previousapp;
	

	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="paymentId")
	private PaymentInfo paymentId;
	
	@ManyToOne(fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	@JoinColumn(name= "appmaster_id")
	@Valid
	private AppMaster appmaster;
	
	@Transient
	private String remarksTemp;
	
	@Column(name="isCancelRemark")
	private String cancelRemark;

	@Column(name = "isExpired")
	private int isExpired;
	
	@Column(name = "isOldRecord")
	private int isOldRecord;
	

	@Column(name="invoiceId")
	private int invoiceId;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="certificateId")
	private Certificates certificateId;
	

	@Column(name= "folio_number")
	private String folioNumber;
	
	@Column(name="policy_number")
	private String policyNumber;
	
	
	@Column(name="last_updated")
	@LastModifiedDate
	private Date lastUpdated;
	
	public String getPolicyNumber() {
		return policyNumber;
	}



	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEnddate() {
		return enddate;
	}

	public void setEnddate(Date enddate) {
		this.enddate = enddate;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public PaymentInfo getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(PaymentInfo paymentId) {
		this.paymentId = paymentId;
	}

	public AppMaster getAppmaster() {
		return appmaster;
	}

	public void setAppmaster(AppMaster appmaster) {
		this.appmaster = appmaster;
	}

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public Certificates getCertificateId() {
		return certificateId;
	}

	public void setCertificateId(Certificates certificateId) {
		this.certificateId = certificateId;
	}

	public ownerDetails getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(ownerDetails ownerId) {
		this.ownerId = ownerId;
	}

	public Long getOfficerId() {
		return officerId;
	}

	public void setOfficerId(Long officerId) {
		this.officerId = officerId;
	}

	public int getIsExpired() {
		return isExpired;
	}

	public void setIsExpired(int isExpired) {
		this.isExpired = isExpired;
	}



	public int getIsInActive() {
		return isInActive;
	}

	public void setIsInActive(int isInActive) {
		this.isInActive = isInActive;
	}

	public int getIsOldRecord() {
		return isOldRecord;
	}

	public void setIsOldRecord(int isOldRecord) {
		this.isOldRecord = isOldRecord;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}



	public String getRemarksTemp() {
		return remarksTemp;
	}

	public void setRemarksTemp(String remarksTemp) {
		this.remarksTemp = remarksTemp;
	}
	
	public int getIsTransferred() {
		return isTransferred;
	}

	public void setIsTransferred(int isTransferred) {
		this.isTransferred = isTransferred;
	}

	public String getType() {
		return type;
	}

	public int getSverification() {
		return sverification;
	}

	public int getMapproval() {
		return mapproval;
	}

	public int getIsrenewable() {
		return isrenewable;
	}

	public String getPreviousplate() {
		return previousplate;
	}

	public AppMeta getPreviousapp() {
		return previousapp;
	}

	public String getFolioNumber() {
		return folioNumber;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setSverification(int sverification) {
		this.sverification = sverification;
	}

	public void setMapproval(int mapproval) {
		this.mapproval = mapproval;
	}

	public void setIsrenewable(int isrenewable) {
		this.isrenewable = isrenewable;
	}

	public void setPreviousplate(String previousplate) {
		this.previousplate = previousplate;
	}

	public void setPreviousapp(AppMeta previousapp) {
		this.previousapp = previousapp;
	}

	public void setFolioNumber(String folioNumber) {
		this.folioNumber = folioNumber;
	}
	
	public Date getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(Date lastUpdated) {
		this.lastUpdated = lastUpdated;
	}



	public String getCancelRemark() {
		return cancelRemark;
	}



	public void setCancelRemark(String cancelRemark) {
		this.cancelRemark = cancelRemark;
	}
	

}
