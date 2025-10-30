package com.nauru.vehicle.model;



import java.io.Serializable;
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
@Table(name = "registrationMeta")
public class RegistrationMeta implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5629453727531156215L;
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private Long Id;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name = "registrationInfo_id")
	private RegistrationInfo RegistrationId;
	
	@Column(name = "registerDate")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	private Date registerdate;
	
	@Column(name = "validupto") 
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	private Date validupto;
	
	@Column(name = "registerType")
	private int registerType;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="ownerId")
	private ownerDetails ownerId;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="vehicleId")
	private vehicleInfo vehicleId;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="paymentId")
	private PaymentInfo paymentId;
	
	/*@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="insuranceId")
	private InsuranceMeta insuranceId;*/
	
	@Column(name="sverification")
	private int sverification;
	
	@Column(name="reasonRejection")
	private String reasonRejection;
	
	@Column(name="status")
	private int status;
	
	@Column(name="mapproval")
	private int mapproval;
	
	@Column(name="registerNumber")
	private String registerNumber;
	
	@Column(name = "createDate")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@CreationTimestamp
	private Date createDate;
	
	@Column(name ="writeDate")
	@UpdateTimestamp
	private Date writeDate;
	
	@Column(name = "createdBy")
	@CreatedBy
	private int createdBy;
	
	@Column(name = "updatedBy")
	@LastModifiedBy
	private int updatedBy;
	
	@Column(name = "invoiceId")
	private int invoiceId;
	
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
	public RegistrationInfo getRegistrationId() {
		return RegistrationId;
	}
	public void setRegistrationId(RegistrationInfo registrationId) {
		RegistrationId = registrationId;
	}
	public Date getRegisterdate() {
		return registerdate;
	}
	public void setRegisterdate(Date registerdate) {
		this.registerdate = registerdate;
	}
	public Date getValidupto() {
		return validupto;
	}
	public void setValidupto(Date validupto) {
		this.validupto = validupto;
	}
	public int getRegisterType() {
		return registerType;
	}
	public void setRegisterType(int registerType) {
		this.registerType = registerType;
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
	public vehicleInfo getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(vehicleInfo vehicleId) {
		this.vehicleId = vehicleId;
	}
	public int getSverification() {
		return sverification;
	}
	public void setSverification(int sverification) {
		this.sverification = sverification;
	}
	public String getReasonRejection() {
		return reasonRejection;
	}
	public void setReasonRejection(String reasonRejection) {
		this.reasonRejection = reasonRejection;
	}
	public int getMapproval() {
		return mapproval;
	}
	public void setMapproval(int mapproval) {
		this.mapproval = mapproval;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getRegisterNumber() {
		return registerNumber;
	}
	public void setRegisterNumber(String registerNumber) {
		this.registerNumber = registerNumber;
	}
	public PaymentInfo getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(PaymentInfo paymentId) {
		this.paymentId = paymentId;
	}
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}
	

}
