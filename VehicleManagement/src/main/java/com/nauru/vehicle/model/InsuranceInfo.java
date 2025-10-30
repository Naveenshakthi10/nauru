package com.nauru.vehicle.model;

import java.sql.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

@Entity
@Table(name = "insuranceInfo")
public class InsuranceInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private Long Id;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="vehicleId")
	private vehicleInfo vehicleId;
	
	/*@Column(name="policynumber")
	private String policyNumber;
	
	@Column (name="folionumber")
	private  int folioNumber;*/
	
	
	@Column(name = "createDate")
	@CreationTimestamp
	private Date createDate;
	
	@Column(name = "writeDate")
	@UpdateTimestamp
	private Date writeDate;
	
	@Column(name = "createdBy")
	@CreatedBy
	private int createdBy;
	
	@Column(name = "updatedBy")
	@LastModifiedBy
	private int updatedBy;
	
	/*@Column(name="is_verified")
	private int is_verified;
	
	@Column(name="status")
	private String status;
	
	@Column(name="is_approved")
	private int is_approved;
	
	@Column(name="reason")
	private String reason;*/
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	private List<InsuranceMeta> insuranceMeta;
	
	public List<InsuranceMeta> getInsuranceMeta() {
		return insuranceMeta;
	}
	public void setInsuranceMeta(List<InsuranceMeta> insuranceMeta) {
		this.insuranceMeta = insuranceMeta;
	}
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
	public vehicleInfo getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(vehicleInfo vehicleId) {
		this.vehicleId = vehicleId;
	}
	/*public String getPolicyNumber() {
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
	}*/
	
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
	public int getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(int updatedBy) {
		this.updatedBy = updatedBy;
	}
	/*public int getIs_verified() {
		return is_verified;
	}
	public void setIs_verified(int is_verified) {
		this.is_verified = is_verified;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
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
	}*/
	
}
