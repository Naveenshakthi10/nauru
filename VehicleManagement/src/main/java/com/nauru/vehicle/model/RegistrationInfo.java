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
@Table(name = "registrationInfo")
public class RegistrationInfo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private Long Id;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="vehicleId")
	private vehicleInfo vehicleId;
	@Column(name = "registrationnumber")
	private int registerNumber;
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
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	private List<RegistrationMeta> registrationMeta;
	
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
	
	public int getRegisterNumber() {
		return registerNumber;
	}
	public void setRegisterNumber(int registerNumber) {
		this.registerNumber = registerNumber;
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
	public int getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(int updatedBy) {
		this.updatedBy = updatedBy;
	}
	public List<RegistrationMeta> getRegistrationMeta() {
		return registrationMeta;
	}
	public void setRegistrationMeta(List<RegistrationMeta> registrationMeta) {
		this.registrationMeta = registrationMeta;
	}
	
	
	
	
	

}
