package com.nauru.vehicle.model;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@EntityScan("com.nauru.vehicle.model")
public class RentalInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private int id;

	@ManyToOne(cascade = CascadeType.ALL)
	private InvoiceInfo invoice;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "ownerId")
	private ownerDetails ownerId;

	@Column(name="renewIds")
	private String renewIds;
	
	
	
	@Column(name="regDate")
	private String regDate;
//	@ManyToOne(cascade=CascadeType.ALL)
//	@JoinColumn(name="rentInfo")
//	private RentalInfoEdit rentInfo;

	@Column(name = "submited_date")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@JsonFormat(pattern = "dd-MMM-yyyy")
	private Date submitedDate;

	@Column(name = "start_date")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@JsonFormat(pattern = "dd-MMM-yyyy")
	private Date startDate;

	@Column(name = "end_date")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@JsonFormat(pattern = "dd-MMM-yyyy")
	private Date enddate;

	@ManyToMany(cascade = CascadeType.ALL)
	private List<vehicleInfo> vehicleId;

	@Column(name = "status")
	private int status;

	@Column(name = "type")
	private String type;
	
	
	@Column(name="sverification")
	private String sverification;
	
	@Column(name="mapproval")
	private String mapproval;
	
	
//  *************	vehicle registration details******************
	
	@Column(name="registerAnyPrivate_Vehicle")
	private Integer registerAnyPrivate_Vehicle;
	
	@Column(name="vehicle_reg_no")
	private String vehicle_reg_no;
	
	@Column(name="currentPermit_approveAppName")
	private String currentPermit_approveAppName;
	
	
	
	@Column(name="userSiganture")
	private String userSignature;
	
//************************ for Official use only**************************************
	
	@Column(name="application_status")
	private Integer application_status;
	
	@Column(name="appVetted_remarks")
	private String appVetted_remarks;
	
	@Column(name="fee_paid")
	private Integer fee_paid;
	
	@Column(name="decision")
	private Integer decision;
	
	@Column(name="decision_remarks")
	private String decision_remarks;

//******************************************************************	
	
	@Column(name = "businessName")
	private String businessName;

	@Column(name = "no_of_vehicles")
	private Integer noOfVehicles;

	@Column(name = "licenceNumber")
	private String licenceNumber;

	@Column(name = "rentalNumber")
	private String rentalNumber;

	@Lob
	@Column(name = "certificate")
	private String certificate;

	@Column(name = "isExpired")
	private int isExpired;

	@Column(name = "officerId")
	private Long officerId;

	@Column(name = "isrenewable")
	private int isrenewable;

	@Column(name = "isInActive")
	private int isInActive;

	@Column(name = "is_transferred")
	private int isTransferred;

	@Lob
	@Column(name = "remarks")
	private String remarks;

	@Column(name = "nauru_citizen")
	private int nauruCitizen;
	
	@Column(name="cancelRemark")
	private String rentalCancelRemark;
	

	public int getId() {
		return id;
	}

	public Date getStartDate() {
		return startDate;
	}

	public Date getEnddate() {
		return enddate;
	}

	public int getStatus() {
		return status;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public void setEnddate(Date enddate) {
		this.enddate = enddate;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Date getSubmitedDate() {
		return submitedDate;
	}

	public String getLicenceNumber() {
		return licenceNumber;
	}

	public void setSubmitedDate(Date submitedDate) {
		this.submitedDate = submitedDate;
	}

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	public ownerDetails getOwnerId() {
		return ownerId;
	}

	public String getBusinessName() {
		return businessName;
	}

	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<vehicleInfo> getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(List<vehicleInfo> vehicleId) {
		this.vehicleId = vehicleId;
	}

	public void setOwnerId(ownerDetails ownerId) {
		this.ownerId = ownerId;
	}

	public InvoiceInfo getInvoice() {
		return invoice;
	}

	public void setInvoice(InvoiceInfo invoice) {
		this.invoice = invoice;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public int getIsExpired() {
		return isExpired;
	}

	public int getIsTransferred() {
		return isTransferred;
	}

	public void setIsExpired(int isExpired) {
		this.isExpired = isExpired;
	}

	public void setIsTransferred(int isTransferred) {
		this.isTransferred = isTransferred;
	}

	public String getCertificate() {
		return certificate;
	}

	public void setCertificate(String certificate) {
		this.certificate = certificate;
	}

	public String getRentalNumber() {
		return rentalNumber;
	}

	public Long getOfficerId() {
		return officerId;
	}

	public int getIsrenewable() {
		return isrenewable;
	}

	public int getIsInActive() {
		return isInActive;
	}

	public void setRentalNumber(String rentalNumber) {
		this.rentalNumber = rentalNumber;
	}

	public void setOfficerId(Long officerId) {
		this.officerId = officerId;
	}

	public void setIsrenewable(int isrenewable) {
		this.isrenewable = isrenewable;
	}

	public void setIsInActive(int isInActive) {
		this.isInActive = isInActive;
	}

	public int getNauruCitizen() {
		return nauruCitizen;
	}

	public void setNauruCitizen(int nauruCitizen) {
		this.nauruCitizen = nauruCitizen;
	}


	public String getVehicle_reg_no() {
		return vehicle_reg_no;
	}

	public void setVehicle_reg_no(String vehicle_reg_no) {
		this.vehicle_reg_no = vehicle_reg_no;
	}

	public String getCurrentPermit_approveAppName() {
		return currentPermit_approveAppName;
	}

	public void setCurrentPermit_approveAppName(String currentPermit_approveAppName) {
		this.currentPermit_approveAppName = currentPermit_approveAppName;
	}

	

	public String getAppVetted_remarks() {
		return appVetted_remarks;
	}

	public void setAppVetted_remarks(String appVetted_remarks) {
		this.appVetted_remarks = appVetted_remarks;
	}

	

	public String getDecision_remarks() {
		return decision_remarks;
	}

	public void setDecision_remarks(String decision_remarks) {
		this.decision_remarks = decision_remarks;
	}


	

	

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getUserSignature() {
		return userSignature;
	}

	public void setUserSignature(String userSignature) {
		this.userSignature = userSignature;
	}

	public Integer getApplication_status() {
		return application_status;
	}

	public void setApplication_status(Integer application_status) {
		this.application_status = application_status;
	}

	public Integer getFee_paid() {
		return fee_paid;
	}

	public void setFee_paid(Integer fee_paid) {
		this.fee_paid = fee_paid;
	}

	public Integer getDecision() {
		return decision;
	}

	public void setDecision(Integer decision) {
		this.decision = decision;
	}

	public Integer getRegisterAnyPrivate_Vehicle() {
		return registerAnyPrivate_Vehicle;
	}

	public void setRegisterAnyPrivate_Vehicle(Integer registerAnyPrivate_Vehicle) {
		this.registerAnyPrivate_Vehicle = registerAnyPrivate_Vehicle;
	}

	public Integer getNoOfVehicles() {
		return noOfVehicles;
	}

	public void setNoOfVehicles(Integer noOfVehicles) {
		this.noOfVehicles = noOfVehicles;
	}

	public String getSverification() {
		return sverification;
	}

	public void setSverification(String sverification) {
		this.sverification = sverification;
	}

	public String getMapproval() {
		return mapproval;
	}

	public void setMapproval(String mapproval) {
		this.mapproval = mapproval;
	}

	public String getRenewIds() {
		return renewIds;
	}

	public void setRenewIds(String renewIds) {
		this.renewIds = renewIds;
	}


	


}
