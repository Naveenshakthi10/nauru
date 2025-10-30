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
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name="insuranceRenewalMeta")
public class InsuranceRenewalMeta {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private Long Id;
	
	@Column(name = "renewDate")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	private Date startdate;
	
	@Column(name="validupto")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	private Date enddate;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="ownerId")
	private ownerDetails ownerId;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="vehicleId")
	private vehicleInfo vehicleId;

	@Column(name="is_verified")
	private int is_verified;
	
	@Column(name="is_approved")
	private int is_approved;
	
	@Column(name="status")
	private int status;
	
	@Column(name = "createDate")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@CreationTimestamp
    private Date createDate;
	
	@Column(name = "writeDate")
	@CreationTimestamp
	 private Date writeDate;
	
	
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

	public int getIs_verified() {
		return is_verified;
	}

	public void setIs_verified(int is_verified) {
		this.is_verified = is_verified;
	}

	public int getIs_approved() {
		return is_approved;
	}

	public void setIs_approved(int is_approved) {
		this.is_approved = is_approved;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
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

	public vehicleInfo getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(vehicleInfo vehicleId) {
		this.vehicleId = vehicleId;
	}
}
